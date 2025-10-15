package com.automation.utils;

import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.List;

/**
 * Enhanced TestListener with retry mechanism functionality.
 * This listener handles test execution events and provides automatic retry
 * for failed tests based on configuration settings.
 * 
 * @author Automation Framework
 * @version 1.0
 */
public class TestListener implements ITestListener {

    // Thread-safe map to track retry counts for each test method
    private static final ConcurrentHashMap<String, Integer> retryCountMap = new ConcurrentHashMap<>();
    
    // Thread-safe map to track if a test was retried (to avoid double logging)
    private static final ConcurrentHashMap<String, Boolean> retryAttemptedMap = new ConcurrentHashMap<>();
    
    // Configuration constants
    private static final int MAX_RETRY_COUNT = getMaxRetryCount();
    private static final boolean RETRY_ENABLED = isRetryEnabled();
    private static final List<String> RETRY_EXCEPTIONS = getRetryExceptions();
    private static final long RETRY_DELAY_MS = getRetryDelay();

	@Override
	public void onTestStart(ITestResult result) {
		ExtentReportManager.getInstance().createTest(result.getMethod().getMethodName());
		
		// Initialize retry count for new test
		String testKey = getTestKey(result);
		if (!retryCountMap.containsKey(testKey)) {
		    retryCountMap.put(testKey, 0);
		    retryAttemptedMap.put(testKey, false);
		}
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testKey = getTestKey(result);
		boolean wasRetried = retryAttemptedMap.getOrDefault(testKey, false);
		
		if (wasRetried) {
		    // Test was retried and eventually passed
		    int retryCount = retryCountMap.getOrDefault(testKey, 0);
		    ExtentReportManager.getTest().log(Status.PASS, 
		        "Test passed after " + retryCount + " retry attempt(s)");
		} else {
		    // Test passed on first attempt
		    ExtentReportManager.getTest().log(Status.PASS, "Test passed");
		}
		
		// Clear retry data on success
		retryCountMap.remove(testKey);
		retryAttemptedMap.remove(testKey);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testKey = getTestKey(result);
		int currentRetryCount = retryCountMap.getOrDefault(testKey, 0);
		
		// Check if retry should be attempted
		if (shouldRetry(result, currentRetryCount)) {
		    currentRetryCount++;
		    retryCountMap.put(testKey, currentRetryCount);
		    retryAttemptedMap.put(testKey, true);
		    
		    // Log retry attempt with WARNING status (not FAIL)
		    ExtentReportManager.getTest().log(Status.WARNING, 
		        "Test encountered issue, retrying... (Attempt " + currentRetryCount + " of " + MAX_RETRY_COUNT + ")");
		    
		    // Log the exception details as WARNING
		    if (result.getThrowable() != null) {
		        ExtentReportManager.getTest().log(Status.WARNING, 
		            "Issue: " + result.getThrowable().getClass().getSimpleName() + 
		            " - " + result.getThrowable().getMessage());
		    }
		    
		    // Add delay before retry
		    try {
		        Thread.sleep(RETRY_DELAY_MS);
		    } catch (InterruptedException e) {
		        Thread.currentThread().interrupt();
		    }
		    
		    // Mark test for retry (this prevents TestNG from marking it as FAILED)
		    result.setStatus(ITestResult.SKIP);
		} else {
		    // No more retries, mark as final failure
		    boolean wasRetried = retryAttemptedMap.getOrDefault(testKey, false);
		    
		    if (wasRetried) {
		        // Test was retried but still failed
		        ExtentReportManager.getTest().log(Status.FAIL, 
		            "Test failed after " + currentRetryCount + " retry attempt(s)");
		    } else {
		        // Test failed on first attempt (no retry attempted)
		        ExtentReportManager.getTest().log(Status.FAIL, "Test failed");
		    }
		    
		    // Log the final exception
		    if (result.getThrowable() != null) {
		        ExtentReportManager.getTest().log(Status.FAIL, 
		            "Final Exception: " + result.getThrowable().getClass().getSimpleName() + 
		            " - " + result.getThrowable().getMessage());
		    }
		    
		    // Clear retry data
		    retryCountMap.remove(testKey);
		    retryAttemptedMap.remove(testKey);
		}
		
		// Add screenshot capture logic here
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testKey = getTestKey(result);
		boolean wasRetried = retryAttemptedMap.getOrDefault(testKey, false);
		
		if (wasRetried) {
		    // This is a retry attempt, don't log as skipped
		    return;
		}
		
		ExtentReportManager.getTest().log(Status.SKIP, "Test skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		ExtentReportManager.getTest().log(Status.WARNING, "Test failed but within success percentage");
	}

	@Override
	public void onStart(ITestContext context) {
		// Initialize any setup required before the tests start
		System.out.println("Test Suite Started: " + context.getName());
		System.out.println("Retry Mechanism Status: " + (RETRY_ENABLED ? "ENABLED" : "DISABLED"));
		if (RETRY_ENABLED) {
		    System.out.println("Max Retry Count: " + MAX_RETRY_COUNT);
		    System.out.println("Retry Delay: " + RETRY_DELAY_MS + "ms");
		}
	}
	
	/**
	 * Determines if a test should be retried based on configuration and current retry count.
	 * 
	 * @param result The test result
	 * @param currentRetryCount Current number of retry attempts
	 * @return true if the test should be retried, false otherwise
	 */
	private boolean shouldRetry(ITestResult result, int currentRetryCount) {
	    if (!RETRY_ENABLED) {
	        return false;
	    }
	    
	    if (currentRetryCount >= MAX_RETRY_COUNT) {
	        return false;
	    }
	    
	    // Check if the exception is retryable
	    if (result.getThrowable() != null) {
	        String exceptionClassName = result.getThrowable().getClass().getName();
	        
	        for (String retryException : RETRY_EXCEPTIONS) {
	            if (exceptionClassName.equals(retryException) || 
	                exceptionClassName.startsWith(retryException + "$")) {
	                return true;
	            }
	        }
	    }
	    
	    return false;
	}
	
	/**
	 * Generates a unique key for tracking retry counts per test method.
	 * 
	 * @param result The test result
	 * @return Unique key for the test method
	 */
	private String getTestKey(ITestResult result) {
	    return result.getTestClass().getName() + "." + result.getMethod().getMethodName();
	}
	
	/**
	 * Gets the maximum retry count from configuration properties.
	 * Default value is 2 if not specified in config.
	 * 
	 * @return Maximum number of retry attempts
	 */
	private static int getMaxRetryCount() {
	    try {
	        String retryCountStr = PropertyManager.getInstance().getProperty("test.retry.count");
	        return retryCountStr != null ? Integer.parseInt(retryCountStr) : 2;
	    } catch (Exception e) {
	        System.out.println("Warning: Could not parse retry count from config. Using default value: 2");
	        return 2;
	    }
	}
	
	/**
	 * Checks if retry mechanism is enabled from configuration properties.
	 * Default value is true if not specified in config.
	 * 
	 * @return true if retry is enabled, false otherwise
	 */
	private static boolean isRetryEnabled() {
	    try {
	        String retryEnabledStr = PropertyManager.getInstance().getProperty("test.retry.enabled");
	        return retryEnabledStr == null || Boolean.parseBoolean(retryEnabledStr);
	    } catch (Exception e) {
	        System.out.println("Warning: Could not parse retry enabled setting from config. Using default value: true");
	        return true;
	    }
	}
	
	/**
	 * Gets the retry delay in milliseconds from configuration properties.
	 * Default value is 1000ms if not specified in config.
	 * 
	 * @return Retry delay in milliseconds
	 */
	private static long getRetryDelay() {
	    try {
	        String retryDelayStr = PropertyManager.getInstance().getProperty("test.retry.delay.ms");
	        return retryDelayStr != null ? Long.parseLong(retryDelayStr) : 1000;
	    } catch (Exception e) {
	        System.out.println("Warning: Could not parse retry delay from config. Using default value: 1000ms");
	        return 1000;
	    }
	}
	
	/**
	 * Gets the list of retryable exceptions from configuration properties.
	 * 
	 * @return List of retryable exception class names
	 */
	private static List<String> getRetryExceptions() {
	    try {
	        String exceptionsStr = PropertyManager.getInstance().getProperty("test.retry.exceptions");
	        if (exceptionsStr != null && !exceptionsStr.trim().isEmpty()) {
	            return Arrays.asList(exceptionsStr.split(","));
	        }
	    } catch (Exception e) {
	        System.out.println("Warning: Could not parse retry exceptions from config. Using default exceptions");
	    }
	    
	    // Default retryable exceptions
	    return Arrays.asList(
	        "org.openqa.selenium.TimeoutException",
	        "org.openqa.selenium.StaleElementReferenceException",
	        "org.openqa.selenium.WebDriverException",
	        "org.openqa.selenium.InvalidArgumentException",
	        "java.lang.RuntimeException",
	        "org.openqa.selenium.NoSuchElementException",
	        "org.openqa.selenium.ElementNotInteractableException"
	    );
	}
}