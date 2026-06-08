package me.zephi.whiskey.api.hotbar;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;

public interface HotbarItem {
    ItemStack getPlayerItem(Player player);
    int getSlot();
    void onInteract(Player player, Action action, ItemStack stack, Block block);
}
