
package com.automation.context;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ExecutionContextManagerTest {

	@Test
	public void shouldMaintainSeparateContextsForThreads() {

		// Main thread stores its context
		ExecutionMetadata metadataA = new ExecutionMetadata("EXEC-101", "TEST-A", "WORKER-1", "CHROME", "QA");

		ExecutionContextManager.setContext(new ExecutionContext(metadataA));

		// Verify main thread's context
		Assert.assertEquals(ExecutionContextManager.getContext().getExecutionMetadata().testId(), "TEST-A");

		// Create another thread
		Thread thread = new Thread(() -> {

			ExecutionMetadata metadataB = new ExecutionMetadata("EXEC-102", "TEST-B", "WORKER-1", "FIREFOX", "QA");

			ExecutionContextManager.setContext(new ExecutionContext(metadataB));

			Assert.assertEquals(ExecutionContextManager.getContext().getExecutionMetadata().testId(), "TEST-B");

			ExecutionContextManager.clearContext();
		});

		thread.start();

		try {
			thread.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new RuntimeException(e);
		}

		// Main thread should still have its original context
		Assert.assertEquals(ExecutionContextManager.getContext().getExecutionMetadata().testId(), "TEST-A");

		ExecutionContextManager.clearContext();
	}
}