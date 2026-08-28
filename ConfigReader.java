package Utils;



import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public static void loadConfig() {

        properties = new Properties();

        try {

            FileInputStream file =
                    new FileInputStream(
                            "src/test/resources/configuration/Configuration.Properties");

            properties.load(file);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {

        return properties.getProperty(key);
    }
}