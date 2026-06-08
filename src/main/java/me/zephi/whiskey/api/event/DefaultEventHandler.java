package me.zephi.whiskey.api.event;

import me.zephi.whiskey.api.plugin.XHandler;
import org.bukkit.event.Listener;

public class DefaultEventHandler extends XHandler {
    public void callEvent(BaseEvent event) {
        plugin.getServer().getPluginManager().callEvent(event);
    }

    public void registerListener(Listener listener) {
        plugin.getServer().getPluginManager().registerEvents(listener, plugin.getLoader());
    }

    @Override
    public void onLoad() {}

    @Override
    public void onEnable() {}

    @Override
    public void onDisable() {}
}
