package me.zephi.whiskey.plugin.spawn;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.command.impl.XHelpCommand;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.plugin.spawn.command.SpawnSetCommand;
import me.zephi.whiskey.plugin.spawn.command.SpawnUnsetCommand;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class SpawnCommand extends XCommand {
    public SpawnCommand() {
        super("spawn");

        this.setDescription("Spawn teleport and management.");
        this.setUsage("/<command> <help?>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);

        this.registerCommand(new SpawnSetCommand());
        this.registerCommand(new SpawnUnsetCommand());
        this.registerCommand(new XHelpCommand(this, "whiskey.command.spawn", "green"));
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() > 0)
            return CommandStatus.USAGE;

        Player player = handle.getPlayer();

        XPlugin plugin = handle.getPlugin();
        SpawnHandler handler = plugin.getHandler(SpawnHandler.class);

        Location location = handler.getLocation();

        if (location != null) {
            player.teleport(location);
            handle.sendMessage("<green>You have been teleported to spawn.</green>");
        } else {
            handle.sendMessage("<green>Spawn is not set.</green>");
        }

        return CommandStatus.NONE;
    }
}
