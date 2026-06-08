package me.zephi.whiskey.api.util;

import com.google.common.collect.Lists;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.md_5.bungee.api.ChatColor;

import java.util.List;

public class ColorUtil {
    private static final MiniMessage mm = MiniMessage.builder().strict(true).build();

    public static List<String> legacyTranslateColorCodes(List<String> input) {
        List<String> output = Lists.newArrayList();

        for (String in : input)
            output.add(legacyTranslateColorCodes(in));

        return output;
    }

    public static String[] legacyTranslateColorCodes(String[] input) {
        String[] output = new String[input.length];

        int i = 0;
        for (String in : input)
            output[i++] = legacyTranslateColorCodes(in);

        return output;
    }

    public static String legacyTranslateColorCodes(String input) {
        return ChatColor.translateAlternateColorCodes('&', input);
    }

    public static Component[] translateColorCodes(String input, Object... format) {
        return translateColorCodes(String.format(input, format));
    }

    public static void sendMessage(Audience audience, Component... components) {
        for (Component component : components)
            audience.sendMessage(component);
    }

    public static void sendMessage(Audience audience, String input) {
        for (Component component : translateColorCodes(input))
            audience.sendMessage(component);
    }

    public static Component[] translateColorCodes(String[] input) {
        Component[] output = new Component[input.length];

        int i = 0;
        for (String in : input) {
            Component component;

            try {
                component = mm.deserialize(in);
            } catch (RuntimeException e) {
                component = Component.text(in);
            }

            //if (i < input.length - 1)
            //    component = component.appendNewline();

            output[i++] = component;
        }

        return output;
    }

    public static Component[] translateColorCodes(String input) {
        return translateColorCodes(input.split("\n"));
    }

    public static String serializeComponent(Component... components) {
        String[] output = new String[components.length];

        int i = 0;
        for(Component component : components)
            output[i++] = mm.serialize(component).replace("<br>", "\n");

        return String.join("\n", output);
    }
}
