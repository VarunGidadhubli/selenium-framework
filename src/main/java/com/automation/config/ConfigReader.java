package com.automation.config;

import java.util.Properties;

public class ConfigReader {

	private static final Properties properties = FrameworkConfig.loadProperties();

	public static String get(String key) {

		String value = properties.getProperty(key);

		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException("Missing required configuration: " + key);
		}

		return value.trim();
	}

	public static boolean getBoolean(String key) {
		String value = properties.getProperty(key);

		if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
			throw new IllegalArgumentException("Invalid boolean configuration: " + key);
		}

		return Boolean.parseBoolean(value);
	}
}