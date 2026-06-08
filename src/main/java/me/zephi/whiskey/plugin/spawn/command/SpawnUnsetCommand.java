package me.zephi.whiskey.plugin.spawn.command;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.plugin.spawn.SpawnHandler;

public class SpawnUnsetCommand extends XCommand {
    public SpawnUnsetCommand() {
        super("unset");

        this.setDescription("Unset server spawn.");
        this.setUsage("/<command>");
        this.setPermission("whiskey.command.spawn");
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        XPlugin plugin = handle.getPlugin();
        SpawnHandler handler = plugin.getHandler(SpawnHandler.class);

        XConfig config = handler.getConfig();

        config.clear();
        handler.setLocation(null);

        handle.sendMessage("<green>You have unset the server spawn.</green>");

        return CommandStatus.NONE;
    }
}
