package com.automation.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.automation.config.ConfigReader;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static final Logger logger = LoggerFactory.getLogger(DriverFactory.class);

	private static final String browser = ConfigReader.get("browser");
	private static final boolean headless = ConfigReader.getBoolean("headless");

	public static void createDriver() {

		switch (browser.toLowerCase()) {

		case "chrome":
			ChromeOptions chromeOptions = new ChromeOptions();

			if (headless) {
				chromeOptions.addArguments("--headless=new");
			}

			driver.set(new ChromeDriver(chromeOptions));
			logger.info("Chrome browser started");
			break;

		case "firefox":
			FirefoxOptions firefoxOptions = new FirefoxOptions();

			if (headless) {
				firefoxOptions.addArguments("-headless");
			}

			driver.set(new FirefoxDriver(firefoxOptions));
			logger.info("Firefox browser started");
			break;

		case "edge":
			EdgeOptions edgeOptions = new EdgeOptions();

			if (headless) {
				edgeOptions.addArguments("--headless=new");
			}

			driver.set(new EdgeDriver(edgeOptions));
			logger.info("Edge browser started");
			break;

		default:

			logger.error("Unsupported browser configured: {}", browser);
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}
		driver.get().manage().window().maximize();
		driver.get().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {
		if (driver.get() != null) {
			try {
				logger.info("Quitting browser");
				driver.get().quit();
			} finally {
				driver.remove();
			}
		}
	}
}
