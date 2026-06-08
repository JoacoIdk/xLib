package me.zephi.whiskey.plugin;

import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.api.plugin.XPluginLoader;

public class WhiskeyLoader extends XPluginLoader {
    @Override
    public Class<? extends XPlugin> getPluginClass() {
        return Whiskey.class;
    }
}
