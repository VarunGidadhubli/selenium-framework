package com.automation.driver;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.automation.config.ConfigReader;
import com.automation.constants.FrameworkConstants;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static final Logger logger = LoggerFactory.getLogger(DriverFactory.class);

	private static final String executionMode = ConfigReader.get("execution.mode").trim().toLowerCase();
	private static final String gridUrl = ConfigReader.get("grid.url").trim();

	private static final String browser = ConfigReader.get("browser");

	public static void createDriver() throws MalformedURLException {

		if (driver.get() != null) {
			throw new IllegalStateException("WebDriver already initialized for this thread");
		}

		switch (browser.toLowerCase()) {

		case FrameworkConstants.CHROME:
			ChromeOptions chromeOptions = new ChromeOptions();

			if (executionMode.equals(FrameworkConstants.REMOTE)) {
				driver.set(new RemoteWebDriver(URI.create(gridUrl).toURL(), chromeOptions));
			} else {
				driver.set(new ChromeDriver(chromeOptions));
			}
			logger.info("Chrome browser started");
			break;

		case FrameworkConstants.FIREFOX:
			FirefoxOptions firefoxOptions = new FirefoxOptions();

			if (executionMode.equals(FrameworkConstants.REMOTE)) {
				driver.set(new RemoteWebDriver(URI.create(gridUrl).toURL(), firefoxOptions));
			} else {
				driver.set(new FirefoxDriver(firefoxOptions));
			}
			break;

		case FrameworkConstants.EDGE:
			EdgeOptions edgeOptions = new EdgeOptions();

			if (executionMode.equals(FrameworkConstants.REMOTE)) {
				driver.set(new RemoteWebDriver(URI.create(gridUrl).toURL(), edgeOptions));
			} else {
				driver.set(new EdgeDriver(edgeOptions));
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
