package me.zephi.whiskey.api.hologram;

import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.WrappedDataWatcher;
import com.google.common.collect.Lists;
import me.zephi.whiskey.api.packet.DefaultPacketHandler;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

import java.util.Optional;
import java.util.UUID;

public class HologramUtil {
    public static void addEntityInfoPacket(PacketContainer container, EntityType type, UUID id, int eid, Location location) {
        container.getIntegers().writeSafely(0, eid);
        container.getEntityTypeModifier().writeSafely(0, type);
        container.getUUIDs().writeSafely(0, id);

        StructureModifier<Double> doubles = container.getDoubles();
        doubles.writeSafely(0, location.getX());
        doubles.writeSafely(1, location.getY());
        doubles.writeSafely(2, location.getX());
    }

    public static void addMetadataInfoPacket(PacketContainer container, DefaultPacketHandler manager, int eid, Component component) {
        container.getIntegers().writeSafely(0, eid);

        WrappedDataWatcher.Serializer serializerBytes = WrappedDataWatcher.Registry.get(Byte.class);
        WrappedDataWatcher.Serializer serializerBoolean = WrappedDataWatcher.Registry.get(Boolean.class);

        WrappedDataWatcher dataWatcher = new WrappedDataWatcher();

        dataWatcher.setObject(0, serializerBytes, 0x20);
        editEntityComponentWatcher(dataWatcher, manager, component);
        dataWatcher.setObject(3, serializerBoolean, true);
        dataWatcher.setObject(15, serializerBytes, 0x10);

        container.getDataWatcherModifier().writeSafely(0, dataWatcher);
    }

    public static void addTeleportInfoPacket(PacketContainer container, int eid, Location location) {
        container.getIntegers().writeSafely(0, eid);

        StructureModifier<Double> doubles = container.getDoubles();
        doubles.writeSafely(0, location.getX());
        doubles.writeSafely(1, location.getY());
        doubles.writeSafely(2, location.getX());
    }

    public static void addRemoveInfoPacket(PacketContainer container, int eid) {
        container.getIntLists().writeSafely(0, Lists.newArrayList(eid));
    }

    public static void editEntityComponentWatcher(WrappedDataWatcher dataWatcher, DefaultPacketHandler manager, Component component) {
        if (manager.isModernChatSupported()) {
            WrappedDataWatcher.Serializer serializerComponent = WrappedDataWatcher.Registry.getChatComponentSerializer(true);

            Optional<?> optionalComponent = Optional.of(WrappedChatComponent.fromJson(manager.getServerSerializer().serialize(component)));

            dataWatcher.setObject(2, serializerComponent, optionalComponent);

            return;
        }

        dataWatcher.setObject(2, manager.getServerSerializer().serialize(component));
    }
}
