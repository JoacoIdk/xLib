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

public class HologramInsertLineCommand extends XCommand {
    public HologramInsertLineCommand() {
        super("insertline");

        this.setDescription("Inserts a line to a hologram.");
        this.setUsage("/<command> <name> <line index> <line>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        if (handle.size() < 3)
            return CommandStatus.USAGE;

        String name = handle.readString();
        Integer index = handle.readInt();
        String line = handle.readJoinedStringArray();

        if (index == null)
            return CommandStatus.USAGE;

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

        if (index >= hologram.getSize() || index < 0) {
            handle.sendMessage("<aqua>That line does not exist.</aqua>");
            return CommandStatus.NONE;
        }

        Component component = ColorUtil.translateColorCodes(line)[0];

        hologram.addLine(component);

        // Save changes to config

        XConfig hologramConfig = plugin.getHandler(DefaultConfigHandler.class).getCacheConfig("holograms").getSection(name);

        hologramConfig.set("text", ColorUtil.serializeComponent(hologram.getText()));

        // Notify sender

        handle.sendMessage("<aqua>Inserted line </aqua>%s<aqua> to the hologram <white>%s</white> in the index <white>%d</white>.</aqua>", line, name, index);

        return CommandStatus.NONE;
    }
}
