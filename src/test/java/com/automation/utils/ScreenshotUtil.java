package com.automation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    private static final String SCREENSHOT_DIR = "test-output/screenshots/";

    static {
        new File(SCREENSHOT_DIR).mkdirs();
    }

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = SCREENSHOT_DIR + screenshotName + "_" + timestamp + ".png";
            File destination = new File(fileName);
            FileUtils.copyFile(source, destination);
            TestLogger.info("Screenshot captured: " + fileName);
            return fileName;
        } catch (IOException e) {
            TestLogger.error("Failed to capture screenshot", e);
            return null;
        }
    }

    public static String captureScreenshotOnFailure(WebDriver driver, String testName) {
        return captureScreenshot(driver, testName + "_FAILURE");
    }

    public static String captureScreenshotOnStep(WebDriver driver, String stepName) {
        return captureScreenshot(driver, stepName);
    }
} 