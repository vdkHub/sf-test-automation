package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    public static Properties properties;
    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/global.properties");
            //or with the absolute path, it can be written as follows:
            //FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\global.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config file");
        }
    }
    public static String getProperties(String key){
        return properties.getProperty(key);
    }
}
