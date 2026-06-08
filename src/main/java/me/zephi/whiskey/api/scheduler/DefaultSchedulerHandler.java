package me.zephi.whiskey.api.scheduler;

import me.zephi.whiskey.api.plugin.XHandler;

public class DefaultSchedulerHandler extends XHandler {

    public void scheduleSyncRepeatingTask(Runnable task, long delay, long period) {
        plugin.getServer().getScheduler().runTaskTimer(plugin.getLoader(), task, delay, period);
    }

    public void scheduleAsyncRepeatingTask(Runnable task, long delay, long period) {
        plugin.getServer().getScheduler().runTaskTimerAsynchronously(plugin.getLoader(), task, delay, period);
    }

    @Override
    public void onLoad() {}

    @Override
    public void onEnable() {}

    @Override
    public void onDisable() {}
}
