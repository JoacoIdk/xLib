package me.zephi.whiskey.plugin.hologram;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.command.impl.XHelpCommand;
import me.zephi.whiskey.plugin.hologram.command.*;

public class HologramCommand extends XCommand {
    public HologramCommand() {
        super("hologram", "holo");

        this.setDescription("Basic hologram creation and modification.");
        this.setUsage("/<command> help");
        this.setPermission("whiskey.command.hologram");
        this.setSenderTypes(SenderType.PLAYER, SenderType.CONSOLE);

        this.registerCommand(new HologramCreateCommand());
        this.registerCommand(new HologramDeleteCommand());
        this.registerCommand(new HologramListCommand());
        this.registerCommand(new HologramAddLineCommand());
        this.registerCommand(new HologramRemoveLineCommand());
        this.registerCommand(new HologramEditLineCommand());
        this.registerCommand(new HologramInsertLineCommand());
        this.registerCommand(new HologramListLinesCommand());
        this.registerCommand(new HologramTeleportCommand());
        this.registerCommand(new HologramReloadCommand());

        this.registerCommand(new XHelpCommand(this, null, "aqua"));
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        return CommandStatus.USAGE;
    }
}
