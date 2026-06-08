package me.zephi.whiskey.plugin.spawn.command;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.plugin.spawn.SpawnHandler;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class SpawnSetCommand extends XCommand {
    public SpawnSetCommand() {
        super("set");

        this.setDescription("Set server spawn.");
        this.setUsage("/<command>");
        this.setPermission("whiskey.command.spawn");
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        Player player = handle.getPlayer();
        Location location = player.getLocation();

        XPlugin plugin = handle.getPlugin();
        SpawnHandler handler = plugin.getHandler(SpawnHandler.class);

        XConfig config = handler.getConfig();

        World world = location.getWorld();
        String worldName = world.getName();

        double x = location.getX();
        double y = location.getY();
        double z = location.getZ();

        float yaw = location.getYaw();
        float pitch = location.getPitch();

        config.setString("world", worldName);

        config.setDouble("x", x);
        config.setDouble("y", y);
        config.setDouble("z", z);

        config.setFloat("yaw", yaw);
        config.setFloat("pitch", pitch);

        handler.setLocation(location);

        handle.sendMessage("<green>Set spawn to your current location.</green>");

        return CommandStatus.NONE;
    }
}
