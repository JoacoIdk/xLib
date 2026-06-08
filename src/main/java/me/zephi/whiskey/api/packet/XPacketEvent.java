package me.zephi.whiskey.api.packet;

import com.comphenix.protocol.events.PacketContainer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

@Getter
@RequiredArgsConstructor
public class XPacketEvent /*extends BaseEvent */implements Cancellable {
    private final Player player;
    private final PacketContainer packet;

    @Setter
    private boolean cancelled = false;
}
