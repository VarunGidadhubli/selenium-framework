package com.automation.context;

public record ExecutionMetadata(
		String executionId,
		String testId,
		String workerId,
		String browser,
		String environment
		) {
}