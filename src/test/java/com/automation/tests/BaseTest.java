package com.automation.tests;

import com.automation.pages.BasePage;
import com.automation.pages.LoginPage;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.PropertyManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.CapabilityType;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
	protected WebDriver driver;
	public static ExtentReports extent;
	public ExtentTest test;
	protected PropertyManager prop;
	protected SoftAssert softAssert;
	protected BasePage bs;

	@BeforeSuite
	public void beforeSuite() {
		extent = ExtentReportManager.getInstance();
		prop = PropertyManager.getInstance();
	}

	@BeforeTest
	public void setup(ITestContext context) throws IOException, InterruptedException {
		String browser = prop.getProperty("browser");
		switch (browser.toLowerCase()) {
		case "chrome":
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("download.default_directory", System.getProperty("user.dir") + "/Downloads");
			prefs.put("download.prompt_for_download", false);
			prefs.put("download.directory_upgrade", true);
			prefs.put("safebrowsing.enabled", true);

			// *************** Non Headless Mode / Headless In Local Run*****************
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			// options.addArguments("--headless=new");
			options.addArguments("--disable-gpu");
			options.addArguments("--window-size=1920,1080");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			options.setExperimentalOption("prefs", prefs);
			// *************** End of Non Headless Mode *****************

//				// ****** ARM mode ******
//				ChromeOptions options = new ChromeOptions();
//				options.setBinary("/usr/bin/chromium");
//				options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--headless", "--window-size=2560,1440",
//						"--remote-debugging-port=9222", "--remote-debugging-address=0.0.0.0", "--disable-gpu",
//						"--disable-software-rasterizer", "--disable-dev-shm-usage", "--disable-gpu");
//				options.setExperimentalOption("prefs", prefs);
			// ****** End of ARM mode ******

//				// ****** AMD mode ******
//				ChromeOptions options = new ChromeOptions();
//				options.addArguments("--disable-gpu");
//				options.addArguments("--no-sandbox");
//				options.addArguments("--disable-dev-shm-usage");
//				options.addArguments("--headless");
//				options.addArguments(
//						"user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/87.0.4280.88 Safari/537.36");
//				options.addArguments("--window-size=1920,1080"); // Common desktop resolution
//				options.setExperimentalOption("prefs", prefs);
//				// ****** End of AMD mode ******
			driver = new ChromeDriver(options);
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;

		default:
			throw new RuntimeException("Unsupported browser: " + browser);
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.manage().window().maximize();
		driver.get(prop.getProperty("url"));
		context.setAttribute("driver", driver);

		bs = new BasePage(driver);
		LoginPage lgn = new LoginPage(driver);

		try {
			lgn.loginActivate(prop.getProperty("userName"), prop.getProperty("passWord"));
			boolean isCaptchaVisible = bs.isDisplayed("//span[@id='error-element-captcha']");
			int retryCount = 1;

			while (isCaptchaVisible && retryCount < 5) {
				System.out.println("Retrying login: " + (retryCount + 1));
				Thread.sleep(2000);
				lgn.loginActivate(prop.getProperty("userName"), prop.getProperty("passWord"));
				isCaptchaVisible = bs.isDisplayed("//span[@id='error-element-captcha']");
				retryCount++;
			}

			System.out.println(isCaptchaVisible ? "CAPTCHA detected." : "Logged in successfully without CAPTCHA.");
		} catch (Exception e) {
			System.err.println("Login failed or CAPTCHA blocked: " + e.getMessage());
		}

		if ("Prod".equalsIgnoreCase(prop.getProperty("Env"))) {
			lgn.selectOrganisation();
		}
		lgn.changingProject(prop.getProperty("TeachScreenEmptyProject"));
	}

	@BeforeClass
	public void initBasePage() {
		if (driver != null) {
			bs = new BasePage(driver);
		}
	}

	@AfterTest(alwaysRun = true)
	public void CloseDown() {
		try {
			if (driver != null) {
				new LoginPage(driver).logoutFunction();
				driver.quit();
			}
		} catch (Exception e) {
			System.err.println("Error during browser shutdown: " + e.getMessage());
		}
	}

	public void verifyAssertion(boolean status, String message, String testCaseID, ITestContext context,
			ExtentTest test, SoftAssert softAssert) {
		try {
			if (!status) {
				test.fail(testCaseID + " - " + message);
				captureScreenshotAndAttachToReport(context, test, testCaseID + " - " + message);
				softAssert.fail(message);
			} else {
				test.pass(testCaseID + " - " + message);
			}
		} catch (Exception e) {
			test.fail(testCaseID + " - " + message + " - Exception: " + e.getMessage());
			captureScreenshotAndAttachToReport(context, test, testCaseID + " - " + message + " - Exception");
			softAssert.fail(message);
		} finally {
			System.out.println("Completed test case: " + testCaseID);
			System.out.println("#---------------------------------------------#");
		}
	}

//		public void verifyAssertion(boolean status, String message, String testCaseID, ITestContext context,
//				ExtentTest test, SoftAssert softAssert) {
//			String testCase_ID = testMoScenario.getTestCaseId(message);
//			try {
//				if (!status) {
//					test.fail(testCaseID + " - " + message);
//					captureScreenshotAndAttachToReport(context, test, testCaseID + " - " + message);
//					softAssert.fail(message);
//					testMoScenario.updateTestCase(testCase_ID, "Fail");
//				} else {
//					test.pass(testCaseID + " - " + message);
//					testMoScenario.updateTestCase(testCase_ID, "Pass");
//				}
//			} catch (Exception e) {
//				test.fail(testCaseID + " - " + message + " - Exception: " + e.getMessage());
//				captureScreenshotAndAttachToReport(context, test, testCaseID + " - " + message + " - Exception");
//				softAssert.fail(message);
//				testMoScenario.updateTestCase(testCase_ID, "Fail");
//			} finally {
//				System.out.println("Completed test case: " + testCaseID);
//				System.out.println("#---------------------------------------------#");
//			}
//		}

	protected void captureScreenshotAndAttachToReport(ITestContext context, ExtentTest test, String failMessage) {
		try {
			WebDriver driver = (WebDriver) context.getAttribute("driver");
			if (driver == null) {
				System.err.println("WebDriver is null, screenshot not captured.");
				return;
			}
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String screenshotDir = System.getProperty("user.dir") + "/screenshots/";
			new File(screenshotDir).mkdirs();
			String path = screenshotDir + System.currentTimeMillis() + ".png";
			File dest = new File(path);
			FileUtils.copyFile(src, dest);

			if (dest.exists()) {
				test.fail(failMessage, MediaEntityBuilder.createScreenCaptureFromPath(dest.getAbsolutePath()).build());
			}
			System.out.println("Screenshot captured: " + path);
		} catch (IOException e) {
			System.err.println("Screenshot error: " + e.getMessage());
		}
	}

	@AfterSuite(alwaysRun = true)
	public void afterSuite() {
		if (extent != null) {
			extent.flush();
		}
	}
}