package me.zephi.whiskey.api.plugin;

import lombok.Getter;
import lombok.NonNull;
import org.bukkit.Server;

import java.io.File;
import java.util.logging.Logger;

// The Handler system was rushed, but it makes the whole code look cleaner so fuck it.
public abstract class XHandler {
    @NonNull
    protected final XPlugin plugin;
    private Logger logger;

    @Getter
    private String[] dependencies;

    public XHandler() {
        this.plugin = null;
    }

    @NonNull
    public XPlugin getPlugin() {
        return plugin;
    }

    public abstract void onLoad();
    public abstract void onEnable();
    public abstract void onDisable();

    public void putAttachment(String name, Object object) {
        plugin.putAttachment(name, object);
    }

    public<T> T getAttachment(String name, Class<T> clazz) {
        return plugin.getAttachment(name, clazz);
    }

    public void removeAttachment(String name) {
        plugin.removeAttachment(name);
    }

    public Server getServer() {
        return plugin.getServer();
    }

    public String getPluginName() {
        return plugin.getName();
    }

    public Logger getLogger() {
        if (logger == null)
            logger = new XHandlerLogger(this);

        return logger;
    }

    public File getPluginFolder() {
        return plugin.getFolder();
    }
}
