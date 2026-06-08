package me.zephi.whiskey.plugin.colors;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;

public class ColorsTryCommand extends XCommand {
    public ColorsTryCommand() {
        super("try");

        this.setDescription("Try a message with color.");
        this.setUsage("/<command> <message...>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.values());
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() < 1)
            return CommandStatus.USAGE;

        String message = String.format("<gold>Text:</gold>\n%s", handle.readJoinedStringArray());

        handle.sendMessage(message);

        return CommandStatus.NONE;
    }
}
