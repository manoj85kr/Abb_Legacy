package com.automation.pages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.config.ConfigManager;
import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Teach_Screen_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class TeachScreenPage extends BasePage {
	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public TeachScreenPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public boolean navigateToTab(String tabName) {
		if (!isDisplayed(tabSelection(tabName)) || !clickIfVisible(tabSelection(tabName))) {
			return false;
		}
		return true;
	}

	private void uploadFile(String locator, String filePath) {
		// waitForElementVisible(locator);
		driver.findElement(By.xpath(locator)).sendKeys(filePath);
		// loggerInfo("File uploaded: " + filePath);
	}

	private void clickAndWait(String locator, String buttonName) {
		waitForElementVisible(locator);
		clickWhenReady(locator);
		// loggerInfo("Clicked on " + buttonName + " button.");
	}

	private void handleSuccessPopup(String modalLocator, String continueButtonLocator) {
		waitForElementVisible(modalLocator);
		clickAndWait(continueButtonLocator, "Success Modal Continue");
	}

	private void performWorkspaceOperations(String workspaceName) throws InterruptedException, IOException {
		try {
			ContentTabNavigation("GupShup");
		} catch (IOException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			workspaceLinks(Console_8_0_Config.url);
		} catch (InterruptedException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			// loggerError("Workspace is not ready after adding links.");
			return;
		}

		ContentTabNavigationEditContent("Files");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		loggerInfo("Files uploaded successfully.");

		if (!workspaceStatusMethod().contains("Ready")) {
			// loggerError("Workspace is not ready after file upload.");
			return;
		}

		ContentTabNavigationEditContent("TextInput");
		workspaceTextInput(Console_8_0_Config.text);
		loggerInfo("Text input added successfully.");

		if (!workspaceStatusMethod().contains("Ready")) {
			// loggerError("Workspace is not ready after text input.");
			return;
		}

		selectAIAdminMenu();
		searchWorkspace(workspaceName);
	}

	public boolean verifyUserCanAddNonFAQUtterancesWithLimit200() {
		String homeDir = System.getProperty("user.home");
		String basePath = homeDir + "/Documents/Unified_Console_AI_Admin/src/test/resources/files/Import_Export_Files/";
		String teachFile, workspaceName, successMessage;
		boolean status = false;
		try {

			loggerInfo("Starting category creation and content addition test...");

			workspaceCreation("TS_200");
			ContentTabNavigation("GupShup");
			workspaceLinks(Console_8_0_Config.url);
			loggerInfo("Workspace links added successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("Files");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			loggerInfo("Files uploaded successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("TextInput");
			workspaceTextInput(Console_8_0_Config.text);
			loggerInfo("Text input added successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			navigateToTab("Settings");

			uploadFile(Generic_Workspace_Locators.importExportFileUpload,
					ConfigManager.getInstance().getProperty("Intent_Entities_FileToUpload_Valid"));
			clickAndWait(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train, "Save & Train");

			handleSuccessPopup(Generic_Workspace_Locators.importExportFileUploadSuccessModal,
					Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton);

			navigateToTab("Teach");

			teachFile = ConfigManager.getInstance().getProperty("TeachScreenFileToUpload200");

			uploadFile(Teach_Screen_Locators.teachFileUploadFile, teachFile);
			loggerInfo("Teach file uploaded: " + teachFile);

			successMessage = getText(Teach_Screen_Locators.fileUploadSucessMessage);
			if (successMessage != null && successMessage.startsWith("200")) {
				loggerInfo("Upload successful with 200 utterances.");
				status = true;
			} else {
			}
			clickAndWait(Teach_Screen_Locators.fileUploadSucessPromptContinueButton, "Continue");

			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean verifyUserCanAddNonFAQUtterancesWithLimit200ForCommerce() {
		boolean status = false;
		String teachFile = "";
		String successMessage = "";
		try {

			workspaceCommerceCreation("TS_Com_60");

			ContentTabNavigation("Catalog");
			catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue);

			if (!workspaceStatusMethodWithProceedOption().contains("Ready")) {
				return false;
			}


			ContentTabNavigationEditContent("Gupshup");
			workspaceLinks(Console_8_0_Config.Commerceurl);
			maxDepthOfScraping("Unlimited depth");
			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("Files");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			loggerInfo("Files uploaded successfully.");
			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("TextInput");
			workspaceTextInput(Console_8_0_Config.text);
			loggerInfo("Text input added successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			navigateToTab("Settings");

			uploadFile(Generic_Workspace_Locators.importExportFileUpload,
					ConfigManager.getInstance().getProperty("Intent_Entities_FileToUpload_Valid"));
			clickAndWait(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train, "Save & Train");

			handleSuccessPopup(Generic_Workspace_Locators.importExportFileUploadSuccessModal,
					Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton);

			navigateToTab("Teach");

			teachFile = ConfigManager.getInstance().getProperty("TeachScreen_Mobile_Recharge_Emi_Food_Order");

			uploadFile(Teach_Screen_Locators.teachFileUploadFile, teachFile);
			loggerInfo("Teach file uploaded: " + teachFile);

			successMessage = getText(Teach_Screen_Locators.fileUploadSucessMessage);
			if (successMessage != null && successMessage.startsWith("60")) {
				loggerInfo("Upload successful with 60 utterances.");
				status = true;
			} else {
			}
			clickAndWait(Teach_Screen_Locators.fileUploadSucessPromptContinueButton, "Continue");

			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean To_verify_user_able_to_add_utterances_Commerce() {
		boolean status = false;
		try {

			workspaceCommerceCreation("TS_Manual_Com");

			ContentTabNavigation("Catalog");
			catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue);

			if (!workspaceStatusMethodWithProceedOption().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("ShopClues");
			workspaceLinks(Console_8_0_Config.Commerceurl);
			maxDepthOfScraping("Unlimited depth");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("Files");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			loggerInfo("Files uploaded successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			ContentTabNavigationEditContent("TextInput");
			workspaceTextInput(Console_8_0_Config.text);
			loggerInfo("Text input added successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			navigateToTab("Settings");

			uploadFile(Generic_Workspace_Locators.importExportFileUpload,
					ConfigManager.getInstance().getProperty("Intent_Entities_FileToUpload_Valid"));
			clickAndWait(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train, "Save & Train");

			handleSuccessPopup(Generic_Workspace_Locators.importExportFileUploadSuccessModal,
					Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton);

			navigateToTab("Teach");

			waitForElementVisible(Teach_Screen_Locators.addYourOwnUtterances);

			// Add Utterance
			clickWhenReady(Teach_Screen_Locators.addYourOwnUtterances);
			String utteranceText = "Calculate the EMI for a home loan of Rs 1000000, with tenure of 20 years and interest rate of 9%.";
			sendKeys(Teach_Screen_Locators.addYourOwnUtterances, utteranceText);
			clickWhenReady(Teach_Screen_Locators.addYourOwnUtterancesAddBtn);

			// Validate success message
			waitForElementVisible(Teach_Screen_Locators.successMessageOnAddYourOwnUtterances);
			if (isDisplayed(Teach_Screen_Locators.successMessageOnAddYourOwnUtterances)) {
				waitForElementVisible(Teach_Screen_Locators.searchFieldTextField);
				waitConditionImplicit();
				sendKeys(Teach_Screen_Locators.searchFieldTextField, "Calculate the EMI for a home loan");
				waitConditionImplicit();

				// Verify if the utterance is added
				for (WebElement element : driver
						.findElements(By.xpath(Teach_Screen_Locators.ListElementSearchUtterances))) {
					waitConditionImplicit();
					if (element.getText().contains(utteranceText)) {
						status = true;
						break;
					}
				}
			}

			// Clear search field and close
			driver.findElement(By.xpath(Teach_Screen_Locators.searchFieldTextField)).clear();
			waitForElementVisible(Teach_Screen_Locators.searchUtterancesCrossButton);
			clickWhenReady(Teach_Screen_Locators.searchUtterancesCrossButton);

		} catch (Exception e) {
			System.err.println("Error occurred while adding utterances: " + e.getMessage());
			e.printStackTrace();
		}

		return status;
	}

	public boolean To_verify_user_able_to_add_utterances() {
		String homeDir = System.getProperty("user.home");
		String filePath = homeDir + "/Documents/Unified_Console_AI_Admin/src/test/resources/files/";
		boolean status = false;

		try {
			workspaceCreation("TS_Manual_" + getTodayDate());
			// workspaceCreation();
			waitConditionImplicit();
			waitForElementVisible(tabSelection("Settings"));
			clickWhenReady(tabSelection("Settings"));
			waitConditionImplicit();

			// Upload Intent Entities file
			driver.findElement(By.xpath(Generic_Workspace_Locators.importExportFileUpload))
					.sendKeys(ConfigManager.getInstance().getProperty("Intent_Entities_FileToUpload_Valid"));
			waitConditionImplicit();

			// Save and Train Workspace
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();

			// Confirm file upload success
			waitForElementVisible(Generic_Workspace_Locators.importExportFileUploadSuccessModal);
			waitForElementVisible(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton);
			clickWhenReady(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton);

			// Navigate to Teach tab
			waitForElementVisible(tabSelection("Teach"));
			clickWhenReady(tabSelection("Teach"));
			waitForElementVisible(Teach_Screen_Locators.addYourOwnUtterances);

			// Add Utterance
			clickWhenReady(Teach_Screen_Locators.addYourOwnUtterances);
			String utteranceText = "Calculate the EMI for a home loan of Rs 1000000, with tenure of 20 years and interest rate of 9%.";
			sendKeys(Teach_Screen_Locators.addYourOwnUtterances, utteranceText);
			clickWhenReady(Teach_Screen_Locators.addYourOwnUtterancesAddBtn);

			// Validate success message
			waitForElementVisible(Teach_Screen_Locators.successMessageOnAddYourOwnUtterances);
			if (isDisplayed(Teach_Screen_Locators.successMessageOnAddYourOwnUtterances)) {
				waitForElementVisible(Teach_Screen_Locators.searchFieldTextField);
				waitConditionImplicit();
				sendKeys(Teach_Screen_Locators.searchFieldTextField, "Calculate the EMI for a home loan");
				waitConditionImplicit();

				// Verify if the utterance is added
				for (WebElement element : driver
						.findElements(By.xpath(Teach_Screen_Locators.ListElementSearchUtterances))) {
					waitConditionImplicit();
					if (element.getText().contains(utteranceText)) {
						status = true;
						break;
					}
				}
			}

			// Clear search field and close
			driver.findElement(By.xpath(Teach_Screen_Locators.searchFieldTextField)).clear();
			waitForElementVisible(Teach_Screen_Locators.searchUtterancesCrossButton);
			clickWhenReady(Teach_Screen_Locators.searchUtterancesCrossButton);

		} catch (Exception e) {
			System.err.println("Error occurred while adding utterances: " + e.getMessage());
			e.printStackTrace();
		}

		return status;
	}
}
