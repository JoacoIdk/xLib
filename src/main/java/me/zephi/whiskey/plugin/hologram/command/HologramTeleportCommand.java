package me.zephi.whiskey.plugin.hologram.command;

import com.google.common.collect.Maps;
import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.hologram.DefaultHologramHandler;
import me.zephi.whiskey.api.hologram.Hologram;
import me.zephi.whiskey.api.plugin.XPlugin;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.Map;
import java.util.UUID;

public class HologramTeleportCommand extends XCommand {
    public HologramTeleportCommand() {
        super("teleport");

        this.setDescription("Teleports a hologram.");
        this.setUsage("/<command> <name>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() < 1)
            return CommandStatus.USAGE;

        String name = handle.readString();

        XPlugin plugin = handle.getPlugin();

        // Get the hologram id from name
        @SuppressWarnings("unchecked")
        Map<String, UUID> holograms = (Map<String, UUID>) plugin.getAttachment("holograms", Map.class);

        if (holograms == null)
            holograms = Maps.newConcurrentMap();

        UUID hologramId = holograms.get(name);

        if (hologramId == null) {
            handle.sendMessage("<aqua>That hologram does not exist.</aqua>");
            return CommandStatus.NONE;
        }

        // Get hologram object from id

        DefaultHologramHandler defaultHologramHandler = plugin.getHandler(DefaultHologramHandler.class);
        Hologram hologram = defaultHologramHandler.getHologram(hologramId);

        // Teleport hologram

        Location location = handle.getPlayer().getLocation();
        World world = location.getWorld();

        hologram.teleport(location);

        // Save changes to config

        XConfig hologramConfig = plugin.getHandler(DefaultConfigHandler.class).getCacheConfig("holograms").getSection(name);

        hologramConfig.set("world", world.getName());
        hologramConfig.set("x", location.getX());
        hologramConfig.set("y", location.getY());
        hologramConfig.set("z", location.getZ());

        // Notify sender

        handle.sendMessage("<aqua>Teleported the hologram <white>%s</white> to your location.</aqua>", name);

        return CommandStatus.NONE;
    }
}
