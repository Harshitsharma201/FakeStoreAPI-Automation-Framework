package com.api.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigUtil {

    private static Properties prop = new Properties();

    static {
        try {
            // Updated path to point to src/test/resources/config.properties
            String path = System.getProperty("user.dir") + "/src/main/resources/config.properties";
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);
            fis.close();
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties file at the specified path.", e);
        }
    }

    // Generic getter for any key (e.g., ConfigUtil.getProperty("env"))
    public static String getProperty(String key) {
        // Allows passing system properties via CLI (e.g., -Denv=stage) to override properties file
        return System.getProperty(key, prop.getProperty(key));
    }

    // Dynamic Base URL getter based on the active environment
    public static String getBaseUrl() {
        String env = getProperty("env"); // Reads "env" (e.g., "qa", "stage")
        if (env != null) {
            return getProperty(env + ".baseUrl"); // Fetches "qa.baseUrl" or "stage.baseUrl"
        }
        return getProperty("baseUrl"); // Fallback to "baseUrl"
    }
    
 // Inside ConfigUtil.java

    public static String getDefaultUsername() {
        return getProperty("defaultUsername"); // Matches key in config.properties
    }

    public static String getDefaultPassword() {
        return getProperty("defaultPassword"); // Matches key in config.properties
    }
}