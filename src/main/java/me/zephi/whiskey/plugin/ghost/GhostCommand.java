package me.zephi.whiskey.plugin.ghost;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import me.zephi.whiskey.api.plugin.XPlugin;
import org.bukkit.entity.Player;

public class GhostCommand extends XCommand {
    public GhostCommand() {
        super("ghost");

        this.setDescription("Removes the player's hitbox while they are flying.");
        this.setUsage("/<command>");
        this.setPermission("whiskey.command.ghost");
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        Player player = handle.getPlayer();

        XPlugin plugin = handle.getPlugin();
        GhostHandler ghostHandler = plugin.getHandler(GhostHandler.class);

        boolean toggle = ghostHandler.togglePlayer(player);
        String prettyToggle = toggle ? "<green>enabled</green>" : "<red>disabled</red>";

        handle.sendMessage("<gold>Your ghost mode has been %s.</gold>", prettyToggle);

        return CommandStatus.NONE;
    }
}
