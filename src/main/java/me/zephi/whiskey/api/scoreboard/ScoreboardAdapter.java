package me.zephi.whiskey.api.scoreboard;

import org.bukkit.entity.Player;

import java.util.List;

public interface ScoreboardAdapter {
    String getTitle(Player player);
    List<String> getLines(Player player);
}
