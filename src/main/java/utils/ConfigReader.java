package utils;

import java.util.Properties;
import java.io.FileInputStream;

public class ConfigReader {

    private static Properties properties;

    private ConfigReader() {
        // Prevent object creation
    }

    private static void loadProperties() {

        try {
            if (properties == null) {
                properties = new Properties();

                
                FileInputStream fis = new FileInputStream(
                        "src/test/resources/config.properties");
                properties.load(fis);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(String key) {
    
        loadProperties();
        return properties.getProperty(key);
    }
    public static boolean getBooleanProperty(String key) {

            return Boolean.parseBoolean(
            getProperty(key));
    }

    public static int getIntProperty(String key) {

            return Integer.parseInt(
            getProperty(key));
    }
}