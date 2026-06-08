package me.zephi.whiskey.api.hotbar;

import com.google.common.collect.Lists;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;

import java.util.List;

@Depend(dependencies = "me.zephi.whiskey.api.event.DefaultEventHandler")
public class DefaultHotbarManager extends XHandler {
    private List<HotbarItem> items;

    @Override
    public void onLoad() {
        items = Lists.newArrayList();
    }

    @Override
    public void onEnable() {
        DefaultEventHandler defaultEventHandler = plugin.getHandler(DefaultEventHandler.class);
    }

    @Override
    public void onDisable() {}

    public List<HotbarItem> getItems() {
        return items;
    }

    public void registerHotbarItem(HotbarItem item) {
        items.add(item);
    }
}
