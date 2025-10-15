package com.automation.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class WaitHelper {
	private WebDriver driver;
	private WebDriverWait wait;
	private FluentWait<WebDriver> fluentWait;
	private static final int DEFAULT_TIMEOUT = 30;
	private static final int POLLING_INTERVAL = 500;
	private static final Duration TIMEOUT = Duration.ofSeconds(DEFAULT_TIMEOUT);
	private static final Duration POLLING = Duration.ofMillis(POLLING_INTERVAL);

	public WaitHelper(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, TIMEOUT);
		this.fluentWait = new FluentWait<>(driver).withTimeout(TIMEOUT).pollingEvery(POLLING)
				.ignoring(NoSuchElementException.class).ignoring(StaleElementReferenceException.class);
	}
}