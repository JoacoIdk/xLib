package me.zephi.whiskey.api.scoreboard;

import com.google.common.collect.Maps;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import me.zephi.whiskey.api.scheduler.DefaultSchedulerHandler;
import me.zephi.whiskey.api.scoreboard.fastboard.FastBoard;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Depend(dependencies = { "me.zephi.whiskey.api.event.DefaultEventHandler", "me.zephi.whiskey.api.scheduler.DefaultSchedulerHandler" })
public class DefaultScoreboardHandler extends XHandler {
    private ScoreboardAdapter adapter = null;
    private Map<UUID, FastBoard> scoreboards;

    @Override
    public void onLoad() {
        scoreboards = Maps.newConcurrentMap();
    }

    @Override
    public void onEnable() {
        DefaultEventHandler defaultEventHandler = plugin.getHandler(DefaultEventHandler.class);

        defaultEventHandler.registerListener(new ScoreboardPlayerListener(this));

        DefaultSchedulerHandler defaultSchedulerHandler = plugin.getHandler(DefaultSchedulerHandler.class);

        defaultSchedulerHandler.scheduleSyncRepeatingTask(new ScoreboardUpdaterRunnable(this), 1L, 1L);
    }

    @Override
    public void onDisable() {}

    public void setAdapter(ScoreboardAdapter adapter) {
        this.adapter = adapter;
    }

    public ScoreboardAdapter getAdapter() {
        return adapter;
    }

    public Set<UUID> getIds() {
        return scoreboards.keySet();
    }

    public FastBoard getScoreboard(UUID playerId) {
        return scoreboards.get(playerId);
    }

    public FastBoard getScoreboard(Player player) {
        return scoreboards.get(player.getUniqueId());
    }

    public void registerScoreboard(Player player, FastBoard scoreboard) {
        scoreboards.put(player.getUniqueId(), scoreboard);
    }

    public void unregisterScoreboard(Player player) {
        scoreboards.remove(player.getUniqueId()).delete();
    }
}
