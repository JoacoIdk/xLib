package me.zephi.whiskey.plugin;

import lombok.Getter;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.event.DefaultEventHandler;
import me.zephi.whiskey.api.hologram.DefaultHologramHandler;
import me.zephi.whiskey.api.packet.DefaultPacketHandler;
import me.zephi.whiskey.api.plugin.XPlugin;
import me.zephi.whiskey.api.plugin.XPluginLoader;
import me.zephi.whiskey.api.scheduler.DefaultSchedulerHandler;
import me.zephi.whiskey.plugin.center.CenterCommand;
import me.zephi.whiskey.plugin.colors.ColorsCommand;
import me.zephi.whiskey.plugin.config.ConfigCommand;
import me.zephi.whiskey.plugin.ghost.GhostHandler;
import me.zephi.whiskey.plugin.gravity.GravityHandler;
import me.zephi.whiskey.plugin.hologram.HologramHandler;
import me.zephi.whiskey.plugin.spawn.SpawnHandler;
import org.bukkit.Bukkit;

@Getter
public final class Whiskey extends XPlugin {
    private String versionName = "Unknown";
    private String serverName = "Bukkit";

    private XConfig defaultConfiguration;
    private XConfig messageConfiguration;

    @Override
    public void onLoad() {

        // Check server software

        versionName = Bukkit.getBukkitVersion().split("-")[0];
        serverName = Bukkit.getVersion().split(" ")[0];

        getLogger().info(String.format("Running on spigot %s.", versionName));
        getLogger().info(String.format("Spigot brand %s.", serverName));

        // Register basic handlers

        registerHandler(DefaultConfigHandler.class);
        registerHandler(DefaultCommandHandler.class);
        registerHandler(DefaultEventHandler.class);
        registerHandler(DefaultPacketHandler.class);
        registerHandler(DefaultSchedulerHandler.class);

        // Register extra handlers

        registerHandler(DefaultHologramHandler.class);
    }

    @Override
    public void onEnable() {

        // Load configuration

        DefaultConfigHandler defaultConfigHandler = getHandler(DefaultConfigHandler.class);

        defaultConfiguration = defaultConfigHandler.getCacheConfig("config");
        messageConfiguration = defaultConfigHandler.getCacheConfig("messages");

        // Register optional handlers

        if (defaultConfiguration.getBoolean("handle-holograms", true))
            registerHandler(HologramHandler.class);

        if (defaultConfiguration.getBoolean("handle-spawn", true))
            registerHandler(SpawnHandler.class);

        if (defaultConfiguration.getBoolean("disable-gravity", true))
            registerHandler(GravityHandler.class);

        if (defaultConfiguration.getBoolean("allow-ghost", true))
            registerHandler(GhostHandler.class);

        // Register commands

        DefaultCommandHandler defaultCommandHandler = getHandler(DefaultCommandHandler.class);

        defaultCommandHandler.registerCommand(new CenterCommand());
        defaultCommandHandler.registerCommand(new ColorsCommand());
        defaultCommandHandler.registerCommand(new ConfigCommand());
    }

    @Override
    public void onDisable() {
        // Disable stuff.
    }

    public static Whiskey get() {
        return XPluginLoader.getXPlugin(WhiskeyLoader.class, Whiskey.class);
    }
}
