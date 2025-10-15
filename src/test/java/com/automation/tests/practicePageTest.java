package com.automation.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;
import java.io.IOException;
import java.lang.reflect.Method;
import com.automation.pages.GenericWorkspacePage;
import com.automation.utils.TestLogger;
import com.opencsv.exceptions.CsvException;
import com.automation.utils.ScreenshotUtil;

public class practicePageTest extends BaseTest {

	private GenericWorkspacePage genericWorkspace;

	@BeforeMethod
	public void setUp(Method method) {
		TestLogger.testStart(method.getName());
		genericWorkspace = new GenericWorkspacePage(driver);
		softAssert = new SoftAssert();
	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE || softAssert != null) { // Check for soft assertion failures
			ScreenshotUtil.captureScreenshotOnFailure(driver, result.getName());
			TestLogger.error("Test failed: " + result.getName(), result.getThrowable());
		}
		TestLogger.testEnd(result.getName(), result.getStatus() == ITestResult.SUCCESS ? "PASSED" : "FAILED");
	}

	@Test(groups = { "Sanity", "Regression" }, priority = 1, description = "TC_MW_1")
	public void test_TC_MW_1(ITestContext context) throws InterruptedException, IOException {
		test = extent.createTest("TC_MW_158 >> To verify user able to view the Success message on Save&Train");
		verifyAssertion(genericWorkspace.To_verify_user_able_to_view_the_Linked_List(), "TC_MW_1",
				"To verify user able to view the Success message on Save&Train", context, test, softAssert);
		softAssert.assertAll();
	}
}