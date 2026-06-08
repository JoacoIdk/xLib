package me.zephi.whiskey.api.command;

import lombok.Getter;
import lombok.Setter;
import me.zephi.whiskey.api.command.impl.XBukkitCommand;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import org.bukkit.Server;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;

import java.lang.reflect.Field;

@Depend(dependencies = "me.zephi.whiskey.api.config.DefaultConfigHandler")
public class DefaultCommandHandler extends XHandler {
    private CommandMap commandMap;
    @Getter @Setter
    private String messagesConfig = "messages";

    public void registerCommand(XCommand command) {
        registerCommand(new XBukkitCommand(plugin, command));
    }


    public void registerCommand(Command command) {
        Command registered = commandMap.getCommand(command.getName());

        if (registered != null)
            registered.unregister(commandMap);

        commandMap.register(plugin.getName(), command);
    }

    @Override
    public void onLoad() {
        try {
            Server server = plugin.getServer();
            Class<?> serverClass = server.getClass();
            Field field = serverClass.getDeclaredField("commandMap");

            field.setAccessible(true);

            commandMap = (CommandMap) field.get(server);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onEnable() {
        CommandStatus.loadConfigDefaults(plugin.getHandler(DefaultConfigHandler.class), messagesConfig);
    }

    @Override
    public void onDisable() {}
}
