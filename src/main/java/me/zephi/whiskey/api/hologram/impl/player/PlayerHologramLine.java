package me.zephi.whiskey.api.hologram.impl.player;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketContainer;
import lombok.AccessLevel;
import lombok.Getter;
import me.zephi.whiskey.api.hologram.HologramUtil;
import me.zephi.whiskey.api.packet.DefaultPacketHandler;
import me.zephi.whiskey.api.plugin.XPlugin;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Getter
public class PlayerHologramLine {
    @Getter(AccessLevel.NONE)
    private final XPlugin plugin;
    private final DefaultPacketHandler packetHandler;

    @Getter(AccessLevel.NONE)
    private final Player player;

    private final int entityIntId;
    private final UUID entityId = UUID.randomUUID();
    private Component text = Component.text("");
    private Location location;

    private boolean spawned = false;

    public PlayerHologramLine(XPlugin plugin, Player player, Location location) {
        this.plugin = plugin;
        this.packetHandler = plugin.getHandler(DefaultPacketHandler.class);
        this.player = player;
        this.entityIntId = ThreadLocalRandom.current().nextInt() & Integer.MAX_VALUE;
        this.location = location;

        create();
    }

    public PlayerHologramLine(XPlugin plugin, Player player, Location location, Component text) {
        this.plugin = plugin;
        this.packetHandler = plugin.getHandler(DefaultPacketHandler.class);
        this.player = player;
        this.entityIntId = ThreadLocalRandom.current().nextInt() & Integer.MAX_VALUE;
        this.location = location;
        this.text = text;

        create();
    }

    private void update() {
        PacketContainer packet;

        // Spawn if needed

        if (!spawned) {
            packet = packetHandler.createPacket(PacketType.Play.Server.SPAWN_ENTITY);

            HologramUtil.addEntityInfoPacket(packet, EntityType.ARMOR_STAND, entityId, entityIntId, location);

            packetHandler.sendPacket(player, packet);

            spawned = true;
        }

        // Send location

        packet = packetHandler.createPacket(PacketType.Play.Server.ENTITY_TELEPORT);

        HologramUtil.addTeleportInfoPacket(packet, entityIntId, location);

        packetHandler.sendPacket(player, packet);

        // Send name

        packet = packetHandler.createPacket(PacketType.Play.Server.ENTITY_METADATA);

        HologramUtil.addMetadataInfoPacket(packet, packetHandler, entityIntId, text);

        packetHandler.sendPacket(player, packet);
    }

    public void create() {

        // Spawn

        PacketContainer packet = packetHandler.createPacket(PacketType.Play.Server.SPAWN_ENTITY);

        HologramUtil.addEntityInfoPacket(packet, EntityType.ARMOR_STAND, entityId, entityIntId, location);

        spawned = true;

        packetHandler.sendPacket(player, packet);

        // Name

        packet = packetHandler.createPacket(PacketType.Play.Server.ENTITY_METADATA);

        HologramUtil.addMetadataInfoPacket(packet, packetHandler, entityIntId, text);

        packetHandler.sendPacket(player, packet);
    }

    public void remove() {
        PacketContainer packet = packetHandler.createPacket(PacketType.Play.Server.ENTITY_DESTROY);

        HologramUtil.addRemoveInfoPacket(packet, entityIntId);

        spawned = false;
        packetHandler.sendPacket(player, packet);
    }

    public void setText(Component text) {
        this.text = text;

        update();
    }

    public void teleport(Location location) {
        this.location = location;

        update();
    }
}
