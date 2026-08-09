package com.api.util;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigUtil {

    private static Properties prop = new Properties();

    static {
        // ClassLoader automatically finds config.properties inside src/main/resources or src/test/resources
        try (InputStream fis = ConfigUtil.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (fis != null) {
                prop.load(fis);
            } else {
                throw new RuntimeException("Could not find config.properties file in src/main/resources or src/test/resources.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties file.", e);
        }
    }

    // Custom helper method renamed to 'readConfig' to avoid confusion with System.getProperty
    public static String readConfig(String key) {
        // System.getProperty checks CLI flags (-Dkey=value) first.
        // If no CLI flag is passed, it falls back to prop.getProperty(key) from config.properties.
        return System.getProperty(key, prop.getProperty(key));
    }

    // Dynamic Base URL getter based on the active environment
    public static String getBaseUrl() {
        String env = readConfig("env"); // Reads "env" (e.g., "qa", "stage")
        if (env != null && !env.isEmpty()) {
            return readConfig(env.toLowerCase() + ".baseUrl"); // Fetches "qa.baseUrl" or "stage.baseUrl"
        }
        return readConfig("baseUrl"); // Fallback to default "baseUrl"
    }
    
    public static String getDefaultUsername() {
        return readConfig("defaultUsername"); // Matches key in config.properties or -DdefaultUsername flag
    }

    public static String getDefaultPassword() {
        return readConfig("defaultPassword"); // Matches key in config.properties or -DdefaultPassword flag
    }
}