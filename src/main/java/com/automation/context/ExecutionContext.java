package com.automation.context;

public class ExecutionContext {

	private final ExecutionMetadata executionMetadata;

	public ExecutionContext(ExecutionMetadata executionMetadata) {
		this.executionMetadata = executionMetadata;
	}

	public ExecutionMetadata getExecutionMetadata() {
		return executionMetadata;
	}

}