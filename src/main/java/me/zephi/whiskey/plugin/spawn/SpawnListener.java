package me.zephi.whiskey.plugin.spawn;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public class SpawnListener implements Listener {
    private final SpawnHandler spawnHandler;

    public SpawnListener(SpawnHandler spawnHandler) {
        this.spawnHandler = spawnHandler;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        Location location = spawnHandler.getLocation();

        if (location != null)
            player.teleport(location);
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent e) {
        Player player = e.getPlayer();
        Location location = spawnHandler.getLocation();

        if (location != null)
            player.teleport(location);
    }
}
