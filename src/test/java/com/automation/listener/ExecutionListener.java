package com.automation.listener;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.automation.driver.DriverFactory;
import com.aventstack.extentreports.ExtentTest;

public class ExecutionListener implements ITestListener {

	private static final Logger logger = LoggerFactory.getLogger(ExecutionListener.class);
	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
	private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {

		logger.info("Test started: {}", result.getName());

		ExtentTest test = ReportManager.getExtentReports().createTest(result.getName());

		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		logger.info("Test passed: {}", result.getName());

		extentTest.get().pass("Test passed successfully");
		extentTest.remove();
	}

	@Override
	public void onTestFailure(ITestResult result) {

		logger.error("Test failed: {}", result.getName());

		extentTest.get().fail(result.getThrowable());

		if (DriverFactory.getDriver() != null) {

			takeScreenshot(result);
		}
		extentTest.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		logger.warn("Test skipped: {}", result.getName());

		extentTest.get().skip("Test skipped");
		extentTest.remove();
	}

	private void takeScreenshot(ITestResult result) {

		WebDriver driver = DriverFactory.getDriver();
		
		try {

			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			Path screenshotDirectory = Paths.get("screenshots");

			Files.createDirectories(screenshotDirectory);

			String testName = result.getName();

			String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");

			String timestamp = LocalDateTime.now().format(DATE_FORMAT);

			String fileName = testName + "_" + browser + "_" + timestamp + "_" + UUID.randomUUID() + ".png";

			Path destination = screenshotDirectory.resolve(fileName);

			Files.copy(screenshot.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);

			logger.info("Screenshot saved: {}", destination.toAbsolutePath());

			extentTest.get().addScreenCaptureFromPath(destination.toString());

		} catch (Exception e) {

			logger.error("Failed to capture screenshot for test: {}", result.getName(), e);
		}
	}
}