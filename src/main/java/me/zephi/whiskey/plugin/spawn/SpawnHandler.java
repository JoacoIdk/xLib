package me.zephi.whiskey.plugin.spawn;

import lombok.Getter;
import lombok.Setter;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import org.bukkit.Location;
import org.bukkit.World;

@Getter
@Depend(dependencies = { "me.zephi.whiskey.api.command.DefaultCommandHandler", "me.zephi.whiskey.api.event.DefaultEventHandler" })
public class SpawnHandler extends XHandler {
    private XConfig config;
    @Setter
    private Location location;

    @Override
    public void onLoad() {
        DefaultConfigHandler defaultConfigHandler = plugin.getHandler(DefaultConfigHandler.class);

        config = defaultConfigHandler.getCacheConfig("spawn");
    }

    @Override
    public void onEnable() {
        String worldName = config.getString("world");

        if (worldName == null) {
            location = null;
        } else {
            World world = plugin.getServer().getWorld(worldName);

            double x = config.getDouble("x");
            double y = config.getDouble("y");
            double z = config.getDouble("z");

            float yaw = config.getDouble("yaw").floatValue();
            float pitch = config.getDouble("pitch").floatValue();

            location = new Location(world, x, y, z, yaw, pitch);
        }

        plugin.getHandler(DefaultCommandHandler.class).registerCommand(new SpawnCommand());
        plugin.getHandler(DefaultEventHandler.class).registerListener(new SpawnListener(this));
    }

    @Override
    public void onDisable() {}
}
