package me.zephi.whiskey.api.command.impl;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.util.StringUtil;

public class XHelpCommand extends XCommand {
    private final XCommand base;
    private final String color;

    public XHelpCommand(XCommand base, String permission, String color) {
        super("help");

        this.setDescription("Help for this command.");
        this.setUsage("/<command> <page?>");
        this.setPermission(permission);
        this.setSenderTypes(SenderType.values());

        this.base = base;
        this.color = color;
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        Integer pageIndex = handle.readInt();

        if (pageIndex == null)
            pageIndex = 1;

        int endIndex = pageIndex * 7;
        int startIndex = endIndex - 7;

        if (startIndex < 0 || startIndex >= base.getCommands().size()) {
            handle.sendMessage("<red>That page does not exist.</red>");
            return CommandStatus.NONE;
        }

        String baseAlias = base.getMainAlias();
        String prettyBaseAlias = StringUtil.capitalize(baseAlias);
        int maxPages = (int) Math.ceil(base.getCommands().size() / 7.0);

        handle.sendMessage("");
        handle.sendMessage("<%s>%s - Help</%1$s> <gray>(Page %d/%d)</gray>", color, prettyBaseAlias, pageIndex, maxPages);

        for (int index = startIndex; index < endIndex; index++) {
            if (index >= base.getCommands().size())
                break;

            XCommand command = base.getCommands().get(index);

            String commandAlias = baseAlias + " " + command.getMainAlias();
            String commandDescription = command.getDescription();

            handle.sendMessage("<%1$s>- /%2$s - %3$s</%1$s>", color, commandAlias, commandDescription);
        }

        handle.sendMessage("");

        return CommandStatus.NONE;
    }
}