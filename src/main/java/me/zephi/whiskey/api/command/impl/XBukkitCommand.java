package me.zephi.whiskey.api.command.impl;

import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.api.util.ColorUtil;
import me.zephi.whiskey.api.util.StringUtil;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.Arrays;
import java.util.stream.Collectors;

public class XBukkitCommand extends Command {
    private final XPlugin plugin;
    private final XCommand command;

    public XBukkitCommand(XPlugin plugin, XCommand command) {
        super(command.getMainAlias(), command.getDescription(), command.getUsage(), Arrays.asList(command.getSecondaryAliases()));
        this.plugin = plugin;
        this.command = command;
    }

    @Override
    public boolean execute(CommandSender sender, String label, String[] args) {
        BukkitAudiences provider = plugin.getAudienceProvider();

        CommandStatus status;

        String joinedArguments = String.join(" ", args);
        XCommandExecutor correspondingCommand = command.getCommand(label, joinedArguments);

        try {
            if (!testPermissionSilent(sender) || !correspondingCommand.testPermission(sender))
                status = CommandStatus.NO_PERMISSION;
            else if (!Arrays.asList(correspondingCommand.getSenderTypes()).contains(SenderType.fromSender(sender)))
                status = CommandStatus.INVALID_SENDER;
            else
                status = correspondingCommand.run(plugin, provider.sender(sender), sender);

            if (status == null) {
                status = CommandStatus.WARNING;
                plugin.getLogger().warning(String.format("Command %s returned null status.", label));
            }
        } catch (Exception e) {
            e.printStackTrace();
            status = CommandStatus.ERROR;
        }

        String message = status.getMessage(plugin.getHandler(DefaultConfigHandler.class), "messages");

        if (message != null) {
            if (status == CommandStatus.USAGE)
                message = message.replace(
                                "<usage>",
                                correspondingCommand.getUsage().replace(
                                                "<command>",
                                                correspondingCommand.getLabel()
                                        )
                        );

            if (status == CommandStatus.INVALID_SENDER)
                message = message.replace(
                                "<types>",
                                StringUtil.prettyJoin(
                                        ", ",
                                        " or ",
                                        Arrays.stream(correspondingCommand.getSenderTypes())
                                                .map(SenderType::getFriendlyName)
                                                .collect(Collectors.toList())
                                                .toArray(new String[]{})
                                )
                        );

            ColorUtil.sendMessage(provider.sender(sender), message);
        }

        return true;
    }
}
