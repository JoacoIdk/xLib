package me.zephi.whiskey.plugin.colors;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;

public class ColorsListCommand extends XCommand {
    private static final String[] COLORS = new String[] {
            "black",
            "dark_blue",
            "dark_green",
            "dark_aqua",
            "dark_red",
            "dark_purple",
            "gold",
            "gray",
            "dark_gray",
            "blue",
            "green",
            "aqua",
            "red",
            "light_purple",
            "yellow",
            "white",
            "obfuscated",
            "bold",
            "strikethrough",
            "underlined",
            "italic"
    };

    public ColorsListCommand() {
        super("list");

        this.setDescription("List available colors.");
        this.setUsage("/<command>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.values());
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        StringBuilder message = new StringBuilder("<gold>Colors:</gold>");

        for (String name : COLORS)
            message.append(String.format("\n<gold>- %1$s</gold> <%1$s>%1$s</%1$s> <<white>%1$s</white>>", name));

        handle.sendMessage(message.toString());

        return CommandStatus.NONE;
    }
}
