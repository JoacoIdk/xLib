package me.zephi.whiskey.api.plugin;

import com.sun.istack.internal.NotNull;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

//  Class from Bukkit
public class XHandlerLogger extends Logger {
    private String handlerName;

    /**
     * Creates a new XHandlerLogger that extracts the name from a handler.
     *
     * @param context A reference to the handler
     */
    public XHandlerLogger(@NotNull XHandler context) {
        super(context.getPluginName(), null);

        handlerName = "[" + context.getPluginName() + "] [" + context.getClass().getSimpleName() + "] ";
        setParent(context.getPlugin().getLogger());
        setLevel(Level.ALL);
    }

    @Override
    public void log(@NotNull LogRecord logRecord) {
        logRecord.setMessage(handlerName + logRecord.getMessage());
        super.log(logRecord);
    }
}
