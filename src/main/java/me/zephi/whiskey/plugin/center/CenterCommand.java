package me.zephi.whiskey.plugin.center;

import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;
import me.zephi.whiskey.api.command.impl.XCommand;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class CenterCommand extends XCommand {
    public CenterCommand() {
        super("center");

        this.setDescription("Centers the player's camera.");
        this.setUsage("/<command>");
        this.setPermission(null);
        this.setSenderTypes(SenderType.PLAYER);
    }

    @Override
    public CommandStatus onCommand(CommandHandle handle) {
        Player player = handle.getPlayer();

        Location location = player.getLocation();

        float yaw = location.getYaw();

        Location centered = location.getBlock().getLocation();

        float centeredYaw = getYaw(yaw + 180) - 180; // From [-180.0 - 180.0] to [0.0 - 360.0] and back

        centered.add(0.5, 0.0, 0.5);

        centered.setYaw(centeredYaw);
        centered.setPitch(0f);

        player.teleport(centered);

        handle.sendMessage("<gold>Centered your location.</gold>");

        return CommandStatus.NONE;
    }

    public float getYaw(float yaw) {
        if (yaw >= 135 && yaw < 225) // North
            return 180;

        if (yaw >= 225 && yaw < 315) // East
            return 270;

        if (yaw >= 45 && yaw < 135) // West
            return 90;

        return 0; // South
    }
}
