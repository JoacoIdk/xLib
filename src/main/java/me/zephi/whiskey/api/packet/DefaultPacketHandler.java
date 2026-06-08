package me.zephi.whiskey.api.packet;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.utility.MinecraftProtocolVersion;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.google.common.collect.Lists;
import com.viaversion.viaversion.api.Via;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ComponentSerializer;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Set;

@Depend(dependencies = { "ProtocolLib", "ViaVersion" })
public class DefaultPacketHandler extends XHandler {
    private final List<XPacketListener> listeners = Lists.newArrayList();

    @Override
    public void onLoad() {}

    @Override
    public void onEnable() {
        Iterable<PacketType> packetTypes = PacketType.values();
        Set<PacketType> filtered = ProtocolLibrary.getProtocolManager().getSendingFilterTypes();

        List<PacketType> registeredPacketTypes = Lists.newArrayList();

        for (PacketType type : packetTypes) {
            if (!type.isSupported())
                continue;

            if (filtered.contains(type))
                continue;

            registeredPacketTypes.add(type);
        }

        ProtocolLibrary.getProtocolManager().addPacketListener(new PacketAdapter(plugin.getLoader(), ListenerPriority.HIGHEST, registeredPacketTypes) {
            @Override
            public void onPacketReceiving(PacketEvent e) { handleEvent(e); }

            @Override
            public void onPacketSending(PacketEvent e) { handleEvent(e); }
        });
    }

    @Override
    public void onDisable() {}

    public void handleEvent(PacketEvent e) {
        XPacketEvent event = new XPacketEvent(e.getPlayer(), e.getPacket());

        callEvent(event);

        e.setPacket(event.getPacket());
        e.setCancelled(event.isCancelled());
    }

    public void callEvent(XPacketEvent event) {
        for (XPacketListener listener : listeners)
            listener.onPacketEvent(event);
    }

    public boolean isModernChatSupported() {
        return getServerProtocol() >= MinecraftProtocolVersion.getVersion(MinecraftVersion.CAVES_CLIFFS_1);
    }

    public ComponentSerializer<Component, ? extends Component, String> getServerSerializer() {
        if (!isModernChatSupported())
            return LegacyComponentSerializer.legacySection();

        return GsonComponentSerializer.gson();
    }

    public int getServerProtocol() {
        return MinecraftProtocolVersion.getCurrentVersion();
    }

    public int getPlayerProtocol(Player player) {
        return Via.getAPI().getPlayerVersion(player.getUniqueId());
    }

    public PacketContainer createPacket(PacketType type) {
        return ProtocolLibrary.getProtocolManager().createPacket(type);
    }

    public void sendPacket(Player player, PacketContainer packet) {
        ProtocolLibrary.getProtocolManager().sendServerPacket(player, packet);
    }

    public void receivePacket(Player player, PacketContainer packet) {
        ProtocolLibrary.getProtocolManager().receiveClientPacket(player, packet, true);
    }

    public void registerListener(XPacketListener listener) {
        listeners.add(listener);
    }
}
