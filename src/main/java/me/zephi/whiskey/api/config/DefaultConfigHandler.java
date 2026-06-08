package me.zephi.whiskey.api.config;

import com.google.common.collect.Maps;
import me.zephi.whiskey.api.plugin.XHandler;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Map;

public class DefaultConfigHandler extends XHandler {
    private static Yaml yaml = null;

    private final Map<String, XConfig> configurations = Maps.newConcurrentMap();

    public XConfig getCacheConfig(String fileName) {
        if (configurations.containsKey(fileName))
            return configurations.get(fileName);

        XConfig config = getConfig(fileName + ".yml");
        configurations.put(fileName, config);

        return config;
    }

    @Override
    public void onLoad() {
        if (yaml == null) {
            DumperOptions options = new DumperOptions();
            options.setIndent(2);
            options.setPrettyFlow(true);
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);

            yaml = new Yaml(options);
        }
    }

    @Override
    public void onEnable() {}

    @Override
    public void onDisable() {
        for (String fileName : configurations.keySet()) {
            XConfig config = configurations.remove(fileName);

            saveConfig(fileName + ".yml", config);
        }
    }

    public XConfig getConfig(String fileName) {
        return getConfig(new File(plugin.getFolder(), fileName));
    }

    public XConfig getConfig(File file) {
        if (!file.exists()) {
            InputStream inputStream = plugin.getResource(file.getName());

            if (inputStream == null)
                return createConfig();

            try {
                Path path = file.toPath();

                if (!file.getParentFile().mkdirs() && !file.createNewFile())
                    throw new NoSuchFileException("Could not create file");

                byte[] bytes = new byte[inputStream.available()];
                int read;
                int index = 0;

                while ((read = inputStream.read()) != -1)
                    bytes[index++] = (byte) read;

                inputStream.close();

                Files.write(path, bytes);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return loadConfig(file);
    }

    public XConfig createConfig() {
        return new XConfig(Maps.newConcurrentMap());
    }

    public XConfig loadConfig(String fileName) {
        return loadConfig(new File(plugin.getFolder(), fileName));
    }

    public XConfig loadConfig(File file) {
        try {
            Path path = file.toPath();
            InputStream stream = Files.newInputStream(path);

            Map<String, Object> objects = yaml.load(stream);

            stream.close();

            return new XConfig(objects);
        } catch (IOException e) {
            return null;
        }
    }

    public void saveConfig(String fileName, XConfig config) {
        saveConfig(new File(plugin.getFolder(), fileName), config);
    }

    public void saveConfig(File file, XConfig config) {
        try {
            Path path = file.toPath();

            if (!file.exists() && !file.getParentFile().mkdirs() && !file.createNewFile())
                throw new NoSuchFileException("Could not create file");

            Writer writer = Files.newBufferedWriter(path);

            yaml.dump(config.data(), writer);

            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
