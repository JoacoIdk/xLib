package me.zephi.whiskey.api.hologram.impl.player;

import com.google.common.collect.Lists;
import lombok.AccessLevel;
import lombok.Getter;
import me.zephi.whiskey.api.hologram.Hologram;
import me.zephi.whiskey.api.plugin.XPlugin;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

// Using spigot thread as reference.
// Link: https://www.spigotmc.org/threads/create-a-hologram-library-nms-or-protocollib.590999/
@Getter
public class PlayerHologram implements Hologram {
    private final XPlugin plugin;
    private final Player player;
    private final UUID hologramId = UUID.randomUUID();
    @Getter(AccessLevel.NONE)
    private final List<PlayerHologramLine> lines;
    private Location location;

    public PlayerHologram(XPlugin plugin, Player player, Location location, Component line) {
        this.plugin = plugin;
        this.player = player;
        this.location = location;
        this.lines = Lists.newArrayList();

        addLine(line);
    }

    public PlayerHologram(XPlugin plugin, Player player, Location location, Component... lines) {
        this.plugin = plugin;
        this.player = player;
        this.location = location;
        this.lines = Lists.newArrayList();

        for (Component line : lines)
            addLine(line);
    }

    public void updateLocation() {
        int index = 0;

        for (PlayerHologramLine line : lines)
            line.teleport(new Location(location.getWorld(), location.getX(), location.getY() + getOffset(++index), location.getZ()));
    }

    @Override
    public void addLine(Component line) {
        lines.add(new PlayerHologramLine(plugin, player, location, line));

        updateLocation();
    }

    @Override
    public void setLine(int index, Component line) {
        PlayerHologramLine hologramLine = lines.get(index);

        hologramLine.setText(line);
    }

    @Override
    public void insertLine(int index, Component line) {
        lines.add(index, new PlayerHologramLine(plugin, player, location, line));

        updateLocation();
    }

    @Override
    public void removeLine(int index) {
        lines.remove(index).remove();

        updateLocation();
    }

    @Override
    public Component getLine(int index) {
        return lines.get(index).getText();
    }

    @Override
    public int getSize() {
        return lines.size();
    }

    @Override
    public Component getText() {
        Component component = Component.empty();

        AtomicBoolean nl = new AtomicBoolean(false);
        for (PlayerHologramLine line : lines) {
            if (nl.getAndSet(true))
                component = component.appendNewline();

            component = component.append(line.getText());
        }

        return component;
    }

    @Override
    public void teleport(Location location) {
        this.location = location;

        updateLocation();
    }

    @Override
    public void create() {
        for (PlayerHologramLine line : lines)
            line.create();

        updateLocation();
    }

    @Override
    public void remove() {
        for (PlayerHologramLine line : lines)
            line.remove();
    }
}
