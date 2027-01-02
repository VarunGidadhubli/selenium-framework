package com.automation.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ISuite;
import org.testng.ISuiteListener;

public class SuiteListener implements ISuiteListener {

	private static final Logger logger = LoggerFactory.getLogger(SuiteListener.class);

	@Override
	public void onStart(ISuite suite) {
		logger.info("Inside on start suite");
		ReportManager.initReports();
	}

	@Override
	public void onFinish(ISuite suite) {
		logger.info("Inside on finish suite");
		ReportManager.flushReports();
	}
}