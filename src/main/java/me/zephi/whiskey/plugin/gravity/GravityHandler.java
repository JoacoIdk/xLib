package me.zephi.whiskey.plugin.gravity;

import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;

@Depend(dependencies = "me.zephi.whiskey.api.event.DefaultEventHandler")
public class GravityHandler extends XHandler {
    @Override
    public void onLoad() {}

    @Override
    public void onEnable() {
        DefaultEventHandler defaultEventHandler = plugin.getHandler(DefaultEventHandler.class);

        defaultEventHandler.registerListener(new GravityListener());
    }

    @Override
    public void onDisable() {}
}
