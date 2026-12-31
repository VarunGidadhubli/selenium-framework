package com.automation.context;

public class ExecutionContextManager {

	private static final ThreadLocal<ExecutionContext> EXECUTION_CONTEXT = new ThreadLocal<>();

	private ExecutionContextManager() {
		// Prevent object creation
	}

	public static void setContext(ExecutionContext context) {
		EXECUTION_CONTEXT.set(context);
	}

	public static ExecutionContext getContext() {
		return EXECUTION_CONTEXT.get();
	}

	public static void clearContext() {
		EXECUTION_CONTEXT.remove();
	}
}