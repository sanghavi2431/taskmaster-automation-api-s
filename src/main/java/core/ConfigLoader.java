package core;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigLoader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();
            prop.load(new FileInputStream("config/config-qa.properties"));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}