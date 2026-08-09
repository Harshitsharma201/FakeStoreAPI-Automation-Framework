package com.api.util;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigUtil {

    private static Properties prop = new Properties();

    static {
        try (InputStream fis = ConfigUtil.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (fis != null) {
                prop.load(fis);
            } else {
                System.err.println("WARNING: config.properties file not found on classpath!");
            }
        } catch (IOException e) {
            System.err.println("WARNING: Failed to load config.properties");
        }
    }

    public static String readConfig(String key) {
        return System.getProperty(key, prop.getProperty(key));
    }

    public static String getBaseUrl() {
        String baseUrl = null;
        String env = readConfig("env");

        if (env != null && !env.trim().isEmpty()) {
            baseUrl = readConfig(env.toLowerCase().trim() + ".baseUrl");
        }

        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            baseUrl = readConfig("baseUrl");
        }

        // ABSOLUTE SAFETY NET: Never return null to RestAssured
        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            baseUrl = "https://fakestoreapi.com";
        }

        return baseUrl;
    }

    public static String getDefaultUsername() {
        String username = readConfig("defaultUsername");
        return (username != null && !username.trim().isEmpty()) ? username : "mor_2314";
    }

    public static String getDefaultPassword() {
        String password = readConfig("defaultPassword");
        return (password != null && !password.trim().isEmpty()) ? password : "83r5^_";
    }
}