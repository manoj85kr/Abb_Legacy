package com.automation.pages;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.automation.config.ConfigManager;
import com.automation.locators.Commerce_Workspace_Locators;
import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Import_Export_Intent_Entities_Locators;
import com.automation.locators.Training_Audit_Locators;
import com.automation.locators.Validate_Workspace_Locators;
import com.automation.utils.WaitHelper;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;
	private FluentWait<WebDriver> fluentWait;
	private static final int DEFAULT_TIMEOUT = 20;
	private static final int POLLING_INTERVAL = 500;
	private static final Duration TIMEOUT = Duration.ofSeconds(DEFAULT_TIMEOUT);
	private static final Duration POLLING = Duration.ofMillis(POLLING_INTERVAL);

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, TIMEOUT);
		this.fluentWait = new FluentWait<>(driver).withTimeout(TIMEOUT).pollingEvery(POLLING)
				.ignoring(NoSuchElementException.class).ignoring(StaleElementReferenceException.class);
		PageFactory.initElements(driver, this);
	}

	public String tabSelection(String text) {
		return "//nav/div/div/div[contains(text(),'" + text + "')]";
	}

	/**
	 * Wait for element to be clickable
	 * 
	 * @param element WebElement to wait for
	 * @return WebElement once it is clickable
	 */
	public WebElement waitForElementClickable(String locator) {
		try {
			return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Element did not become clickable within " + DEFAULT_TIMEOUT + " seconds: " + By.xpath(locator));
		}
	}

	/**
	 * Wait for element to be clickable
	 * 
	 * @param element WebElement to wait for
	 * @return WebElement once it is clickable
	 */
	public WebElement waitForElementClickable(WebElement We) {
		try {
			return wait.until(ExpectedConditions.elementToBeClickable(We));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Element did not become clickable within " + DEFAULT_TIMEOUT + " seconds: " + We);
		}
	}

	/**
	 * Clicks on an element identified by the given XPath locator after ensuring it
	 * is clickable. Includes error handling, logging, and optional element
	 * highlighting for debugging.
	 * 
	 * @param locator The XPath locator of the element to click.
	 * @return true if the click is successful, false otherwise.
	 * 
	 * @author Manoj
	 */
	protected boolean click(String locator) {
		try {
			WebElement element = waitForElementClickable(locator);
			// Optional: Highlight element before clicking (useful for debugging)
			highlightElement(element);
			element.click();
			System.out.println("Clicked element: " + locator);
			return true;
		} catch (Exception e) {
			System.err.println("Failed to click element: " + locator + " | Error: " + e.getMessage());
			return false;
		}
	}

	/**
	 * Highlights a WebElement by adding a red border (useful for debugging).
	 * 
	 * @param element The WebElement to be highlighted.
	 */
	protected void highlightElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].style.border='2px solid red'", element);
	}

	public void clickWhenReady(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebElement element = waitForElementClickable(locator);
				element.click();
				System.out.println("Successfully clicked element: " + locator);
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element went stale. Retrying...");
			} catch (ElementClickInterceptedException e) {
				System.out.println("Attempt " + (i + 1) + ": Click intercepted. Scrolling to element and retrying...");
				try {
					WebElement element = waitForElementClickable(locator);
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});",
							element);
					Thread.sleep(1000); // Allow time for scroll
					element.click();
					System.out.println("Successfully clicked element after scrolling: " + locator);
					return;
				} catch (Exception innerException) {
					System.out.println("Scroll and retry failed: " + innerException.getMessage());
				}
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not found or not clickable: " + locator);
			}

			// Wait before retrying
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt(); // Restore interrupted state
				throw new RuntimeException("Thread was interrupted while waiting to retry clicking: " + locator);
			}
		}

		throw new RuntimeException("Failed to click element after multiple retries: " + locator);
	}

	/**
	 * // * Clicks on an element when it is ready (clickable), with retries for
	 * handling // * stale elements. // * // * @param locator The XPath locator of
	 * the element to be clicked. // * @throws RuntimeException if the element
	 * cannot be clicked after multiple // * retries. // * // * @author manoj //
	 */
//	public void clickWhenReady(String locator) {
//		int retryCount = 3;
//
//		for (int i = 0; i < retryCount; i++) {
//			try {
//				WebElement element = waitForElementClickable(locator);
//				element.click();
//				System.out.println("Successfully clicked element: " + locator);
//				return;
//			} catch (StaleElementReferenceException e) {
//				System.out.println("Attempt " + (i + 1) + ": Element went stale. Retrying...");
//			} catch (ElementClickInterceptedException e) {
//				System.out.println(
//						"Attempt " + (i + 1) + ": Element not clickable due to overlay/interference. Retrying...");
//			} catch (TimeoutException e) {
//				throw new RuntimeException("Timeout: Element not found or not clickable: " + locator);
//			}
//
//			// Wait before retrying
//			try {
//				Thread.sleep(500);
//			} catch (InterruptedException e) {
//				Thread.currentThread().interrupt(); // Restore interrupted state
//				throw new RuntimeException("Thread was interrupted while waiting to retry clicking: " + locator);
//			}
//		}
//
//		throw new RuntimeException("Failed to click element after multiple retries: " + locator);
//	}

	public void clickWhenReady(WebElement element) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				element.click();
				System.out.println("Successfully clicked element: " + element);
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element went stale. Retrying...");
			} catch (ElementClickInterceptedException e) {
				System.out.println(
						"Attempt " + (i + 1) + ": Element not clickable due to overlay/interference. Retrying...");
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not found or not clickable: " + element);
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt(); // Restore interrupted state
				throw new RuntimeException("Thread was interrupted while waiting to retry clicking: " + element);
			}
		}

		throw new RuntimeException("Failed to click element after multiple retries: " + element);
	}

	/**
	 * Performs a mouse click action on a given WebElement after ensuring it is
	 * clickable.
	 *
	 * @param element The WebElement to be clicked using mouse action.
	 * @throws RuntimeException if the element cannot be clicked.
	 *
	 * @author manoj
	 */
	public void mouseActionClickable(WebElement element) {
		if (element == null) {
			throw new IllegalArgumentException("Element provided is null. Cannot perform mouse click.");
		}
		try {
			// Wait for element to be clickable
			WebElement clickableElement = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.elementToBeClickable(element));

			// Optional: Highlight the element before clicking for debugging
			highlightElement(clickableElement);

			// Perform mouse click action
			new Actions(driver).click(clickableElement).perform();
			System.out.println("Successfully clicked element using mouse action.");
		} catch (TimeoutException e) {
			throw new RuntimeException("Timeout: Element not clickable after waiting. " + e.getMessage());
		} catch (StaleElementReferenceException e) {
			throw new RuntimeException(
					"StaleElementReferenceException: Element is no longer in the DOM. " + e.getMessage());
		} catch (ElementClickInterceptedException e) {
			throw new RuntimeException(
					"ElementClickInterceptedException: Element is blocked by another element. " + e.getMessage());
		} catch (Exception e) {
			throw new RuntimeException("Unexpected error while performing mouse click action: " + e.getMessage());
		}
	}

	/**
	 * Sends text input to an element identified by its XPath locator after ensuring
	 * it is visible.
	 * 
	 * @param locator The XPath locator of the input field.
	 * @param text    The text to be entered.
	 * @throws RuntimeException if the element cannot be found or interacted with.
	 * 
	 * @author manoj
	 */
	protected void sendKeys(String locator, String text) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait for element to be visible
				WebElement element = waitForElementVisible(locator);

				// Clear existing text before sending new input
				element.clear();
				element.sendKeys(text);
				System.out.println("Successfully entered text: '" + text + "' into element: " + locator);
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				throw new RuntimeException("Element not found: " + locator);
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not visible: " + locator);
			} catch (Exception e) {
				throw new RuntimeException(
						"Unexpected error while sending keys to element: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException("Thread interrupted while retrying sendKeys for element: " + locator);
			}
		}

		throw new RuntimeException("Failed to enter text after multiple retries: " + locator);
	}

	/**
	 * Sends text input to a WebElement after ensuring it is clickable and visible.
	 * 
	 * @param element The WebElement to send text to.
	 * @param text    The text to be entered.
	 * @throws RuntimeException if the element cannot be interacted with after
	 *                          multiple retries.
	 * 
	 * @author manoj
	 */
	public void sendKeys(WebElement element, String text) {
		if (element == null) {
			throw new IllegalArgumentException("Provided WebElement is null. Cannot send keys.");
		}

		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Wait until the element is visible and clickable
				wait.until(ExpectedConditions.visibilityOf(element));
				wait.until(ExpectedConditions.elementToBeClickable(element));

				// Optional: Highlight element before sending keys (for debugging)
				highlightElement(element);

				// Clear existing text before entering new input
				element.clear();
				element.sendKeys(text);

				System.out.println("Successfully entered text: '" + text + "' into element.");
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (ElementNotInteractableException e) {
				System.out.println("Attempt " + (i + 1) + ": Element not interactable. Retrying...");
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not visible/clickable after waiting.");
			} catch (Exception e) {
				throw new RuntimeException("Unexpected error while sending keys: " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException("Thread interrupted while retrying sendKeys.");
			}
		}

		throw new RuntimeException("Failed to send text after multiple retries.");
	}

	/**
	 * Retrieves the text content of an element identified by its XPath locator
	 * after ensuring it is visible.
	 *
	 * @param locator The XPath locator of the target element.
	 * @return The text content of the element.
	 * @throws RuntimeException if the element cannot be found or interacted with
	 *                          after multiple retries.
	 * 
	 * @author manoj
	 */
	protected String getText(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				// Wait for the element to be visible
				WebElement element = waitForElementVisible(locator);

				// Retrieve and return the text
				String text = element.getText().trim();
				System.out.println("Retrieved text: '" + text + "' from element: " + locator);
				return text;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				throw new RuntimeException("Element not found: " + locator);
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not visible: " + locator);
			} catch (Exception e) {
				throw new RuntimeException(
						"Unexpected error while retrieving text from element: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException("Thread interrupted while retrying getText for element: " + locator);
			}
		}

		throw new RuntimeException("Failed to retrieve text after multiple retries: " + locator);
	}

	/**
	 * Wait for element to be visible
	 * 
	 * @param element WebElement to wait for
	 * @return WebElement once it is visible
	 */
	public WebElement waitForElementVisible(WebElement element) {
		try {
			return wait.until(ExpectedConditions.visibilityOf(element));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Element did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + element);
		}
	}

	/**
	 * Wait for element to be visible with custom timeout and handle
	 * StaleElementReferenceException.
	 * 
	 * @param locator XPath of the element
	 * @return WebElement once it is visible
	 */
	public WebElement waitForElementVisible(String locator) {
		int attempts = 0;
		while (attempts < 3) { // Retry up to 3 times
			try {
				return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
			} catch (TimeoutException e) {
				throw new TimeoutException(
						"Element did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + locator);
			}
			attempts++;
		}
		throw new NoSuchElementException("Element not found after multiple retries: " + locator);
	}

	public WebElement waitForElementVisible(String locator, Duration timeoutInSeconds) {
		try {
			WebDriverWait customWait = new WebDriverWait(driver, timeoutInSeconds);
			return customWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Element did not become visible within " + timeoutInSeconds + " seconds: " + locator);
		}
	}

	/**
	 * Wait for element to be visible with custom timeout.
	 * 
	 * @param locator XPath locator of the element
	 * @return true if the element is visible, false otherwise
	 */
	public boolean waitForElementvisible(String locator) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
			return true; // Element is visible
		} catch (TimeoutException e) {
			System.err.println("Element did not become visible within " + DEFAULT_TIMEOUT + " seconds: " + locator);
			return false; // Element is not visible
		}
	}

	/**
	 * Wait for all elements matching locator to be present
	 * 
	 * @param locator By locator to find elements
	 * @return List<WebElement> once elements are present
	 */
	public List<WebElement> waitForAllElementsPresent(By locator) {
		try {
			return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Elements did not become present within " + DEFAULT_TIMEOUT + " seconds: " + locator);
		}
	}

	/**
	 * Wait for elements to be visible
	 * 
	 * @param locator XPath of the WebElements to wait for
	 * @return List of WebElements once they are visible
	 */
	public List<WebElement> waitForElementsVisible(String locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(locator)));
	}

	/**
	 * Wait for elements to be visible
	 * 
	 * @param locator XPath of the WebElements to wait for
	 * @return List of WebElements once they are visible
	 */
	public List<WebElement> waitForListElementsSize(String locator) {
		try {
			return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(locator)));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Elements did not become present within " + DEFAULT_TIMEOUT + " seconds: " + locator);
		}
	}

	/**
	 * Wait for element to be invisible
	 *
	 * @param locator Xpath of the WebElement to wait for
	 * @return boolean true if element is invisible, false if timeout occurs
	 */
	public boolean waitForElementInvisible(String locator) {
		try {
			return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(locator)));
		} catch (TimeoutException e) {
			return false; // Instead of throwing an exception, return false to handle failure gracefully
		}
	}

	public boolean isElementNotPresent(String locator) {
		return driver.findElements(By.xpath(locator)).isEmpty();
	}

	/**
	 * Wait for text to be present in element
	 * 
	 * @param element WebElement to check
	 * @param text    Text to wait for
	 * @return boolean true if text is present
	 */
	public boolean waitForTextPresent(String locator, String text) {
		try {
			return wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath(locator)), text));
		} catch (TimeoutException e) {
			throw new TimeoutException("Text '" + text + "' did not appear within " + DEFAULT_TIMEOUT + " seconds");
		}
	}

	/**
	 * Wait for element to be present in DOM
	 * 
	 * @param locator By locator to find element
	 * @return WebElement once it is present
	 */
	public WebElement waitForElementPresent(String locator) {
		try {
			return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));
		} catch (TimeoutException e) {
			throw new TimeoutException(
					"Element did not become present within " + DEFAULT_TIMEOUT + " seconds: " + locator);
		}
	}

	/**
	 * Wait for element attribute to contain specific value
	 * 
	 * @param element   WebElement to check
	 * @param attribute Attribute name
	 * @param value     Expected value
	 * @return boolean true if attribute contains value
	 */
	public boolean waitForAttributeContains(String locator, String attribute, String value) {
		try {
			return wait.until(
					ExpectedConditions.attributeContains(driver.findElement(By.xpath(locator)), attribute, value));
		} catch (TimeoutException e) {
			throw new TimeoutException("Attribute '" + attribute + "' did not contain '" + value + "' within "
					+ DEFAULT_TIMEOUT + " seconds");
		}
	}

	/**
	 * Wait for page load complete
	 */
	public void waitForPageLoad() {
		wait.until(
				driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
	}

	/**
	 * Wait for AJAX calls to complete
	 */
	public void waitForAjaxComplete() {
		wait.until(driver -> ((JavascriptExecutor) driver).executeScript("return jQuery.active == 0"));
	}

	/**
	 * Wait for element with custom condition
	 * 
	 * @param condition      Custom wait condition
	 * @param timeoutMessage Custom timeout message
	 * @return WebElement that matches condition
	 */
	public WebElement waitForCustomCondition(Function<WebDriver, WebElement> condition, String timeoutMessage) {
		try {
			return fluentWait.until(condition);
		} catch (TimeoutException e) {
			throw new TimeoutException(timeoutMessage);
		}
	}

	/**
	 * Wait for element to be stable (not moving)
	 * 
	 * @param element WebElement to check
	 */
	public void waitForElementToBeStable(String locator) {
		Point initialLocation = null;
		Point finalLocation;
		int attempts = 0;
		int maxAttempts = 10;

		do {
			if (initialLocation != null) {
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					break;
				}
			}
			initialLocation = driver.findElement(By.xpath(locator)).getLocation();
			finalLocation = driver.findElement(By.xpath(locator)).getLocation();
			attempts++;
		} while (!initialLocation.equals(finalLocation) && attempts < maxAttempts);
	}

	/**
	 * Wait for animation to complete
	 * 
	 * @param element WebElement with animation
	 */
	public void waitForAnimationToComplete(String locator) {
		wait.until(driver -> {
			String opacity = driver.findElement(By.xpath(locator)).getCssValue("opacity");
			String transform = driver.findElement(By.xpath(locator)).getCssValue("transform");
			return opacity.equals("1") && (transform.equals("none") || transform.equals("matrix(1, 0, 0, 1, 0, 0)"));
		});
	}

	/**
	 * Get XPath of element
	 * 
	 * @param element WebElement to get XPath for
	 * @return String XPath
	 */
	private String getXPath(String locator) {
		return (String) ((JavascriptExecutor) driver)
				.executeScript("function getElementXPath(elt) {" + "var path = \"\";"
						+ "for (; elt && elt.nodeType == 1; elt = elt.parentNode) {" + "var idx = getElementIdx(elt);"
						+ "var xname = elt.tagName;" + "if (idx > 1) xname += \"[\" + idx + \"]\";"
						+ "path = \"/\" + xname + path;" + "}" + "return path;" + "}" + "function getElementIdx(elt) {"
						+ "var count = 1;" + "for (var sib = elt.previousSibling; sib; sib = sib.previousSibling) {"
						+ "if(sib.nodeType == 1 && sib.tagName == elt.tagName) count++;" + "}" + "return count;" + "}"
						+ "return getElementXPath(arguments[0]);", driver.findElement(By.xpath(locator)));
	}

	/**
	 * Wait for element to be present and check if it is disabled
	 * 
	 * @param locator XPath of the WebElement to check
	 * @return true if the element is disabled, false otherwise
	 */
	public boolean isDisabled(String locator) {
		try {
			WebElement element = waitForElementVisible(locator);
			return !element.isEnabled();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Wait for element to be present and check if it is enabled
	 * 
	 * @param locator XPath of the WebElement to check
	 * @return true if the element is enabled, false otherwise
	 */
	public boolean isEnabled(String locator) {
		try {
			WebElement element = waitForElementVisible(locator);
			return element.isEnabled();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Wait for element to be present and check if it is selected
	 * 
	 * @param locator XPath of the WebElement to check
	 * @return true if the element is selected, false otherwise
	 */
	public boolean isSelected(String locator) {
		try {
			WebElement element = waitForElementVisible(locator);
			return element.isSelected();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/**
	 * Wait for element to be present and check if it is displayed, handling
	 * StaleElementReferenceException.
	 * 
	 * @param locator XPath of the WebElement to check
	 * @return true if the element is displayed, false otherwise
	 */
	public boolean isDisplayed(String locator) {
		int attempts = 0;
		while (attempts < 3) { // Retry up to 3 times if stale element occurs
			try {
				WebElement element = waitForElementVisible(locator);
				return element.isDisplayed();
			} catch (StaleElementReferenceException e) {
				System.out.println(
						"Stale Element Reference Exception encountered. Retrying... Attempt: " + (attempts + 1));
			} catch (TimeoutException e) {
				System.out.println("Element not visible within timeout: " + locator);
				return false;
			} catch (NoSuchElementException e) {
				System.out.println("Element not found: " + locator);
				return false;
			}
			attempts++;
		}
		return false; // Return false if element is stale after retries
	}

	public boolean isDisplayed(WebElement element) {
		int attempts = 0;
		while (attempts < 3) { // Retry up to 3 times if stale element occurs
			try {
				waitForElementVisible(element);
				return element.isDisplayed();
			} catch (StaleElementReferenceException e) {
				System.out.println(
						"Stale Element Reference Exception encountered. Retrying... Attempt: " + (attempts + 1));
			} catch (TimeoutException e) {
				System.out.println("Element not visible within timeout: " + element);
				return false;
			} catch (NoSuchElementException e) {
				System.out.println("Element not found: " + element);
				return false;
			}
			attempts++;
		}
		return false; // Return false if element is stale after retries
	}

	/**
	 * Moves the mouse to an element and retrieves its tooltip message.
	 *
	 * @param locator The XPath locator of the target element.
	 * @return The tooltip message (if available), otherwise an empty string.
	 * @throws RuntimeException if the element cannot be found or hovered over.
	 *
	 * @author Your Name
	 */
	protected String actionMoveToElement(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Wait for the element to be visible
				WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));

				// Hover over the element
				Actions actions = new Actions(driver);
				actions.moveToElement(element).perform();
				System.out.println("Hovered over element: " + locator);

				// Wait briefly to allow tooltip to appear
				Thread.sleep(500);

				// Retrieve tooltip text from multiple possible attributes
				String tooltip = element.getAttribute("aria-label");
				if (tooltip == null || tooltip.isEmpty()) {
					tooltip = element.getAttribute("title");
				}
				if (tooltip == null || tooltip.isEmpty()) {
					tooltip = element.getText();
				}

				tooltip = (tooltip != null) ? tooltip.trim() : "";
				System.out.println("Tooltip text retrieved: '" + tooltip + "'");
				return tooltip;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				throw new RuntimeException("Element not found: " + locator);
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not visible: " + locator);
			} catch (Exception e) {
				throw new RuntimeException(
						"Unexpected error while hovering over element: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException(
						"Thread interrupted while retrying actionMoveToElement for element: " + locator);
			}
		}

		throw new RuntimeException("Failed to retrieve tooltip after multiple retries: " + locator);
	}

	/**
	 * Sends text input to a text field using Actions class and presses ENTER.
	 *
	 * @param locator The XPath locator of the target input field.
	 * @param text    The text to be entered.
	 * @throws RuntimeException if the element cannot be found or interacted with.
	 * 
	 * @author Your Name
	 */
	protected void actionEnter(String locator, String text) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Wait for the text field to be visible and clickable
				WebElement textField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));

				// Highlight the text field (for debugging)
				highlightElement(textField);
				Thread.sleep(500);
				// Use Actions class to send text and press ENTER
				Actions actions = new Actions(driver);
				Thread.sleep(500);
				actions.sendKeys(textField, text).sendKeys(Keys.ENTER).perform();

				System.out.println("Entered text: '" + text + "' and pressed ENTER on element: " + locator);
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				throw new RuntimeException("Element not found: " + locator);
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not visible/clickable: " + locator);
			} catch (Exception e) {
				throw new RuntimeException(
						"Unexpected error while sending keys to element: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException("Thread interrupted while retrying actionEnter for element: " + locator);
			}
		}

		throw new RuntimeException("Failed to enter text and press ENTER after multiple retries: " + locator);
	}

	/**
	 * Clears the text inside an input field by selecting all content and deleting
	 * it using Actions.
	 *
	 * @param locator The XPath locator of the target input field.
	 * @throws RuntimeException if the element cannot be found or interacted with.
	 * 
	 * @author Your Name
	 */
	protected boolean clearSelectAllTextBoxInActions(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Wait for the text field to be visible and enabled
				WebElement textField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));

				// Highlight the text field (for debugging)
				highlightElement(textField);

				// Use Actions to select all and delete
				Actions actions = new Actions(driver);
				actions.click(textField).keyDown(Keys.COMMAND).sendKeys("a").keyUp(Keys.COMMAND)
						.sendKeys(Keys.BACK_SPACE).perform();

				// Confirm the field is cleared
				if (textField.getAttribute("value").isEmpty()) {
					System.out.println("Successfully cleared text box: " + locator);
					return true; // Return true if successful
				}

			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				System.err.println("Element not found: " + locator);
				return false; // Return false if element is not found
			} catch (TimeoutException e) {
				System.err.println("Timeout: Element not visible/clickable: " + locator);
				return false; // Return false if timeout occurs
			} catch (Exception e) {
				System.err.println("Unexpected error while clearing text box: " + locator + " | " + e.getMessage());
				return false; // Return false for any unexpected error
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println(
						"Thread interrupted while retrying clearSelectAllTextBoxInActions for element: " + locator);
				return false;
			}
		}

		System.err.println("Failed to clear text box after multiple retries: " + locator);
		return false; // Return false after all retries fail
	}

	/**
	 * Scrolls smoothly to an element using JavaScript, with multiple fallback
	 * mechanisms.
	 *
	 * @param locator The XPath locator of the target element.
	 * @throws RuntimeException if the element cannot be found or scrolled to.
	 * 
	 * @author manoj
	 */
	public void scrollingElement(String locator) {
		int retryCount = 3;
		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Wait for element to be visible (not just present)
				WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));

				// First Attempt: Smooth Scrolling
				js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
				Thread.sleep(500); // Allow UI to settle

				// If still not in viewport, use direct scroll
				if (!isElementInViewport(element)) {
					System.out.println("Element not in viewport, retrying with manual scrolling...");
					js.executeScript("window.scrollBy(0, arguments[0].getBoundingClientRect().top - 100);", element);
				}

				System.out.println("Scrolled to element: " + locator);
				return;

			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				throw new RuntimeException("Element not found: " + locator);
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not found within the given time: " + locator);
			} catch (Exception e) {
				throw new RuntimeException("Unexpected error while scrolling: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException("Thread interrupted while retrying scrollingElement: " + locator);
			}
		}

		throw new RuntimeException("Failed to scroll to element after multiple retries: " + locator);
	}

	/**
	 * Checks if the element is within the viewport.
	 *
	 * @param element WebElement to check.
	 * @return true if element is in viewport, false otherwise.
	 */
	private boolean isElementInViewport(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return (Boolean) js.executeScript("var rect = arguments[0].getBoundingClientRect();"
				+ "return (rect.top >= 0 && rect.bottom <= window.innerHeight);", element);
	}

	/**
	 * Scrolls smoothly to an element using JavaScript.
	 *
	 * @param locator The XPath locator of the target element.
	 * @throws RuntimeException if the element cannot be found or scrolled to.
	 * 
	 * @author Your Name
	 */
	public void scrollingToElement(String locator) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Wait for the element to be present in the DOM
				WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));

				// Scroll to the element using JavaScript with smooth behavior
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);

				System.out.println("Scrolled to element: " + locator);
				return;
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Element became stale. Retrying...");
			} catch (NoSuchElementException e) {
				throw new RuntimeException("Element not found: " + locator);
			} catch (TimeoutException e) {
				throw new RuntimeException("Timeout: Element not found within the given time: " + locator);
			} catch (Exception e) {
				throw new RuntimeException(
						"Unexpected error while scrolling to element: " + locator + " | " + e.getMessage());
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException(
						"Thread interrupted while retrying scrollingToElement for element: " + locator);
			}
		}

		throw new RuntimeException("Failed to scroll to element after multiple retries: " + locator);
	}

	/**
	 * Waits for an element to be visible and then clicks it.
	 * 
	 * @param locator The By locator of the element.
	 */
	public boolean waitForAndClick(String locator) {
		waitForElementVisible(locator);
		clickWhenReady(locator);
		return true;

	}

	public String chooseProject(String projectName) {
		return "//div[contains(text(),'" + projectName + "')]";
	}

	public boolean catalogFileUpload(String catalog) throws IOException, InterruptedException {
		driver.findElement(By.xpath(Commerce_Workspace_Locators.productCatalogueFileUpload)).sendKeys(catalog);
		loggerInfo("contentTag Product Catalogue is added!!!!!");
		return true;
	}

	public boolean importIntentEntities(String files) throws IOException, InterruptedException {
		driver.findElement(By.xpath(Import_Export_Intent_Entities_Locators.importExportFileUpload)).sendKeys(files);
		return true;
	}

	public String workspaceStatusMethodWithDeletionPopup() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		try {
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);

			isDisplayed(Training_Audit_Locators.saveTrainContentDeletionConfirmationPopup);
			isDisplayed(Training_Audit_Locators.saveTrainDeletionConfirmationPopupConfirmButton);
			clickIfVisible(Training_Audit_Locators.saveTrainDeletionConfirmationPopupConfirmButton);

			try {
				waitForElementVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message);
				clickWhenReady(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			waitConditionImplicit();

			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				statusWorkspace = "Ready";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	public String workspaceStatusMethod() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		try {
			if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
				try {
					if (isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
							&& clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)) {
						waitConditionImplicit();
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			waitConditionImplicit();
			if (isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			}

			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				statusWorkspace = "Ready";
			}

			try {
				isDisplayed(Generic_Workspace_Locators.successMessageToastCloseButton);
				clickIfVisible(Generic_Workspace_Locators.successMessageToastCloseButton);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	public String workspaceStatusMethodForEntities() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		try {
			if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
				waitConditionImplicit();
			}
			waitConditionImplicit();
			if (isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			}

			waitConditionImplicit();
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				clickIfVisible("//body");
				statusWorkspace = "Ready";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	public String workspaceStatusMethodWithProceedOption() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		try {
			if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					&& clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)) {
				try {
					if (isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
							&& clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)) {
						waitConditionImplicit();
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (isDisplayed(Generic_Workspace_Locators.workspace_Status)
					&& getText(Generic_Workspace_Locators.workspace_Status).contains("In Progress")) {
				waitConditionImplicit();
				statusWorkspace = "In Progress";
			}
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				try {
					waitForElementVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Skip_Button);
					clickWhenReady(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Skip_Button);
				} catch (Exception e) {
					loggerInfo("Skip button click failed: " + e.getMessage());
					e.printStackTrace();
				}
				clickIfVisible("//body");
				statusWorkspace = "Ready";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	public boolean review_Intent_Navigation() throws IOException, InterruptedException {
		try {
			if (!isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Intent_popup)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Intent_Button)
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean review_Intent_Skip_Navigation() throws IOException, InterruptedException {
		try {
			if (!isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Intent_popup)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Review_Skip_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public String workspaceStatusMethodWithProceedOptionFailed() throws InterruptedException, IOException {
		String statusWorkspace = "";
		try {
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();
			waitForElementVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup);
			loggerInfo("create_New_WorkSpace_Catalog_upload_Confirmation_popup proceed button is displayed!!!!!");
			clickWhenReady(
					Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button);
			Thread.sleep(3000);
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Failed")) {
				statusWorkspace = "Failed";
				waitConditionImplicit();
			}
		} catch (Exception e) {
			loggerInfo("Exception occurred while handling workspace status: " + e.getMessage());
			e.printStackTrace();
			statusWorkspace = "Exception_Failed";
		}
		return statusWorkspace;
	}

	public String workspaceStatusMethodWithProceedOptionWithoutReviewSkip() throws InterruptedException, IOException {
		String statusWorkspace = "";

		try {
			// Step 1: Click Save & Train
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();

			// Step 2: Handle Confirmation Popup
			waitForElementVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup);
			loggerInfo("Catalog upload confirmation popup is displayed. Clicking Proceed...");
			clickWhenReady(
					Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button);
			Thread.sleep(3000); // Optional: Replace with dynamic wait

			// Step 3: Monitor Workspace Status
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);

			while ("In Progress".equalsIgnoreCase(statusWorkspace)) {
				loggerInfo("Workspace status: In Progress. Waiting...");
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}

			// Step 4: Final Status Check
			if ("Ready".equalsIgnoreCase(statusWorkspace)) {
				loggerInfo("Workspace status is 'Ready'.");
				waitConditionImplicit();
			} else {
				loggerInfo("Workspace status is: " + statusWorkspace);
			}

		} catch (Exception e) {
			loggerInfo("Exception during workspace status check (no review skip): " + e.getMessage());
			e.printStackTrace();
			statusWorkspace = "Exception_Failed";
		}

		return statusWorkspace;
	}

	public boolean getTheFileFromPath(String fileNames) {
		File folder = new File(System.getProperty("user.dir") + "/Downloads/");
		File[] listOfFiles = folder.listFiles();
		boolean found = false;
		File f = null;
		for (File listOfFile : listOfFiles) {
			if (listOfFile.isFile()) {
				String fileName = listOfFile.getName();
				if (fileName.equalsIgnoreCase(fileNames)) {
					f = new File(fileName);
					found = true;
					System.out.println("File Found :" + fileName);
					break;
				}
			}
		}
		return found;
	}

	public String fileFormat(String fileNames) {
		String filePath = System.getProperty("user.dir") + "/Downloads/" + fileNames;
		Path path = Paths.get(filePath);
		String fileName = path.getFileName().toString();
		System.out.println("File Name: " + fileName);
		String fileExtension = "";
		int dotIndex = fileName.lastIndexOf('.');
		if (dotIndex != -1 && dotIndex < fileName.length() - 1) {
			fileExtension = fileName.substring(dotIndex + 1);
		}
		return fileExtension;
	}

	public boolean maxDepthOfScraping(String option) throws IOException, InterruptedException {
		try {
			waitConditionImplicit();
			loggerInfo("maxDepthScrappingLabel is displayed!!!!!!");
			clickWhenReady(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown);
			for (WebElement We : driver.findElements(
					By.xpath(Generic_Workspace_Locators.ListElementmaxDepthScrappingLabel_Dropdown_Values))) {
				if (We.getText() != "" && We != null) {
					if (We.getText().equalsIgnoreCase(option)) {
						loggerInfo("maxDepthScrappingLabel_Dropdown_Values is displayed!!!!!!");
						We.click();
						break;
					}
				}
			}
			escButton();
			loggerInfo("WebScrapping depth is selected !!!!!!!");
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public String[] csvRead() throws IOException {
		String[] columns = null;
		try {
			BufferedReader br = new BufferedReader(
					new FileReader("/Users/manoj.kr/Documents/abb_automation/Downloads/teach_sample_csv.csv"));
			String header = br.readLine();
			if (header != null) {
				columns = header.split(",");
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return columns;
	}

	public void waitConditionImplicit() throws InterruptedException, IOException {
		Thread.sleep(500);
	}

	public void fluentWaitCondition(WebElement element) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(180))
				.pollingEvery(Duration.ofSeconds(5)).ignoring(org.openqa.selenium.NoSuchElementException.class);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public String selectContentTag(String locator, String tagName) {
		String values = "";
		try {
			List<WebElement> elements = waitForElementsVisible(locator);
			for (WebElement element : elements) {
				if (element.getText().equalsIgnoreCase(tagName)) {
					values = element.getText();
					element.click();
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return values;
	}

	public void scrollingToElement(WebElement We) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", We);
	}

	public boolean escButton() {
		try {
			Actions action = new Actions(driver);
			action.sendKeys(Keys.ESCAPE).build().perform();
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public void clearTextBoxInActions(WebElement WE) {
		while (!WE.getAttribute("value").equals("")) {
			WE.sendKeys(Keys.END);
			WE.sendKeys(Keys.BACK_SPACE);
		}
	}

//	public boolean clearTextBoxInActions(String locator) {
//		WebElement element = driver.findElement(By.xpath(locator));
//		while (!element.getAttribute("value").equals("")) {
//			element.sendKeys(Keys.END);
//			element.sendKeys(Keys.BACK_SPACE);
//			return true;
//		}
//		return false;
//	}

	public boolean clearTextBoxInActions(String locator) {
		WebElement element = driver.findElement(By.xpath(locator));

		// Keep deleting until the text box is empty
		while (!element.getAttribute("value").isEmpty()) {
			element.sendKeys(Keys.COMMAND + "a"); // Select all text
			element.sendKeys(Keys.BACK_SPACE); // Delete selected text
		}

		// Validate if the text box is empty
		return element.getAttribute("value").isEmpty();
	}

	public void clearSelectAllTextBoxInActions(WebElement WE) {
		while (!WE.getAttribute("value").equals("")) {
			WE.sendKeys(Keys.HOME);
			WE.sendKeys(Keys.chord(Keys.SHIFT, Keys.DOWN));
			WE.sendKeys(Keys.BACK_SPACE);
		}
	}

	public String actionMoveToElement(WebElement WE) {
		Actions actions = new Actions(driver);
		actions.moveToElement(WE).perform();
		String toolTipMessage = WE.getAttribute("aria-label");
		return toolTipMessage;
	}

	public void actionEnter(WebElement WE, String text) {
		WebElement textField = WE;
		Actions actions = new Actions(driver);
		actions.sendKeys(textField, text).sendKeys(Keys.ENTER).perform();
	}

	public void scrollToBottomOfPage() {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("window.scrollTo(0, document.body.scrollHeight)");

	}

	public void loggerInfo(String loggerInfo) throws IOException, InterruptedException, IOException {
		// logger.log(LogStatus.INFO, loggerInfo);
		// captureScreenshot(loggerInfo);
	}

	public String getTodayDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("dd_MM_yyyy");
		Date date = new Date();
		return formatter.format(date);
	}

	public static String getFormattedCurrentDateTime() {
		LocalDateTime now = LocalDateTime.now();
		// Get day of the month
		int day = now.getDayOfMonth();
		String dayWithSuffix = getDayWithSuffix(day);
		// Define formatter for Month and Time
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM_yyyy_HH_mm");
		// Format the date
		String formattedDate = now.format(formatter);
		// Combine the formatted parts
		return dayWithSuffix + "_" + formattedDate;
	}

	// Method to get the day with suffix (1st, 2nd, 3rd, 4th, etc.)
	private static String getDayWithSuffix(int day) {
		if (day >= 11 && day <= 13) {
			return day + "th";
		}
		switch (day % 10) {
		case 1:
			return day + "st";
		case 2:
			return day + "nd";
		case 3:
			return day + "rd";
		default:
			return day + "th";
		}
	}

	public String textGenerator() {
		String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		Random random = new Random();
		StringBuilder sb = new StringBuilder(10);
		for (int i = 0; i < 10; i++) {
			int randomIndex = random.nextInt(CHARACTERS.length());
			char randomChar = CHARACTERS.charAt(randomIndex);
			sb.append(randomChar);
		}
		return sb.toString();
	}

	public String switchToProject(String prj) {
		String returnMessage = "";
		try {
			waitForElementVisible(driver.findElement(By.xpath(Generic_Workspace_Locators.unified_Project_Drop_Down)));
			driver.findElement(By.xpath(Generic_Workspace_Locators.unified_Project_Drop_Down)).click();
			clickWhenReady(chooseProject(prj));
			returnMessage = prj;
		} catch (Exception e) {
			e.printStackTrace();

		}
		return returnMessage;
	}

	public String navigateToBotStudioAiAdmin() throws InterruptedException, IOException {
		String returnMessage = "";
		waitConditionImplicit();
		try {
			driver.findElement(By.xpath(Generic_Workspace_Locators.unified_Project_AI_Admin)).isDisplayed();
		} catch (Exception e) {
			clickWhenReady(Generic_Workspace_Locators.unified_Project_Bot_Studio);
		}
		waitConditionImplicit();
		try {
			clickWhenReady(Generic_Workspace_Locators.unified_Project_AI_Admin);
			waitForElementVisible(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page);
			returnMessage = driver
					.findElement(By.xpath(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page))
					.getText();
		} catch (Exception e) {
			e.printStackTrace();

		}
		return returnMessage;
	}

	public void navigateToBotStudioAiAdminTeachScreen() throws InterruptedException, IOException {
		waitConditionImplicit();
		try {
			clickWhenReady(Generic_Workspace_Locators.unified_Project_Teach_Tab);
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	public void changingProject(String projectName) throws InterruptedException, IOException {
		escButton();
		waitConditionImplicit();
		try {
			switchToProject(projectName);
			navigateToBotStudioAiAdmin();
			clickWhenReady(Generic_Workspace_Locators.unified_Project_AI_Admin);
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	public String workspaceCreation() throws InterruptedException, IOException, IOException {
		String WorkspaceName = "Auto" + textGenerator();
		try {
			if (isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					&& clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					&& isDisplayed(Generic_Workspace_Locators.genericTemplate)
					&& clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					&& clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					&& waitForAndSendText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)) {

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return WorkspaceName;
	}

	public String workspaceCommerceCreation() throws InterruptedException, IOException, IOException {
		String WorkspaceName = "Auto" + textGenerator();
		try {
			if (isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					&& clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					&& isDisplayed(Generic_Workspace_Locators.commerceTemplate)
					&& clickIfVisible(Generic_Workspace_Locators.commerceTemplate)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					&& clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					&& waitForAndSendText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)) {
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return WorkspaceName;
	}

	public String workspaceCreation(String WorkspaceName) throws InterruptedException, IOException, IOException {
		try {
			if (isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					&& clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					&& isDisplayed(Generic_Workspace_Locators.genericTemplate)
					&& clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					&& clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					&& waitForAndSendText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)) {
				Thread.sleep(500);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return WorkspaceName;
	}

	public String workspaceCommerceCreation(String WorkspaceName)
			throws InterruptedException, IOException, IOException {
		try {
			if (isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					&& clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					&& isDisplayed(Generic_Workspace_Locators.commerceTemplate)
					&& clickIfVisible(Generic_Workspace_Locators.commerceTemplate)
					&& isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					&& clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					&& waitForAndSendText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)) {
				Thread.sleep(500);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return WorkspaceName;
	}

	public boolean ContentTabNavigation() throws IOException, InterruptedException {
		try {
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(tabSelection("Teach")) || !clickIfVisible(tabSelection("Teach"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean ContentTabNavigations(String contentTagName) throws IOException, InterruptedException {
		try {
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(tabSelection("Teach")) || !clickIfVisible(tabSelection("Teach"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !waitForAndSendText(Generic_Workspace_Locators.workspaceNewContentTagField, contentTagName)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
							.contains("Content tag created successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false; // Return false if any failure occurs
		}
	}

	public String ContentTabNavigation_Original(String contentTagName)
			throws IOException, InterruptedException, IOException {
		try {
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(tabSelection("Teach")) || !clickIfVisible(tabSelection("Teach"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !waitForAndEnterText(Generic_Workspace_Locators.workspaceNewContentTagField, contentTagName)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
							.contains("Content tag created successfully")) {
				return "Content tag not created successfully";
			}
			return "Content tag created successfully";
		} catch (Exception e) {
			loggerInfo("Error while creating Content Tag: " + e.getMessage());
			return "Content tag not created successfully";
		}
	}

	public String ContentTabNavigation(String contentTagName) throws IOException, InterruptedException {
		try {
			// Step 1: Navigate to Content Tab
			if (!navigateToContentTab()) {
				loggerInfo("Navigation to Content tab failed.");
				return "Content tag not created successfully";
			}

			// Step 2: Check if 'Create New Content Tag' button is enabled and proceed
			if (isEnabled(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
				if (createNewContentTag(contentTagName)) {
					loggerInfo("Content tag created successfully.");
					return "Content tag created successfully";
				} else {
					loggerInfo("Content tag creation steps failed.");
					return "Content tag not created successfully";
				}
			} else {
				driver.findElement(By.xpath("//body")).click();
				loggerInfo("'Create New Content Tag' button is disabled. Retrying navigation...");
				// Retry navigation once more
				if (navigateToContentTabAfterNotVisible()
						&& isEnabled(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
					if (createNewContentTag(contentTagName)) {
						loggerInfo("Content tag created successfully after retry.");
						return "Content tag created successfully";
					}
				}
			}

		} catch (Exception e) {
			loggerInfo("Error while creating Content Tag: " + e.getMessage());
		}
		return "Content tag not created successfully";
	}

	private boolean navigateToContentTab() throws InterruptedException {
		return isDisplayed(tabSelection("Entities")) && clickIfVisible(tabSelection("Entities"))
				&& isDisplayed(tabSelection("Content")) && clickIfVisible(tabSelection("Content"))
				&& isDisplayed(tabSelection("Teach")) && clickIfVisible(tabSelection("Teach"))
				&& isDisplayed(tabSelection("Content")) && clickIfVisible(tabSelection("Content"))
				&& isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				&& clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
	}

	private boolean navigateToContentTabAfterNotVisible() throws InterruptedException {
		return isDisplayed(tabSelection("Entities")) && clickIfVisible(tabSelection("Entities"))
				&& isDisplayed(tabSelection("Content")) && clickIfVisible(tabSelection("Content"))
				&& isDisplayed(tabSelection("Teach")) && clickIfVisible(tabSelection("Teach"))
				&& isDisplayed(tabSelection("Content")) && clickIfVisible(tabSelection("Content"))
				&& isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				&& clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
	}

	private boolean createNewContentTag(String contentTagName) throws InterruptedException {
		return isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
				&& clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
				&& isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
				&& waitForAndEnterText(Generic_Workspace_Locators.workspaceNewContentTagField, contentTagName)
				&& isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
				&& clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
				&& isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
				&& getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
						.contains("Content tag created successfully");
	}

	public boolean ContentTabNavigationEditContent(String contentTagName)
			throws IOException, InterruptedException, IOException {
		try {
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(tabSelection("Teach")) || !clickIfVisible(tabSelection("Teach"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !waitForAndEnterText(Generic_Workspace_Locators.workspaceNewContentTagField, contentTagName)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
							.contains("Content tag created successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			loggerInfo("Error while creating Content Tag: " + e.getMessage());
			return false;
		}
	}

	public boolean workspaceLinks(String Url) throws InterruptedException, IOException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links)
					|| !waitForAndEnterText(Generic_Workspace_Locators.create_New_WorkSpace_Links, Url)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean downloadLinks() throws IOException, InterruptedException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Generic_Workspace_Locators.downloadLinksSuccessMessage)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean workspaceFiles(String files) throws IOException, InterruptedException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText)) {
				return false;
			}

			// Convert the file paths into a list
			List<String> pathList = Arrays.stream(files.split(",")).map(String::trim).collect(Collectors.toList());

			for (String file : pathList) {
				// Upload file
				driver.findElement(By.xpath(Generic_Workspace_Locators.fileupload))
						.sendKeys(System.getProperty("user.dir") + file);

				// Close success message popup if it appears
				if (!isDisplayed(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose)
						|| !clickIfVisible(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose)) {
					return false;
				}
			}
			return true;

		} catch (Exception e) {
			return false;
		}
	}

//	public void workspaceFiles(String files) throws IOException, InterruptedException, IOException {
//		try {
//			scrollingToElement(Generic_Workspace_Locators.fileuploadAccordionText);
//			clickWhenReady(Generic_Workspace_Locators.fileuploadAccordionText);
//			waitConditionImplicit();
//			List<String> pathList = new ArrayList<>();
//			String[] paths = files.split(",");
//			for (String path : paths) {
//				pathList.add(path.trim());
//			}
//			for (String file : pathList) {
//				driver.findElement(By.xpath(Generic_Workspace_Locators.fileupload))
//						.sendKeys(System.getProperty("user.dir") + file);
//				clickWhenReady(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
//			}
//			loggerInfo("File upload is successfull !!!!!!");
//		} catch (Exception e) {
//			e.printStackTrace();
//
//		}
//	}

	public String workspaceFilesFailedMessage(String files) throws IOException, InterruptedException, IOException {
		String statusWorkspace = "";
		try {
			scrollingToElement(Generic_Workspace_Locators.fileuploadAccordionText);
			clickWhenReady(Generic_Workspace_Locators.fileuploadAccordionText);
			waitConditionImplicit();
			driver.findElement(By.xpath(Generic_Workspace_Locators.fileupload)).sendKeys(files);
			waitForElementVisible(Generic_Workspace_Locators.fileuploadedfailedMessagePopUp);
			loggerInfo("Failed Message popup is displayed for invalid files");
			statusWorkspace = actionMoveToElement(Generic_Workspace_Locators.fileuploadedfailedMessagePopUp);
			clickWhenReady(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return statusWorkspace;
	}

	public boolean workspaceTextInput(String TextInput) throws IOException, InterruptedException, IOException {
		try {
			waitForElementVisible(Generic_Workspace_Locators.inputTextAccordionClick);
			scrollingToElement(Generic_Workspace_Locators.inputTextAccordionClick);
			clickWhenReady(Generic_Workspace_Locators.inputTextAccordionClick);
			clickWhenReady(Generic_Workspace_Locators.inputTextfield);
			sendKeys(Generic_Workspace_Locators.inputTextfield, TextInput);
			loggerInfo("Input text entered is successfull !!!!!!");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//	protected void enterText(String locator, String text) {
//		waitForElementVisible(locator);
//		clickWhenReady(locator);
//		clearTextBoxInActions(locator);
//		driver.findElement(By.xpath(locator)).sendKeys(text);
//	}

	/**
	 * Enters text into a field if visible and clickable.
	 */
	public boolean enterText(String element, String text) {
		if (clickIfVisible(element)) {
			sendKeys(element, text);
			return true;
		}
		return false;
	}

	/**
	 * Waits for an element to be visible and returns its visibility status.
	 */
	public boolean checkVisibility(String element) {
		waitForElementVisible(element);
		return isDisplayed(element);
	}

	public boolean checkVisibility(WebElement element) {
		waitForElementVisible(element);
		return isDisplayed(element);
	}

	/**
	 * /** Clicks an element if it's visible, with retry logic for handling stale
	 * element exceptions.
	 */
	public boolean clickIfVisible(String element) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				if (checkVisibility(element)) {
					clickWhenReady(element);
					return true; // Click successful
				} else {
					return false; // Element is not visible
				}
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Stale element detected, retrying...");
			} catch (NoSuchElementException e) {
				System.err.println("Element not found: " + element);
				return false; // Exit early if element does not exist
			} catch (TimeoutException e) {
				System.err.println("Timeout: Element not clickable: " + element);
				return false; // Exit if timeout occurs
			} catch (Exception e) {
				System.err.println("Unexpected error while clicking element: " + element + " | " + e.getMessage());
				return false; // Exit for any other unexpected error
			}

			// Wait before retrying
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Thread interrupted while retrying clickIfVisible for element: " + element);
				return false;
			}
		}

		System.err.println("Failed to click element after multiple retries: " + element);
		return false;
	}

	public boolean clickIfVisible(WebElement element) {
		int retryCount = 3;

		for (int i = 0; i < retryCount; i++) {
			try {
				if (checkVisibility(element)) {
					clickWhenReady(element);
					return true; // Click successful
				} else {
					return false; // Element is not visible
				}
			} catch (StaleElementReferenceException e) {
				System.out.println("Attempt " + (i + 1) + ": Stale element detected, retrying...");
			} catch (NoSuchElementException e) {
				System.err.println("Element not found: " + element);
				return false; // Exit early if element does not exist
			} catch (TimeoutException e) {
				System.err.println("Timeout: Element not clickable: " + element);
				return false; // Exit if timeout occurs
			} catch (Exception e) {
				System.err.println("Unexpected error while clicking element: " + element + " | " + e.getMessage());
				return false; // Exit for any other unexpected error
			}

			// Wait before retrying
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Thread interrupted while retrying clickIfVisible for element: " + element);
				return false;
			}
		}

		System.err.println("Failed to click element after multiple retries: " + element);
		return false;
	}

	/**
	 * Moves to an element and validates its tooltip text.
	 */
	public boolean validateTooltip(String element, String expectedTooltip) {
		waitForElementVisible(element);
		return actionMoveToElement(element).contains(expectedTooltip);
	}

	protected void verifyAndClick(String locator) {
		waitForElementVisible(locator);
		clickWhenReady(locator);
	}

	/**
	 * Helper method to generate utterances.
	 * 
	 * @throws IOException
	 */
	public boolean utterancesGenerationMethod() throws InterruptedException, IOException {
		waitConditionImplicit();
		waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
		clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

		waitConditionImplicit();
		waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);

		if (!isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)) {
			return false;
		}

		loggerInfo("Intent Generated Utterance Text is displayed!");

		if (isUtteranceGenerated()) {
			loggerInfo("Intent Generated Utterance is displayed successfully!");
			return true;
		}

		return false;
	}

	/**
	 * Helper method to generate utterances.
	 * 
	 * @throws IOException
	 */
	public boolean utterancesReGenerationMethod() throws InterruptedException, IOException {
		waitConditionImplicit();
		waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceButton);
		clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceButton);

		waitConditionImplicit();
		waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);

		if (!isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)) {
			return false;
		}

		loggerInfo("Intent Generated Utterance Text is displayed!");

		if (isUtteranceGenerated()) {
			loggerInfo("Intent Generated Utterance is displayed successfully!");
			return true;
		}

		return false;
	}

	public boolean utterancesGenerationMethods() throws IOException, InterruptedException {
		try {
			// Click the Generate Utterance button
			waitConditionImplicit();
			waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
			clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

			waitConditionImplicit();
			waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);

			if (!isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)) {
				loggerInfo("Failed: Intent Generated Utterance Text is not displayed!");
				return false;
			}

			loggerInfo("Intent Generated Utterance Text is displayed!");

			try {
				// Check if utterances are generated successfully
				if (isUtteranceGenerated()) {
					loggerInfo("Intent Generated Utterance is displayed successfully!");
					return true;
				}

				loggerInfo("Generated utterances count is not 10. Trying regeneration...");

				// Click to regenerate utterances
				waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceButton);
				clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceButton);

				if (isUtteranceGenerated()) {
					loggerInfo("Regenerated Intent Utterance is displayed successfully!");
					return true;
				} else {
					loggerInfo("Failed: Regeneration did not produce 10 utterances.");
				}

			} catch (Exception e) {
				loggerInfo("Exception occurred during utterance generation: " + e.getMessage());
				loggerInfo("Retrying intent utterance generation...");

				// Retry one last time
				waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
				clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

				if (isUtteranceGenerated()) {
					loggerInfo("Retry successful! Intent Generated Utterance is displayed.");
					return true;
				} else {
					loggerInfo("Final attempt failed: Utterance count is still incorrect.");
				}
			}
		} catch (Exception e) {
			// Check if utterances are generated successfully
			if (isUtteranceGenerated()) {
				loggerInfo("Intent Generated Utterance is displayed successfully!");
				return true;
			}

			loggerInfo("Generated utterances count is not 10. Trying regeneration...");

			// Click to regenerate utterances
			waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceButton);
			clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceButton);

			if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
					"Should manually added utterance be removed for the updated Intent description?"))) {
				waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
				clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
			}

			waitForElementVisible(
					getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Generating utterances powered by AI."));

			waitForElementInvisible(
					getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Generating utterances powered by AI."));

			if (isUtteranceGenerated()) {
				loggerInfo("Regenerated Intent Utterance is displayed successfully!");
				return true;
			} else {
				loggerInfo("Failed: Regeneration did not produce 10 utterances.");
			}
		}
		return false;
	}

	public boolean utterancesGenerationCommonMethod() throws IOException, InterruptedException {
		boolean status = false;
		try {
			// Click the Generate Utterance button
			waitConditionImplicit();
			waitForElementVisible(Create_Intent_Locators.utterancesCommonButton);
			if (getText(Create_Intent_Locators.utterancesCommonButton).contains("Generate Utterances")) {
				clickWhenReady(Create_Intent_Locators.utterancesCommonButton);
				try {
					if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							"Should manually added utterance be removed for the updated Intent description?"))) {
						waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
						clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
					}
				} catch (Exception e) {
					System.out.println("popup is not displayed");
				}
			} else if (getText(Create_Intent_Locators.utterancesCommonButton).contains("Regenerate")) {
				clickWhenReady(Create_Intent_Locators.utterancesCommonButton);
				try {
					if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							"Should manually added utterance be removed for the updated Intent description?"))) {
						waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
						clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
					}
				} catch (Exception e) {
					System.out.println("popup is not displayed");
				}
			}

			waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);
			if (!isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)) {
				loggerInfo("Failed: Intent Generated Utterance Text is not displayed!");
				return false;
			}
			loggerInfo("Intent Generated Utterance Text is displayed!");

			// Check if utterances are generated successfully
			if (isUtteranceGenerated()) {
				loggerInfo("Intent Generated Utterance is displayed successfully!");
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	/**
	 * Utility method to check if 10 utterances are successfully generated.
	 */
	private boolean isUtteranceGenerated() {
		return driver.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance)).size() == 10;
	}

	protected void selectAIAdminMenu() {
		clickWhenReady(Generic_Workspace_Locators.unified_Project_AI_Admin);
	}

	protected void searchWorkspace(String workspaceName) {
		waitForElementVisible(Generic_Workspace_Locators.workspaceSearch);
		sendKeys(Generic_Workspace_Locators.workspaceSearch, workspaceName);
		clickWhenReady(Generic_Workspace_Locators.searchedWorkspace);
	}

	protected boolean searchWorkspaceWithoutClick(String workspaceName) {
		try {
			// Wait for the search field to be visible and enter the workspace name
			waitForElementVisible(Generic_Workspace_Locators.workspaceSearch);
			sendKeys(Generic_Workspace_Locators.workspaceSearch, workspaceName);
			// Wait for the search results to appear (assuming there is a search result
			// container)
			boolean resultsVisible = isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, workspaceName));
			if (resultsVisible) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
	}

	public static String getDynamicXPath(String locator, String title) {
		return String.format(locator, title);
	}

	public static String getDynamicXPath(String locator, String value1, String value2) {
		return String.format(locator, value1, value2);
	}

	public String workspaceStatus() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		waitConditionImplicit();
		try {
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				statusWorkspace = "Ready";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusWorkspace;
	}

	public boolean workspaceStatuswithoutClickingSaveAndTrain() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		waitConditionImplicit();
		try {
			if (isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
				return false;
			}
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				isDisplayed(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (!statusWorkspace.contentEquals("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void navigateToIntentsTab() {
		waitForElementVisible(tabSelection("Intents"));
		clickWhenReady(tabSelection("Intents"));
	}

	public boolean enterIntentDetails(String intentName, String intentDescription) {
		try {
			// Wait for and enter the intent name
			waitForElementVisible(Create_Intent_Locators.intentNameField);
			clickWhenReady(Create_Intent_Locators.intentNameField);
			clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
			sendKeys(Create_Intent_Locators.intentNameField, intentName);

			// Wait for and enter the intent description
			waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
			clickWhenReady(Create_Intent_Locators.intentDescriptionField);
			clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
			sendKeys(Create_Intent_Locators.intentDescriptionField, intentDescription);
			return true;

		} catch (Exception e) {
			System.err.println("Error in enterIntentDetails: " + e.getMessage());
		}
		return false;
	}

	public boolean waitForAndEnterText(String locator, String text) {
		if (waitForElementvisible(locator)) { // Wait until the element is visible
			clearTextBoxInActions(locator);
			actionEnter(locator, text); // Enter the specified text
			return true; // Return true if successful
		}
		return false; // Return false if element is not found
	}

	public boolean waitForAndSendText(String locator, String text) {
		if (waitForElementvisible(locator)) { // Wait until the element is visible
			clearTextBoxInActions(locator);
			sendKeys(locator, text); // Enter the specified text
			return true; // Return true if successful
		}
		return false; // Return false if element is not found
	}

	public boolean teachFileUpload(String locator, String catalog) throws IOException, InterruptedException {
		try {
			driver.findElement(By.xpath(locator)).sendKeys(catalog);
			return true; // Return true if upload is successful
		} catch (Exception e) {
			return false; // Return false if any exception occurs
		}
	}

	public List<String> csvReader(String fileName) throws FileNotFoundException, IOException, CsvException {
		String csvFilePath = System.getProperty("user.dir") + "/Downloads/" + fileName;
		List<String> columnData;
		try (CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
			List<String[]> data = reader.readAll();
			int columnIndex = 2;
			columnData = data.stream().map(row -> row.length > columnIndex ? row[columnIndex] : null)
					.collect(java.util.stream.Collectors.toList());

			columnData.remove(0);
		}
		return columnData;
	}

	public boolean removeTheFileFromPath(String fileNames) {
		File path = new File(System.getProperty("user.dir") + "/Downloads/");
		File[] files = path.listFiles();
		for (File file : files) {
			if (file.getName().equalsIgnoreCase(fileNames)) {
				System.out.println("Deleted filename :" + file.getName());
				file.delete();
				return true;
			}
		}
		return false;
	}

	public boolean enterEntityDetails(String entitiesName, String entitiesDescription, String intentToBeSelected) {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesButton);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesButton);

		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesName);
		sendKeys(Create_Entities_Locators.workspaceEntitiesName, entitiesName);

		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesDescription);
		sendKeys(Create_Entities_Locators.workspaceEntitiesDescription, entitiesDescription);

		selectEntityType(intentToBeSelected);
		return true;
	}

	public boolean selectEntityType(String intentToBeSelected) {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesTypeDropDown);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesTypeDropDown);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesTypeDropDownIntentRelated);

		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated);

		waitForElementVisible(MappedIntentValue(intentToBeSelected));
		MappedIntentValue(intentToBeSelected).click();
		return true;
	}

	public WebElement MappedIntentValue(String values) {
		WebElement We;
		try {
			We = driver.findElement(By.xpath("//li[contains(text(),'" + values + "')]"));
		} catch (ElementClickInterceptedException e) {
			We = driver.findElement(By.xpath("(//li[contains(text(),'" + values + "')])[2]"));
		}
		return We;
	}

	public String workspaceStatusMethodSuccessMessage() {
		String statusWorkspace = "";
		int maxRetries = 30; // Maximum number of retries
		int retryCount = 0;
		int pollingIntervalInSeconds = 2;

		try {
			// Click save and train button
			if (!clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
				throw new RuntimeException("Failed to click Save and Train button");
			}

			// Handle toast message
			if (waitForElementvisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message)) {
				clickWhenReady(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon);
			}

			// Wait and check workspace status
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);

			// Poll until status is no longer "In Progress" or max retries reached
			while (statusWorkspace.equalsIgnoreCase("In Progress") && retryCount < maxRetries) {
				System.out.println("Workspace status check attempt " + (retryCount + 1) + ": " + statusWorkspace);
				Thread.sleep(pollingIntervalInSeconds * 1000);

				if (!waitForElementvisible(Generic_Workspace_Locators.workspace_Status)) {
					throw new RuntimeException("Workspace status element not visible");
				}

				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				retryCount++;
			}

			// Check final status
			if (statusWorkspace.equalsIgnoreCase("Ready")) {
				System.out.println("Workspace is ready! Status: " + statusWorkspace);
			} else if (retryCount >= maxRetries) {
				System.out.println(
						"Timeout reached while waiting for workspace to be ready. Current status: " + statusWorkspace);
			} else {
				System.out.println("Unexpected workspace status: " + statusWorkspace);
			}

		} catch (InterruptedException e) {
			System.err.println("Thread interrupted while waiting for workspace status: " + e.getMessage());
			Thread.currentThread().interrupt(); // Restore interrupted status
		} catch (Exception e) {
			System.err.println("Error while checking workspace status: " + e.getMessage());
			throw new RuntimeException("Failed to get workspace status", e);
		}

		return statusWorkspace;
	}

	public String workspaceStatusFailedMethod() {
		String statusWorkspace = "";
		int maxRetries = 30; // Maximum number of retries
		int retryCount = 0;
		int pollingIntervalInSeconds = 2;

		try {
			if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					&& isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					&& clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)) {
				try {
					if (isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
							&& clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)) {
						waitConditionImplicit();
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			// Wait and check workspace status
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);

			// Poll until status is no longer "In Progress" or max retries reached
			while (statusWorkspace.equalsIgnoreCase("In Progress") && retryCount < maxRetries) {
				System.out.println("Workspace status check attempt " + (retryCount + 1) + ": " + statusWorkspace);
				Thread.sleep(pollingIntervalInSeconds * 1000);

				if (!waitForElementvisible(Generic_Workspace_Locators.workspace_Status)) {
					throw new RuntimeException("Workspace status element not visible");
				}

				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				retryCount++;
			}

			// Check final status
			if (statusWorkspace.equalsIgnoreCase("Failed")) {
				System.out.println("Workspace status is Failed!");
				return "Failed";
			} else if (retryCount >= maxRetries) {
				System.out.println(
						"Timeout reached while waiting for workspace status. Current status: " + statusWorkspace);
			} else {
				System.out.println("Unexpected workspace status: " + statusWorkspace);
			}

		} catch (InterruptedException e) {
			System.err.println("Thread interrupted while waiting for workspace status: " + e.getMessage());
			Thread.currentThread().interrupt(); // Restore interrupted status
		} catch (Exception e) {
			System.err.println("Error while checking workspace status: " + e.getMessage());
			throw new RuntimeException("Failed to get workspace status", e);
		}

		return statusWorkspace;
	}

	public void workspaceStatusMethodAfterSaveTrainButtonClicked()
			throws InterruptedException, IOException, IOException {
		try {
			String statusWorkspace = "";
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			loggerInfo("Inprogress status is displayed !!!!!!!");
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				loggerInfo("Ready status is displayed !!!!!!!");
				waitConditionImplicit();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	public void workspaceStatusMethodWithOutSaveTrain() throws InterruptedException, IOException, IOException {
		try {
			String statusWorkspace = "";
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			loggerInfo("Inprogress status is displayed !!!!!!!");
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				loggerInfo("Ready status is displayed !!!!!!!");
				waitConditionImplicit();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

//	public boolean utterancesGenerationMethod() throws IOException, InterruptedException, IOException {
//		boolean status = false;
//		try {
//			waitConditionImplicit();
//			clickWhenReady(Generic_Workspace_Locators.intentGenerateUtteranceButton);
//			waitConditionImplicit();
//			waitForElementVisible(Generic_Workspace_Locators.intentGeneratedUtteranceText);
//			if (driver.findElement(By.xpath(Generic_Workspace_Locators.intentGeneratedUtteranceText)).isDisplayed()) {
//				loggerInfo("intent Generated Utterance Text is displayed !!!!!!!");
//				waitConditionImplicit();
//				try {
//					waitForAllElementsPresent(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance));
//					if (driver.findElements(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance))
//							.size() == 10) {
//						loggerInfo("intent Generated Utterance is displayed !!!!!!!");
//						status = true;
//					} else {
//						clickWhenReady(Generic_Workspace_Locators.intentRegeneratedUtteranceButton);
//						waitForAllElementsPresent(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance));
//						if (driver.findElements(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance))
//								.size() == 10) {
//							loggerInfo("intent Generated Utterance is displayed !!!!!!!");
//							status = true;
//						}
//					}
//				} catch (Exception e) {
//					clickWhenReady(Generic_Workspace_Locators.intentGenerateUtteranceButton);
//					loggerInfo("intent Generated Utterance button is clicked !!!!!!!");
//					waitConditionImplicit();
//					waitForAllElementsPresent(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance));
//					if (driver.findElements(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance))
//							.size() == 10) {
//						loggerInfo("intent Generated Utterance is displayed !!!!!!!");
//						status = true;
//					} else {
//						clickWhenReady(Generic_Workspace_Locators.intentRegeneratedUtteranceButton);
//						waitForAllElementsPresent(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance));
//						if (driver.findElements(By.xpath(Generic_Workspace_Locators.intentGeneratedUtterance))
//								.size() == 10) {
//							loggerInfo("intent Generated Utterance is displayed !!!!!!!");
//							status = true;
//						}
//					}
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//
//			status = false;
//		}
//		return status;
//	}

	public String workspaceStatusMethodWithSkipButton() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		try {
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			statusWorkspace = getText(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
			loggerInfo("workspace Intent Success Message prompt Text Skip Button is displayed !!!!!!!");
			clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			loggerInfo("Inprogress status is displayed !!!!!!!");
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				loggerInfo("Ready status is displayed !!!!!!!");
				waitConditionImplicit();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return statusWorkspace;
	}

	public String workspaceStatusMethodForUpdateWithSkipButton() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		try {
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.intentUpdatedSuccessMessagePromptText);
			statusWorkspace = getText(Generic_Workspace_Locators.intentUpdatedSuccessMessagePromptText);
			waitForElementVisible(Generic_Workspace_Locators.intentUpdatedSuccessMessagePromptText);
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
			loggerInfo("workspace Intent Success Message prompt Text Skip Button is displayed !!!!!!!");
			clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			loggerInfo("Inprogress status is displayed !!!!!!!");
			while (statusWorkspace.contentEquals("In Progress")) {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (statusWorkspace.contentEquals("Ready")) {
				loggerInfo("Ready status is displayed !!!!!!!");
				waitConditionImplicit();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return statusWorkspace;
	}

	public void workspaceStatusMethodWithCreateEntityButton() throws InterruptedException, IOException, IOException {
		try {
			String statusWorkspace = "";
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			statusWorkspace = getText(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
			waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton);
			loggerInfo("workspace Intent Success Message prompt Text Create entity Button is displayed !!!!!!!");
			clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton);
			waitConditionImplicit();
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	public WebElement containsValues(String val) {
		WebElement We = driver.findElement(By.xpath("//*[contains(text(),'" + val + "')]"));
		return We;
	}

	public boolean createContentTag(int i) throws IOException, InterruptedException {
		try {
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
							.contains("Content tag created successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			loggerInfo("Error while creating Content Tag: " + e.getMessage());
		}
		return false;
	}

	public String date_Format_Changer(String inputDate) throws java.text.ParseException, ParseException {
		String formattedDate = "";
		SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy");
		SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");

		Date date = (Date) inputFormat.parse(inputDate);
		formattedDate = outputFormat.format(date);
		return formattedDate;
	}

	public void javaExecutorClick(WebElement We) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", We);
		We.click();
	}

	public String constructXpath(String text1, String text2) {
		return String.format("//*[contains(text(),'%s')]/parent::td/parent::tr/td[5]/span[contains(text(),'%s')]",
				text1, text2);
	}

	public boolean workspaceFieldNameChange(String WorkspaceName) throws IOException, InterruptedException {
		try {
			if (isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					&& clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					&& waitForAndSendText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					&& isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessage)
					&& isDisplayed(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)
					&& clickIfVisible(Generic_Workspace_Locators.workspaceNameChangeSuccessMessageToastClose)) {
				Thread.sleep(500);
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void projectToChange(String Project) throws InterruptedException, IOException {
		changingProject(ConfigManager.getInstance().getProperty(Project));
		navigateToBotStudioAiAdmin();
	}

	public static List<String> readCSV(String file) {
		String csvFilePath = System.getProperty("user.dir") + "/Downloads/" + file;
		String line;
		String delimiter = ","; // CSV delimiter
		List<String> columnData = null;

		try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
			// Read the header line
			if ((line = br.readLine()) != null) {
				System.out.println("Header: " + line);
			}
			// Read the rest of the lines
			while ((line = br.readLine()) != null) {
				String[] values = line.split(delimiter);
				columnData = new ArrayList<>(Arrays.asList(values));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return columnData;
	}

	public String TimeZoneConverter(String input) {
		String output = "";
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy, h:mm a");
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy, h:mm a z");
		try {
			String inputTime = input;
			LocalDateTime dateTime = LocalDateTime.parse(inputTime, inputFormatter);
			ZonedDateTime kolkataTime = dateTime.atZone(ZoneId.of("Asia/Kolkata"));
			ZonedDateTime gmtPlus12Time = kolkataTime.withZoneSameInstant(ZoneId.of("Etc/GMT+12"));
			output = gmtPlus12Time.format(outputFormatter);
		} catch (Exception e) {
			System.out.println("Error converting time: " + e.getMessage());
		}
		return output;
	}

	public boolean clickOnESC() {
		try {
			Actions actions = new Actions(driver);
			actions.sendKeys(Keys.ESCAPE).perform();
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public void enterLargeText(WebDriver driver, String elementId) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement textarea = driver.findElement(By.xpath(elementId));

		String chunk = "word ".repeat(200); // Smaller chunk
		for (int i = 0; i < 500; i++) { // Adjust iterations to reach ~100,000 words
			js.executeScript(
					"arguments[0].setRangeText(arguments[1], arguments[0].selectionStart, arguments[0].selectionEnd, 'end');"
							+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
					textarea, chunk);
			Thread.sleep(50); // Let DOM keep up
		}
	}

	public void enterLargeTextwithIteration(WebDriver driver, String elementId, int Iteration)
			throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement textarea = driver.findElement(By.xpath(elementId));

		String chunk = "word ".repeat(200); // Smaller chunk
		for (int i = 0; i < Iteration; i++) { // Adjust iterations to reach ~100,000 words
			js.executeScript(
					"arguments[0].setRangeText(arguments[1], arguments[0].selectionStart, arguments[0].selectionEnd, 'end');"
							+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
					textarea, chunk);
			Thread.sleep(50); // Let DOM keep up
		}
	}

	public boolean takeScreenshot(String testName) {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);

			String screenshotDir = System.getProperty("user.dir") + "/test-output/screenshots/";
			File dir = new File(screenshotDir);
			if (!dir.exists()) {
				dir.mkdirs(); // Create directory if it doesn't exist
			}

			String fileName = testName + "_" + System.currentTimeMillis() + ".png";
			String fullPath = screenshotDir + fileName;

			File dest = new File(fullPath);
			FileUtils.copyFile(src, dest);
			System.out.println("✅ Screenshot saved: " + fullPath);
			return true;
		} catch (Exception e) {
			System.err.println("❌ Screenshot capture failed: " + e.getMessage());
			return false;
		}
	}

}