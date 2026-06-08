package me.zephi.whiskey.api.command;

import me.zephi.whiskey.api.config.DefaultConfigHandler;

public enum CommandStatus {
    NONE,
    INVALID_SENDER("<red>You can only use this command if you are <types>.</red>"),
    NO_PERMISSION("<red>You do not have permission to execute this action.</red>"),
    USAGE("<red>Wrong command usage.</red>\n<red><usage></red>"),
    WARNING("<yellow>The command has returned a warning message, please notify an administrator.</yellow>"),
    ERROR("<dark_red>The command has returned an error message, please notify an administrator.</dark_red>");

    private final String defaultMessage;

    CommandStatus() {
        this(null);
    }

    CommandStatus(String defaultMessage) {
        this.defaultMessage = defaultMessage;
    }

    public static void loadConfigDefaults(DefaultConfigHandler defaultConfigHandler, String messageConfig) {
        for (CommandStatus status : values())
            status.getMessage(defaultConfigHandler, messageConfig);
    }

    public String getMessage(DefaultConfigHandler defaultConfigHandler, String messageConfig) {
        if (defaultMessage == null)
            return null;

        return defaultConfigHandler.getCacheConfig(messageConfig).getString(name().toLowerCase().replace('_', '-'), defaultMessage);
    }
}
