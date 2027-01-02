package com.automation.pages;

import org.openqa.selenium.WebDriver;

import com.automation.driver.DriverFactory;

public class BasePage {

	protected WebDriver driver;

	public BasePage() {
		this.driver = DriverFactory.getDriver();

		if (driver == null) {
			throw new IllegalStateException("WebDriver is not initialized for this execution");
		}
	}

	public void navigateTo(String url) {
		driver.get(url);
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
	
	public void refreshPage() {
	    driver.navigate().refresh();
	}

	public void goBack() {
	    driver.navigate().back();
	}

	public void goForward() {
	    driver.navigate().forward();
	}

	public void maximizeWindow() {
	    driver.manage().window().maximize();
	}
}