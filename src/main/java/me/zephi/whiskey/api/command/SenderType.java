package me.zephi.whiskey.api.command;

import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public enum SenderType {
    BLOCK("a block"),
    PLAYER("a player"),
    ENTITY("an entity"),
    CONSOLE("the console"),
    UNKNOWN("unknown");

    private final String friendlyName;
    SenderType(String friendlyName) {
        this.friendlyName = friendlyName;
    }

    public String getFriendlyName() {
        return friendlyName;
    }

    public static SenderType fromSender(CommandSender sender) {
        if (sender instanceof BlockCommandSender)
            return BLOCK;

        if (sender instanceof Player)
            return PLAYER;

        if (sender instanceof Entity)
            return ENTITY;

        if (sender instanceof ConsoleCommandSender)
            return CONSOLE;

        return UNKNOWN;
    }
}
