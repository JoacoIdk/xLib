package me.zephi.whiskey.plugin.hologram;

import com.google.common.collect.Maps;
import lombok.Getter;
import me.zephi.whiskey.api.command.DefaultCommandHandler;
import me.zephi.whiskey.api.config.DefaultConfigHandler;
import me.zephi.whiskey.api.config.XConfig;
import me.zephi.whiskey.api.hologram.DefaultHologramHandler;
import me.zephi.whiskey.api.hologram.Hologram;
import me.zephi.whiskey.api.plugin.Depend;
import me.zephi.whiskey.api.plugin.XHandler;
import me.zephi.whiskey.api.util.ColorUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.Map;
import java.util.UUID;

@Getter
@Depend(dependencies = { "me.zephi.whiskey.api.hologram.DefaultHologramHandler", "me.zephi.whiskey.api.command.DefaultCommandHandler" })
public class HologramHandler extends XHandler {
    private XConfig config;

    @Override
    public void onLoad() {
        DefaultConfigHandler defaultConfigHandler = plugin.getHandler(DefaultConfigHandler.class);

        config = defaultConfigHandler.getCacheConfig("holograms");
    }

    @Override
    public void onEnable() {
        Map<String, UUID> holograms = Maps.newConcurrentMap();

        for (String name : config.keys()) {
            XConfig section = config.getSection(name);

            String configText = section.getString("text");
            String configWorld = section.getString("world");

            if (configText == null || configWorld == null)
                continue;

            Component[] text = ColorUtil.translateColorCodes(configText);
            World world = plugin.getServer().getWorld(configWorld);
            double x = section.getDouble("x");
            double y = section.getDouble("y");
            double z = section.getDouble("z");

            if (world == null)
                continue;

            Location location = new Location(world, x, y, z);

            Hologram hologram = plugin.getHandler(DefaultHologramHandler.class).createPublicHologram(location, text);

            holograms.put(name, hologram.getHologramId());

            getLogger().info(String.format("Loaded hologram %s.", name));
        }

        putAttachment("holograms", holograms);

        plugin.getHandler(DefaultCommandHandler.class).registerCommand(new HologramCommand());
    }

    @Override
    public void onDisable() {}
}
