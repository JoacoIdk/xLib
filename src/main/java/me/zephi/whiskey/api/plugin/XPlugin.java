package me.zephi.whiskey.api.plugin;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import lombok.Getter;
import lombok.NonNull;
import me.zephi.whiskey.api.config.XConfig;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@Getter
public abstract class XPlugin {
    @NonNull
    protected final XPluginLoader loader;

    private int state = 0;

    private BukkitAudiences audienceProvider;

    private Map<Class<? extends XHandler>, List<String>> pending;
    private List<XHandler> handlers;
    private Map<String, Object> attachments;
    private Map<String, XConfig> configurations;

    public XPlugin() {
        loader = null;
    }

    public XPlugin(@NotNull XPluginLoader loader) {
        this.loader = loader;
    }

    public void load() {
        pending = Maps.newConcurrentMap();
        handlers = Lists.newArrayList();
        attachments = Maps.newConcurrentMap();
        configurations = Maps.newConcurrentMap();

        for (XHandler handler : handlers) {
            handler.getLogger().info("Enabling handler.");

            handler.onLoad();
        }

        state = 1;

        onLoad();
    }

    public abstract void onLoad();

    public void enable() {
        audienceProvider = BukkitAudiences.create(loader);

        for (XHandler handler : handlers) {
            handler.getLogger().info("Enabling handler.");

            handler.onEnable();
        }

        state = 2;

        onEnable();
    }

    public abstract void onEnable();

    public void disable() {
        onDisable();

        state = 3;

        for (XHandler handler : handlers) {
            handler.getLogger().info("Disabling handler.");

            handler.onDisable();
        }

        attachments.clear();

        audienceProvider.close();
    }

    public abstract void onDisable();

    public void registerHandler(Class<? extends XHandler> handlerClass) {
        try {
            pending.remove(handlerClass);

            Constructor<? extends XHandler> constructor = handlerClass.getConstructor();

            constructor.setAccessible(true);

            String[] dependencies;

            if (handlerClass.isAnnotationPresent(Depend.class))
                dependencies = handlerClass.getAnnotation(Depend.class).dependencies();
            else
                dependencies = new String[]{  };


            Field pluginField = XHandler.class.getDeclaredField("plugin");

            pluginField.setAccessible(true);


            Field dependenciesField = XHandler.class.getDeclaredField("dependencies");

            dependenciesField.setAccessible(true);


            List<String> dependencyList = Lists.newArrayList(dependencies);
            int found = -1;

            for (Plugin plugin : getServer().getPluginManager().getPlugins()) {
                String pluginName = plugin.getName();

                if (!dependencyList.contains(pluginName))
                    continue;

                dependencyList.remove(pluginName);
            }

            for (int i = 0; i < handlers.size(); i++) {
                if (dependencyList.size() == 0)
                    break;

                XHandler registeredHandler = handlers.get(i);
                String registeredHandlerName = registeredHandler.getClass().getName();

                if (!dependencyList.contains(registeredHandlerName))
                    continue;

                dependencyList.remove(registeredHandlerName);

                if (dependencyList.size() == 0)
                    found = i;
            }

            if (dependencyList.size() != 0) {
                getLogger().info(String.format("Handler %s was marked as pending.", handlerClass.getSimpleName()));

                pending.put(handlerClass, dependencyList);

                return;
            }

            XHandler handler = constructor.newInstance();

            pluginField.set(handler, this);

            dependenciesField.set(handler, dependencies);

            if (found == -1)
                handlers.add(handler);
            else
                handlers.add(found + 1, handler);

            handler.getLogger().info("Loading handler.");

            if (state >= 1)
                handler.onLoad();

            if (state >= 2)
                handler.onEnable();

            if (state >= 3)
                handler.onDisable();

            Map<Class<? extends XHandler>, List<String>> pendingUpdate = Maps.newConcurrentMap();

            for (Class<? extends XHandler> pendingHandlerClass : pending.keySet()) {
                List<String> pendingDependencies = pending.get(pendingHandlerClass);

                if (!pendingDependencies.contains(handlerClass.getName()))
                    continue;

                pendingDependencies.remove(handlerClass.getName());

                if (pendingDependencies.size() == 0)
                    registerHandler(pendingHandlerClass);
                else
                    pendingUpdate.put(pendingHandlerClass, pendingDependencies);
            }

            for (Class<? extends XHandler> pendingHandlerClass : pendingUpdate.keySet()) {
                List<String> pendingDependencies = pendingUpdate.get(pendingHandlerClass);

                pending.put(pendingHandlerClass, pendingDependencies);
            }
        } catch (NoSuchMethodException | InvocationTargetException | InstantiationException |
                 IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            getLogger().warning(String.format("Handler class %s could not be registered.", handlerClass.getName()));
        }
    }

    public<T extends XHandler> T getHandler(Class<T> clazz) {
        return clazz.cast(handlers.stream()
                .filter((handler) -> handler.getClass().equals(clazz))
                .findFirst()
                .orElse(null));
    }

    public void putAttachment(String name, Object object) {
        attachments.put(name, object);
    }

    public<T> T getAttachment(String name, Class<T> clazz) {
        return clazz.cast(attachments.get(name));
    }

    public void removeAttachment(String name) {
        attachments.remove(name);
    }

    public InputStream getResource(String fileName) {
        return loader.getResource(fileName);
    }

    public Server getServer() {
        return loader.getServer();
    }

    public String getName() {
        return loader.getName();
    }

    public Logger getLogger() {
        return loader.getLogger();
    }

    public File getFolder() {
        return loader.getDataFolder();
    }
}
