package com.automation.listener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {

	private static ExtentReports extentReports;

	private ReportManager() {
	}

	public static void initReports() {

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/AutomationReport.html");

		extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReporter);
	}

	public static ExtentReports getExtentReports() {

		if (extentReports == null) {
			throw new IllegalStateException("ExtentReports has not been initialized");
		}
		return extentReports;
	}

	public static void flushReports() {
		if (extentReports != null) {
			extentReports.flush();
		}
	}
}