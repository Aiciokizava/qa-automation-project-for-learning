package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) {
                PROPERTIES.load(is);
            }
        } catch (IOException e) {
            throw new RuntimeException("Не удалось загрузить config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.trim().isEmpty() && !systemValue.trim().startsWith("${")) {
            return systemValue.trim();
        }
        return PROPERTIES.getProperty(key, "").trim();
    }

    public static int getInt(String key, int defaultValue) {
        String val = get(key);
        if (val.isEmpty()) {
            return defaultValue;
        }
        return Integer.parseInt(val);
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String val = get(key);
        if (val.isEmpty()) {
            return defaultValue;
        }
        return Boolean.parseBoolean(val);
    }
}