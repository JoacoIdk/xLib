package me.zephi.whiskey.api.command.impl;

import lombok.AccessLevel;
import lombok.Getter;
import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.plugin.XPlugin;
import net.kyori.adventure.audience.Audience;
import org.bukkit.command.CommandSender;

@Getter
public class XCommandExecutor {
    @Getter(AccessLevel.NONE)
    private final XCommand command;
    private final String label;
    private final String[] args;

    public XCommandExecutor(XCommand command, String label, String[] args) {
        this.command = command;
        this.label = label;
        this.args = args;
    }

    public CommandStatus run(XPlugin plugin, Audience audience, CommandSender sender) {
        return command.onCommand(new CommandHandle(plugin, audience, sender, label, args));
    }

    public String getUsage() {
        return command.getUsage();
    }

    public String getPermission() {
        return command.getPermission();
    }

    public SenderType[] getSenderTypes() {
        return command.getSenderTypes();
    }

    public boolean testPermission(CommandSender sender) {
        if (getPermission() == null || getPermission().length() == 0)
            return true;

        for (String p : getPermission().split(";"))
            if (sender.hasPermission(p))
                return true;

        return false;
    }
}
