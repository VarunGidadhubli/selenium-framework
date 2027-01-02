package com.automation.utils;

import org.openqa.selenium.By;

public class ElementUtils {

	private ElementUtils() {
	}

	public static void click(By locator) {
		WaitUtils.waitForClickability(locator).click();
	}

	public static void sendKeys(By locator, String value) {
		WaitUtils.waitForVisibility(locator).sendKeys(value);
	}

	public static void clear(By locator) {
		WaitUtils.waitForVisibility(locator).clear();
	}

	public static String getText(By locator) {
		return WaitUtils.waitForVisibility(locator).getText();
	}

	public static String getAttribute(By locator, String attribute) {
		return WaitUtils.waitForVisibility(locator).getAttribute(attribute);
	}

	public static boolean isDisplayed(By locator) {
		return WaitUtils.waitForVisibility(locator).isDisplayed();
	}

	public static boolean isEnabled(By locator) {
		return WaitUtils.waitForVisibility(locator).isEnabled();
	}

	public static boolean isSelected(By locator) {
		return WaitUtils.waitForVisibility(locator).isSelected();
	}

	public static void submit(By locator) {
		WaitUtils.waitForVisibility(locator).submit();
	}

	public static void selectByVisibleText(By locator, String text) {
		new org.openqa.selenium.support.ui.Select(WaitUtils.waitForVisibility(locator)).selectByVisibleText(text);
	}

	public static void selectByValue(By locator, String value) {
		new org.openqa.selenium.support.ui.Select(WaitUtils.waitForVisibility(locator)).selectByValue(value);
	}
}