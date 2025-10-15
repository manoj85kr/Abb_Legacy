# Retry Mechanism in TestListener

## Overview

The retry mechanism has been implemented directly in the existing `TestListener` class. This approach provides automatic retry functionality for failed tests without requiring any changes to existing test methods.

## How It Works

### 1. **Automatic Retry**
- When a test fails, the `TestListener` automatically checks if it should be retried
- No need to add `@Test(retryAnalyzer = ...)` annotations to test methods
- Works with all existing tests in the framework

### 2. **Configuration-Based**
- Retry behavior is controlled through `config.properties`
- Easy to enable/disable without code changes
- Configurable retry count, delay, and exception types

### 3. **Smart Exception Handling**
- Only retries tests that fail due to specific exception types
- Common retryable exceptions:
  - `TimeoutException`
  - `StaleElementReferenceException`
  - `WebDriverException`
  - `InvalidArgumentException`

## Configuration

Add these properties to `src/main/resources/config.properties`:

```properties
# Enable/disable retry mechanism
test.retry.enabled=true

# Maximum retry attempts
test.retry.count=2

# Delay between retries (milliseconds)
test.retry.delay.ms=1000

# Exception types to retry (comma-separated)
test.retry.exceptions=org.openqa.selenium.TimeoutException,org.openqa.selenium.StaleElementReferenceException,org.openqa.selenium.WebDriverException,org.openqa.selenium.InvalidArgumentException
```

## Features

### ✅ **Automatic Operation**
- No code changes required in test methods
- Works with existing test structure
- Thread-safe implementation

### ✅ **Detailed Logging**
- Logs retry attempts in ExtentReports
- Shows exception details
- Tracks retry counts

### ✅ **Configurable**
- Enable/disable via properties
- Adjust retry count and delay
- Customize retryable exceptions

### ✅ **Performance Optimized**
- Only retries specific exception types
- Clears retry data on test success
- Minimal overhead

## Usage

1. **Enable Retry**: Set `test.retry.enabled=true` in config.properties
2. **Run Tests**: Execute tests normally - retry happens automatically
3. **Monitor**: Check ExtentReports for retry logs and final results

## Example Output

```
Test Suite Started: Suite
Retry Mechanism Status: ENABLED
Max Retry Count: 2
Retry Delay: 1000ms

[ExtentReports Log]
Test failed, retrying... (Attempt 1 of 2)
Exception: TimeoutException - timeout: Timed out receiving message from renderer
Test failed, retrying... (Attempt 2 of 2)
Exception: TimeoutException - timeout: Timed out receiving message from renderer
Test failed after 2 retry attempts
Final Exception: TimeoutException - timeout: Timed out receiving message from renderer
```

## Benefits

- **Reduced False Failures**: Handles intermittent test failures
- **Better Reliability**: Improves test suite stability
- **No Code Changes**: Works with existing tests
- **Easy Configuration**: Simple property-based setup
- **Detailed Reporting**: Clear visibility into retry attempts 