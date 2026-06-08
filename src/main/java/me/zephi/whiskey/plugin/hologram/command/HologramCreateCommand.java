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
import me.zephi.whiskey.api.util.ColorUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;

public class HologramCreateCommand extends XCommand {
    public HologramCreateCommand() {
        super("create");

        this.setDescription("Create a hologram.");
        this.setUsage("/<command> <name> <first line>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() < 2)
            return CommandStatus.USAGE;

        Player player = handle.getPlayer();

        String name = handle.readString();
        String line = handle.readJoinedStringArray();

        XPlugin plugin = handle.getPlugin();

        // Create hologram

        DefaultHologramHandler defaultHologramHandler = plugin.getHandler(DefaultHologramHandler.class);

        Location location = player.getLocation();
        World world = location.getWorld();
        Component component = ColorUtil.translateColorCodes(line)[0];

        Hologram hologram = defaultHologramHandler.createPublicHologram(location, component);

        // Save in plugin attachments

        @SuppressWarnings("unchecked")
        Map<String, UUID> holograms = (Map<String, UUID>) plugin.getAttachment("holograms", Map.class);

        if (holograms == null)
            holograms = Maps.newConcurrentMap();

        holograms.put(name, hologram.getHologramId());

        plugin.putAttachment("holograms", holograms);

        // Save in config

        XConfig hologramConfig = plugin.getHandler(DefaultConfigHandler.class).getCacheConfig("holograms").getSection(name);

        hologramConfig.set("text", ColorUtil.serializeComponent(component));
        hologramConfig.set("world", world.getName());
        hologramConfig.set("x", location.getX());
        hologramConfig.set("y", location.getY());
        hologramConfig.set("z", location.getZ());

        // Notify sender

        handle.sendMessage("<aqua>Created hologram <white>%s</white> at your location.</aqua>", name);

        return CommandStatus.NONE;
    }
}
