package com.automation.config;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FrameworkConfig {

	private static final Logger LOGGER = LoggerFactory.getLogger(FrameworkConfig.class);

	private static final Properties properties = new Properties();

	public static Properties loadProperties() {

		final String fileName = "framework.properties";

		try (FileInputStream fileInputStream = new FileInputStream(new File(fileName))) {

			properties.clear();
			properties.load(fileInputStream);

			for (String key : properties.stringPropertyNames()) {

				String value = properties.getProperty(key);

				// Resolve only placeholder values
				if (value.startsWith("${") && value.endsWith("}")) {

					String placeholder = value.substring(2, value.length() - 1);

					String[] parts = placeholder.split(":", 2);

					String propertyName = parts[0];
					String defaultValue = parts[1];

					// 1. Check command-line argument
					String resolvedValue = System.getProperty(propertyName);

					// 2. Check environment variable
					if (resolvedValue == null) {
						resolvedValue = System.getenv(propertyName.toUpperCase().replace(".", "_"));
					}

					// 3. Use default value
					if (resolvedValue == null) {
						resolvedValue = defaultValue;
					}

					properties.setProperty(key, resolvedValue);
				}
			}

		} catch (Exception e) {

			LOGGER.error("Failed to load configuration: {}", fileName, e);

			throw new RuntimeException("Failed to load configuration: " + fileName, e);
		}

		return properties;
	}
}