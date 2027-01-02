package com.automation.listener;

import java.util.UUID;

import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

import com.automation.config.ConfigReader;
import com.automation.context.ExecutionContext;
import com.automation.context.ExecutionContextManager;
import com.automation.context.ExecutionMetadata;
import com.automation.driver.DriverFactory;

public class DriverLifecycleListener implements IInvokedMethodListener {

	@Override
	public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {

		// Only initialize browser for actual test methods
		if (!method.isTestMethod()) {
			return;
		}

		String executionId = UUID.randomUUID().toString();
		String testId = testResult.getMethod().getMethodName();
		String workerId = Thread.currentThread().getName();
		String browser = ConfigReader.get("browser");
		String environment = ConfigReader.get("environment");

		ExecutionMetadata metadata = new ExecutionMetadata(executionId, testId, workerId, browser, environment);
		ExecutionContext context = new ExecutionContext(metadata);
		ExecutionContextManager.setContext(context);

		try {
			DriverFactory.createDriver();
		} catch (Exception e) {
			ExecutionContextManager.clearContext();
			e.printStackTrace();
		}
	}

	@Override
	public void afterInvocation(IInvokedMethod method, ITestResult testResult) {

		if (!method.isTestMethod()) {
			return;
		}

		try {
			DriverFactory.quitDriver();
		} finally {
			ExecutionContextManager.clearContext();
		}
	}
}