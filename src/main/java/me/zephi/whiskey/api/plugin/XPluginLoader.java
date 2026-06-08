package me.zephi.whiskey.api.plugin;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

@Getter
public abstract class XPluginLoader extends JavaPlugin {
    private XPlugin plugin;
    private boolean loaderEnabled = false;

    @Override
    public void onLoad() {
        String[] dependencies;

        Class<? extends XPlugin> pluginClass = getPluginClass();

        try {
            Constructor<? extends XPlugin> constructor = pluginClass.getConstructor(XPluginLoader.class);

            constructor.setAccessible(true);

            plugin = constructor.newInstance(this);
        } catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
            getLogger().warning("[Loader] Plugin did not state custom constructor using loader argument, trying empty constructor and setting the loader field.");
        }

        try {
            Constructor<? extends XPlugin> constructor = pluginClass.getConstructor();

            constructor.setAccessible(true);

            plugin = constructor.newInstance();

            Field field = XPlugin.class.getDeclaredField("loader");

            field.setAccessible(true);

            field.set(plugin, this);
        } catch (NoSuchMethodException | InvocationTargetException | InstantiationException |
                 IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            getLogger().warning("[Loader] Plugin constructor missing, disabling...");

            this.getPluginLoader().disablePlugin(this);

            return;
        }

        if (pluginClass.isAnnotationPresent(Depend.class))
            dependencies = pluginClass.getAnnotation(Depend.class).dependencies();
        else
            dependencies = new String[]{  };

        for (String dependency : dependencies) {
            if (getServer().getPluginManager().isPluginEnabled(dependency))
                continue;

            getLogger().warning(String.format("[Loader] Plugin dependency %s was not found. (Is it listed in plugin.yml?)", dependency));

            this.getPluginLoader().disablePlugin(this);

            return;
        }

        plugin.load();
    }

    @Override
    public void onEnable() {
        if (loaderEnabled)
            return;

        loaderEnabled = true;
        plugin.enable();
    }

    @Override
    public void onDisable() {
        if (!loaderEnabled)
            return;

        loaderEnabled = false;
        plugin.disable();
    }

    public static XPlugin getXPlugin(Class<? extends XPluginLoader> loaderClass) {
        return getPlugin(loaderClass).getPlugin();
    }

    public static<T extends XPlugin> T getXPlugin(Class<? extends XPluginLoader> loaderClass, Class<T> clazz) {
        return clazz.cast(getXPlugin(loaderClass));
    }

    public static<T extends XHandler> T getXHandler(Class<? extends XPluginLoader> pluginLoaderClass, Class<T> handlerClass) {
        return XPluginLoader.getXPlugin(pluginLoaderClass).getHandler(handlerClass);
    }

    public abstract Class<? extends XPlugin> getPluginClass();
}
