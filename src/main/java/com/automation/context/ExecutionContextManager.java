package com.automation.context;

public class ExecutionContextManager {

	private static final ThreadLocal<ExecutionContext> EXECUTION_CONTEXT = new ThreadLocal<>();

	private ExecutionContextManager() {
	}

	public static void setContext(ExecutionContext context) {

		if (context == null) {
			throw new IllegalArgumentException("ExecutionContext cannot be null");
		}
		EXECUTION_CONTEXT.set(context);
	}

	public static ExecutionContext getContext() {
		return EXECUTION_CONTEXT.get();
	}

	public static void clearContext() {
		EXECUTION_CONTEXT.remove();
	}
}