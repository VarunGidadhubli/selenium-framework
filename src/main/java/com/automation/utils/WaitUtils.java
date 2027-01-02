package com.automation.utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.constants.FrameworkConstants;
import com.automation.driver.DriverFactory;

public class WaitUtils {

	private WaitUtils() {
	}

	public static WebElement waitForVisibility(By locator) {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement waitForClickability(By locator) {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public static WebElement waitForPresence(By locator) {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public static boolean waitForInvisibility(By locator) {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public static boolean waitForUrlContains(String url) {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.urlContains(url));
	}

	public static boolean waitForUrlChange(String currentUrl) {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.not(ExpectedConditions.urlToBe(currentUrl)));
	}

	public static Alert waitForAlert() {

		return new WebDriverWait(DriverFactory.getDriver(), FrameworkConstants.TIMEOUT)
				.until(ExpectedConditions.alertIsPresent());
	}

}