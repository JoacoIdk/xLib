package me.zephi.whiskey.plugin.colors;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.command.impl.XHelpCommand;

public class ColorsCommand extends XCommand {

    public ColorsCommand() {
        super("colors", "colours");

        this.setDescription("Interaction with colors.");
        this.setUsage("/<command> help");
        this.setPermission(null);
        this.setSenderTypes(SenderType.values());

        this.registerCommand(new ColorsListCommand());
        this.registerCommand(new ColorsTryCommand());

        this.registerCommand(new XHelpCommand(this, null, "gold"));
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        return CommandStatus.USAGE;
    }
}
