package me.zephi.whiskey.plugin.gravity;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;

public class GravityListener implements Listener {
    @EventHandler
    public void onBlockPhysics(EntityChangeBlockEvent e) {
        if (!e.getBlock().getType().hasGravity())
            return;

        e.setCancelled(true);
    }

    @EventHandler
    public void onFluidFlow(BlockFromToEvent e){
        if (e.getBlock().getType().isSolid())
            return;

        e.setCancelled(true);
    }
}
