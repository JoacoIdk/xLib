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

import java.util.Map;
import java.util.UUID;

public class HologramDeleteCommand extends XCommand {
    public HologramDeleteCommand() {
        super("delete");

        this.setDescription("Delete a hologram.");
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

        // Remove hologram

        defaultHologramHandler.deleteHologram(hologram);

        XConfig hologramConfig = plugin.getHandler(DefaultConfigHandler.class).getCacheConfig("holograms");

        hologramConfig.unset(name);

        holograms.remove(name);

        plugin.putAttachment("holograms", holograms);

        // Notify sender

        handle.sendMessage("<aqua>Deleted hologram <white>%s</white>.</aqua>", name);

        return CommandStatus.NONE;
    }
}
