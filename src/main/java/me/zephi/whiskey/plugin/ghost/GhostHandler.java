package me.zephi.whiskey.plugin.ghost;

import com.comphenix.protocol.utility.MinecraftReflection;
import com.google.common.collect.Maps;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import me.zephi.whiskey.api.scheduler.DefaultSchedulerHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;

// Will do this later: On enable for player spawn a pig with noclip nms value set to true, set velocity to player's velocity
// and set player's velocity to 0 and teleport player to its location.
/* Example:
entity = player.getWorld().spawn(player.getLocation(), Pig.class);
((CraftEntity) entity).getHandle().noclip = true;
entity.setVelocity(new Vector(1, 0, 0));
 */
// Yes this requires NMS but it will be cool af in the server.
@Depend(dependencies = { "me.zephi.whiskey.api.scheduler.DefaultSchedulerHandler", "me.zephi.whiskey.api.command.DefaultCommandHandler" })
public class GhostHandler extends XHandler {
    private Map<UUID, UUID> players;

    @Override
    public void onLoad() {
        players = Maps.newConcurrentMap();
    }

    @Override
    public void onEnable() {
        DefaultSchedulerHandler defaultSchedulerHandler = plugin.getHandler(DefaultSchedulerHandler.class);

        defaultSchedulerHandler.scheduleSyncRepeatingTask(new GhostRunnable(this), 1L, 1L);

        DefaultCommandHandler defaultCommandHandler = plugin.getHandler(DefaultCommandHandler.class);

        defaultCommandHandler.registerCommand(new GhostCommand());
    }

    @Override
    public void onDisable() {}

    public boolean togglePlayer(Player player) {
        UUID id = player.getUniqueId();
        boolean toggle = players.containsKey(id);

        if (toggle)
            players.remove(id);
        else {
            ArmorStand stand = player.getWorld().spawn(player.getLocation(), ArmorStand.class);
            stand.setVisible(false);
            stand.setInvulnerable(true);

            try {
                Method handleMethod = stand.getClass().getDeclaredMethod("getHandle");

                Class<?> entityClass = MinecraftReflection.getEntityClass();

                Field field = entityClass.getDeclaredField("noclip");

                Object nmsEntity = handleMethod.invoke(stand);

                field.set(nmsEntity, true);
            } catch (NoSuchFieldException | NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }

            players.put(id, null);
        }

        return !toggle;
    }

    public boolean isEnabled(Player player) {
        return players.contains(player.getUniqueId());
    }
}
