package me.zephi.whiskey.plugin.config;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.command.impl.XHelpCommand;

public class ConfigCommand extends XCommand {
    public ConfigCommand() {
        super("config");

        this.setDescription("Command to edit config files.");
        this.setUsage("/<command> help");
        this.setPermission("whiskey.command.config");
        this.setSenderTypes(SenderType.values());

        //this.registerCommand(new ConfigSetCommand()); One day I'll uncomment this
        this.registerCommand(new ConfigGetCommand());

        this.registerCommand(new XHelpCommand(this, null, "red"));
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        return CommandStatus.USAGE;
    }
}
