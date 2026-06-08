package me.zephi.whiskey.plugin.config;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.util.ColorUtil;

public class ConfigGetCommand extends XCommand {
    public ConfigGetCommand() {
        super("get");

        this.setDescription("Gets config values.");
        this.setUsage("/<command> <file> <path>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.values());
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() < 2)
            return CommandStatus.USAGE;

        String file = handle.readString();
        XConfig config = handle.getPlugin().getHandler(DefaultConfigHandler.class).loadConfig(file);

        if (config == null) {
            ColorUtil.sendMessage(handle.getAudience(), "");
            handle.sendMessage("<red>Config %s does not exist.</red>", file);
            return CommandStatus.NONE;
        }

        String path = handle.readString();
        Object object = config.get(path);

        if (object == null) {
            handle.sendMessage("<red>Path %s for config %s is not set.</red>", path, file);
            return CommandStatus.NONE;
        }

        String objectClassName = object.getClass().getSimpleName();

        String message = String.format("<red>Value (%s):</red>\n%s", objectClassName, object);

        handle.sendMessage(message);

        return CommandStatus.NONE;
    }
}
