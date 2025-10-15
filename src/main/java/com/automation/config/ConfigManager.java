package com.automation.config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {
	private static Properties props = new Properties();
	private static ConfigManager instance;

	private ConfigManager() {
		try {
			FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
			props.load(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static ConfigManager getInstance() {
		if (instance == null) {
			synchronized (ConfigManager.class) {
				if (instance == null) {
					instance = new ConfigManager();
				}
			}
		}
		return instance;
	}

	public String getProperty(String key) {
		return props.getProperty(key);
	}
}