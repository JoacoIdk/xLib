package me.zephi.whiskey.api.hotbar;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class HotbarInteractionListener implements Listener {
    private final DefaultHotbarManager defaultHotbarManager;

    public HotbarInteractionListener(DefaultHotbarManager defaultHotbarManager) {
        this.defaultHotbarManager = defaultHotbarManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        for (HotbarItem item : defaultHotbarManager.getItems()) {
            ItemStack stack = item.getPlayerItem(player);
            int slot = item.getSlot();

            Inventory inventory = player.getInventory();

            inventory.setItem(slot, stack);
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        Player player = (Player) e.getWhoClicked();
        ItemStack stack = e.getCurrentItem();
        int slot = e.getHotbarButton();

        for (HotbarItem item : defaultHotbarManager.getItems()) {
            ItemStack itemStack = item.getPlayerItem(player);
            int itemSlot = item.getSlot();

            if (itemStack.equals(stack) && slot == itemSlot) {
                e.setCancelled(true);
                break;
            }
        }
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent e) {
        Player player = e.getPlayer();

        if (!e.getAction().name().toLowerCase().contains("click"))
            return;

        Action action = e.getAction();
        ItemStack stack = e.getItem();
        Block block = e.getClickedBlock();
    }
}
