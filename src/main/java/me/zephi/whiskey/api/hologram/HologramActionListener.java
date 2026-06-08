package me.zephi.whiskey.api.hologram;

import me.zephi.whiskey.api.plugin.XPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerArmorStandManipulateEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class HologramActionListener implements Listener {
    private final XPlugin plugin;
    private final DefaultHologramHandler manager;

    public HologramActionListener(XPlugin plugin, DefaultHologramHandler manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerQuit(PlayerQuitEvent e) {
        manager.unregisterAllPrivate(e.getPlayer());
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerArmorStandManipulate(PlayerArmorStandManipulateEvent e) {
        if (e.getRightClicked().getMetadata("hologram").contains(true))
            e.setCancelled(true);
    }
}
