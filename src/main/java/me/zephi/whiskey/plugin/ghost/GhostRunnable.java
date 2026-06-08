package me.zephi.whiskey.plugin.ghost;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class GhostRunnable implements Runnable {
    private final GhostHandler ghostHandler;

    public GhostRunnable(GhostHandler ghostHandler) {
        this.ghostHandler = ghostHandler;
    }

    @Override
    public void run() {
        for (Player player : ghostHandler.getServer().getOnlinePlayers())
            updatePlayer(player);
    }

    public void updatePlayer(Player player) {
        if (!ghostHandler.isEnabled(player))
            return;

        Location location = player.getLocation();
        Vector velocity = player.getVelocity();

        double x = location.getX() + velocity.getX();
        double y = location.getY() + velocity.getY();
        double z = location.getZ() + velocity.getZ();

        Location teleport = location.add(x, y, z);

        player.teleport(teleport);
        player.setVelocity(new Vector());
    }
}
