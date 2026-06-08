package me.zephi.whiskey.api.util;

public class StringUtil {
    public static String doubleToString(double d) {
        if(d == (long) d)
            return String.format("%d", (long) d);

        return String.format("%s", d);
    }

    public static String capitalize(String s) {
        if (s.length() < 1)
            return "";

        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    public static String prettyJoin(String delimiter, String finalDelimiter, String... strings) {
        int length = strings.length;
        String string = "";

        for (int i = 0; i < length; i++) {
            String usedDelimiter = i + 1 == length ? finalDelimiter : delimiter;

            if (string.isEmpty())
                string = strings[i];
            else
                string = String.join(usedDelimiter, string, strings[i]);
        }

        return string;
    }
}
