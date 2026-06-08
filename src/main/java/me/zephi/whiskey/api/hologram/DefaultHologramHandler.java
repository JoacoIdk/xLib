package me.zephi.whiskey.api.hologram;

import com.google.common.collect.Lists;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.hologram.impl.player.PlayerHologram;
import me.zephi.whiskey.api.hologram.impl.server.ServerHologram;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

@Depend(dependencies = { "me.zephi.whiskey.api.event.DefaultEventHandler", "me.zephi.whiskey.api.packet.DefaultPacketHandler" })
public class DefaultHologramHandler extends XHandler {
    private final List<PlayerHologram> playerHolograms = Lists.newArrayList();
    private final List<ServerHologram> serverHolograms = Lists.newArrayList();

    @Override
    public void onLoad() {}

    @Override
    public void onEnable() {
        plugin.getHandler(DefaultEventHandler.class).registerListener(new HologramActionListener(plugin, this));
    }

    @Override
    public void onDisable() {
        unregisterAll();
    }

    public Hologram createPublicHologram(Location location) {
        ServerHologram hologram = new ServerHologram(plugin, location);

        serverHolograms.add(hologram);

        return hologram;
    }

    public Hologram createPublicHologram(Location location, Component... lines) {
        ServerHologram hologram = new ServerHologram(plugin, location, lines);

        hologram.create();

        serverHolograms.add(hologram);

        return hologram;
    }

    public Hologram createPrivateHologram(Player player, Location location) {
        PlayerHologram hologram = new PlayerHologram(plugin, player, location);

        hologram.create();

        playerHolograms.add(hologram);

        return hologram;
    }

    public Hologram createPrivateHologram(Player player, Location location, Component... lines) {
        PlayerHologram hologram = new PlayerHologram(plugin, player, location, lines);

        hologram.create();

        playerHolograms.add(hologram);

        return hologram;
    }

    public Hologram getHologram(UUID id) {
        ServerHologram publicQuery = serverHolograms.stream()
                .filter((h) -> h.getHologramId().equals(id))
                .findFirst()
                .orElse(null);

        PlayerHologram privateQuery = playerHolograms.stream()
                .filter((h) -> h.getHologramId().equals(id))
                .findFirst()
                .orElse(null);

        return publicQuery != null ? publicQuery : privateQuery;
    }

    public void deleteHologram(Hologram hologram) {
        hologram.remove();

        if (hologram instanceof PlayerHologram)
            playerHolograms.remove(hologram);

        if (hologram instanceof ServerHologram)
            serverHolograms.remove(hologram);
    }

    public void unregisterAll() {
        for (PlayerHologram hologram : playerHolograms)
            hologram.remove();

        for (ServerHologram hologram : serverHolograms)
            hologram.remove();

        playerHolograms.clear();
        serverHolograms.clear();
    }

    public void unregisterAllPrivate(Player player) {
        List<PlayerHologram> removeList = Lists.newArrayList();

        for (PlayerHologram hologram : playerHolograms) {
            if (!hologram.getPlayer().getUniqueId().equals(player.getUniqueId()))
                continue;

            hologram.remove();
            removeList.add(hologram);
        }

        playerHolograms.removeAll(removeList);
    }
}
