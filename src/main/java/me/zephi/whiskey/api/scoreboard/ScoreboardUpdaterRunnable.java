package me.zephi.whiskey.api.scoreboard;

import me.zephi.whiskey.api.scoreboard.fastboard.FastBoard;
import me.zephi.whiskey.api.util.ColorUtil;
import org.bukkit.entity.Player;

import java.util.UUID;

public class ScoreboardUpdaterRunnable implements Runnable {
    private final DefaultScoreboardHandler defaultScoreboardHandler;

    public ScoreboardUpdaterRunnable(DefaultScoreboardHandler defaultScoreboardHandler) {
        this.defaultScoreboardHandler = defaultScoreboardHandler;
    }

    @Override
    public void run() {
        for (UUID playerId : defaultScoreboardHandler.getIds())
            update(playerId);
    }

    public void update(UUID playerId) {
        FastBoard scoreboard = defaultScoreboardHandler.getScoreboard(playerId);

        ScoreboardAdapter adapter = defaultScoreboardHandler.getAdapter();

        if (adapter == null)
            return;

        Player player = scoreboard.getPlayer();

        scoreboard.updateTitle(ColorUtil.legacyTranslateColorCodes(adapter.getTitle(player)));
        scoreboard.updateLines(ColorUtil.legacyTranslateColorCodes(adapter.getLines(player)));
    }
}
