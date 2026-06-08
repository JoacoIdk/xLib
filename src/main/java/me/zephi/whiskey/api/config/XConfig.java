package me.zephi.whiskey.api.config;

import com.google.common.collect.Maps;

import java.util.Collection;
import java.util.Map;

public class XConfig {
    private Map<String, Object> data;

    public XConfig(Map<String, Object> data) {
        this.data = data;
    }

    public void unset(String path) {
        if (data == null)
            data = Maps.newConcurrentMap();

        data.remove(path);
    }

    public void set(String path, Object value) {
        if (data == null)
            data = Maps.newConcurrentMap();

        data.put(path, value);
    }

    public Object get(String path, Object value) {
        if (data == null)
            data = Maps.newConcurrentMap();

        if (data.containsKey(path))
            return get(path);

        set(path, value);

        return value;
    }

    public Object get(String path) {
        if (data == null)
            data = Maps.newConcurrentMap();

        return data.get(path);
    }

    public <T> T get(String path, T value, Class<T> clazz) {
        return clazz.cast(get(path, value));
    }

    public <T> T get(String path, Class<T> clazz) {
        return clazz.cast(get(path));
    }

    public void setString(String path, String value) {
        set(path, value);
    }

    public String getString(String path, String value) {
        return get(path, value, String.class);
    }

    public String getString(String path) {
        return get(path, String.class);
    }

    public void setInteger(String path, Integer value) {
        set(path, value);
    }

    public Integer getInteger(String path, Integer value) {
        return get(path, value, Integer.class);
    }

    public Integer getInteger(String path) {
        return get(path, Integer.class);
    }

    public void setLong(String path, Long value) {
        set(path, value);
    }

    public Long getLong(String path, Long value) {
        return get(path, value, Long.class);
    }

    public Long getLong(String path) {
        return get(path, Long.class);
    }

    public void setFloat(String path, Float value) {
        set(path, value);
    }

    public Float getFloat(String path, Float value) {
        return get(path, value, Float.class);
    }

    public Float getFloat(String path) {
        return get(path, Float.class);
    }

    public void setDouble(String path, Double value) {
        set(path, value);
    }

    public Double getDouble(String path, Double value) {
        return get(path, value, Double.class);
    }

    public Double getDouble(String path) {
        return get(path, Double.class);
    }

    public void setByte(String path, Byte value) {
        set(path, value);
    }

    public Byte getByte(String path, Byte value) {
        return get(path, value, Byte.class);
    }

    public Byte getByte(String path) {
        return get(path, Byte.class);
    }

    public void setCharacter(String path, Character value) {
        set(path, value);
    }

    public Character getCharacter(String path, Character value) {
        return get(path, value, Character.class);
    }

    public Character getCharacter(String path) {
        return get(path, Character.class);
    }

    public void setBoolean(String path, Boolean value) {
        set(path, value);
    }

    public Boolean getBoolean(String path, Boolean value) {
        return get(path, value, Boolean.class);
    }

    public Boolean getBoolean(String path) {
        return get(path, Boolean.class);
    }

    public void setShort(String path, Short value) {
        set(path, value);
    }

    public Short getShort(String path, Short value) {
        return get(path, value, Short.class);
    }

    public Short getShort(String path) {
        return get(path, Short.class);
    }

    public XConfig getSection(String path) {
        @SuppressWarnings("unchecked")
        Map<String, Object> values = (Map<String, Object>) get(path, Maps.newConcurrentMap(), Map.class);

        return new XConfig(values);
    }

    public void clear() {
        data.clear();
    }

    public Map<String, Object> data() {
        return data;
    }

    public Collection<String> keys() {
        return data.keySet();
    }

    public Collection<Object> values() {
        return data.values();
    }
}
