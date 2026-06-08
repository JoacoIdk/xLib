package me.zephi.whiskey.api.hologram;

import net.kyori.adventure.text.Component;
import org.bukkit.Location;

import java.util.UUID;

public interface Hologram {
    double SEPARATOR = 0.3;

    default double getOffset(int index) {
        return -(index * SEPARATOR) + (getSize() * SEPARATOR / 2);

        // Example offset for index 1 with 1 line
        // -(1 * 0.3) + (1 * 0.3 / 2)
        // -0.3 + (0.3 / 2)
        // -0.3 + 0.15
        // -0.15

        // Example offset for index 2 with 2 lines
        // -(2 * 0.3) + (2 * 0.3 / 2)
        // -0.6 + (0.6 / 2)
        // -0.6 + 0.3
        // -0.3

        // Example offset for index 4 with 8 lines
        // -(4 * 0.3) + (8 * 0.3 / 2)
        // -1.2 + (2.4 / 2)
        // -1.2 + 1.2
        // 0

        // Example offset for index 1 with 8 lines
        // -(1 * 0.3) + (8 * 0.3 / 2)
        // -0.3 + (2.4 / 2)
        // -0.3 + 1.2
        // 0.9

        // Example offset for index 2 with 5 lines
        // -(2 * 0.3) + (5 * 0.3 / 2)
        // -0.6 + (1.5 / 2)
        // -0.6 + 0.75
        // 0.15
    }

    UUID getHologramId();
    Location getLocation();
    void addLine(Component line);
    void setLine(int index, Component line);
    void insertLine(int index, Component line);
    void removeLine(int index);
    Component getLine(int index);
    int getSize();
    Component getText();
    void teleport(Location location);
    void create();
    void remove();
}
