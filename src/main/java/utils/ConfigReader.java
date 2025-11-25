package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	private static Properties prop;

	public static void loadConfig() {

		// Load config.properties file when this class runs
		
		try {
			FileInputStream file = new FileInputStream(
					"C:\\\\Users\\\\Dell\\\\eclipse-workspace\\\\OwnProject\\\\src\\\\test\\\\java\\\\resources\\\\config.properties");
			prop=new Properties();
			prop.load(file);
		} catch (Exception e) {

			System.out.println("Failed to load config file: " + e.getMessage());
		}
	}
	
	// Get any value from config.properties file
	
	public static String getProperty(String key) {
		
		if(prop==null) {
			loadConfig();
		}
		
		return prop.getProperty(key);
	}
	
}
