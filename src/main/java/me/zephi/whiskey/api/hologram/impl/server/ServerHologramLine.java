package me.zephi.whiskey.api.hologram.impl.server;

import com.comphenix.protocol.wrappers.WrappedDataWatcher;
import lombok.AccessLevel;
import lombok.Getter;
import me.zephi.whiskey.api.hologram.HologramUtil;
import me.zephi.whiskey.api.packet.DefaultPacketHandler;
import me.zephi.whiskey.api.plugin.XPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.metadata.FixedMetadataValue;

// Using spigot thread for reference
// Link: https://www.spigotmc.org/threads/tutorial-holograms-1-8.65183/
@Getter
public class ServerHologramLine {
    @Getter(AccessLevel.NONE)
    private final XPlugin plugin;

    private ArmorStand entity;
    private Component text = Component.text("");
    private Location location;
    private boolean spawned = true;

    public ServerHologramLine(XPlugin plugin, Location location) {
        this.plugin = plugin;
        this.location = location;

        create();
    }

    public ServerHologramLine(XPlugin plugin, Location location, Component text) {
        this.plugin = plugin;
        this.location = location;

        create();

        setText(text);
    }

    public void create() {
        this.entity = location.getWorld().spawn(location, ArmorStand.class);

        this.entity.setGravity(false);
        this.entity.setCanPickupItems(false);
        this.entity.setCustomNameVisible(true);
        this.entity.setVisible(false);

        this.entity.setMetadata("hologram", new FixedMetadataValue(plugin.getLoader(), true));

        spawned = true;

        setText(text);
    }

    public void remove() {
        entity.setCustomNameVisible(false);
        entity.remove();

        spawned = false;
    }

    public void setText(Component text) {
        if (PlainTextComponentSerializer.plainText().serialize(text).isEmpty() && spawned) {
            remove();

            return;
        }

        if (!spawned)
            create();

        this.text = text;

        WrappedDataWatcher dataWatcher = WrappedDataWatcher.getEntityWatcher(entity);

        HologramUtil.editEntityComponentWatcher(dataWatcher, plugin.getHandler(DefaultPacketHandler.class), text);
    }

    public void teleport(Location location) {
        this.location = location;

        entity.teleport(location);
    }
}
