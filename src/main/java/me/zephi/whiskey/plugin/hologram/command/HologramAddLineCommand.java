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

import java.util.Map;
import java.util.UUID;

public class HologramAddLineCommand extends XCommand {
    public HologramAddLineCommand() {
        super("addline");

        this.setDescription("Adds a line to a hologram.");
        this.setUsage("/<command> <name> <line>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() < 2)
            return CommandStatus.USAGE;

        String name = handle.readString();
        String line = handle.readJoinedStringArray();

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

        // Add line to hologram

        Component component = ColorUtil.translateColorCodes(line)[0];

        hologram.addLine(component);

        // Save changes to config

        XConfig hologramConfig = plugin.getHandler(DefaultConfigHandler.class).getCacheConfig("holograms").getSection(name);

        hologramConfig.set("text", ColorUtil.serializeComponent(hologram.getText()));

        // Notify sender

        handle.sendMessage("<aqua>Added line </aqua>%s<aqua> to the hologram <white>%s</white>.</aqua>", line, name);

        return CommandStatus.NONE;
    }
}
