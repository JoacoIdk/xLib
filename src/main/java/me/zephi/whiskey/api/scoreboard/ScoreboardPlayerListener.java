package me.zephi.whiskey.api.scoreboard;

import me.zephi.whiskey.api.scoreboard.fastboard.FastBoard;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ScoreboardPlayerListener implements Listener {
    private final DefaultScoreboardHandler defaultScoreboardHandler;

    public ScoreboardPlayerListener(DefaultScoreboardHandler defaultScoreboardHandler) {
        this.defaultScoreboardHandler = defaultScoreboardHandler;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        defaultScoreboardHandler.registerScoreboard(player, new FastBoard(player));
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();

        defaultScoreboardHandler.unregisterScoreboard(player);
    }
}
