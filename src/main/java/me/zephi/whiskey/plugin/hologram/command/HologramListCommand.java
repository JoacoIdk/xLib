package me.zephi.whiskey.plugin.hologram.command;

import com.google.common.collect.Maps;
import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.plugin.XPlugin;

import java.util.Map;
import java.util.UUID;

public class HologramListCommand extends XCommand {
    public HologramListCommand() {
        super("list");

        this.setDescription("Lists all holograms.");
        this.setUsage("/<command>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER, SenderType.CONSOLE);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        XPlugin plugin = handle.getPlugin();

        // Get all holograms

        @SuppressWarnings("unchecked")
        Map<String, UUID> holograms = (Map<String, UUID>) plugin.getAttachment("holograms", Map.class);

        if (holograms == null)
            holograms = Maps.newConcurrentMap();

        // Notify sender

        handle.sendMessage("");
        handle.sendMessage("<aqua>Holograms:</aqua>");

        for (String name : holograms.keySet())
            handle.sendMessage("<aqua>- <white>%s</white></aqua>", name);

        handle.sendMessage("");

        return CommandStatus.NONE;
    }
}
