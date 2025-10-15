package com.automation.pages;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.UnTrain_Intent_Locators;
import com.automation.locators.UnTrain_Teach_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.automation.values.Console_Teach_Screen_Config_Values;
import com.aventstack.extentreports.ExtentTest;
import com.opencsv.exceptions.CsvException;

public class UntrainingTeachPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public UntrainingTeachPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public void navigateToIntentsTab() {
		waitForElementVisible(tabSelection("Intents"));
		clickWhenReady(tabSelection("Intents"));
	}

	public String chooseProject(String projectName) {
		return "//div[contains(text(),'" + projectName + "')]";
	}

	public boolean waitForAndEnterText(String locator, String text) {
		if (waitForElementvisible(locator)) { // Wait until the element is visible
			clearTextBoxInActions(locator);
			actionEnter(locator, text); // Enter the specified text
			return true; // Return true if successful
		}
		return false; // Return false if element is not found
	}

	public WebElement containsValues(String val) {
		WebElement We = driver.findElement(By.xpath("//*[contains(text(),'" + val + "')]"));
		return We;
	}

	public String workspaceSelector(String name) {
		return "//ul/li[@data-testid='workspace-option-" + name + "']";
	}

	public String contentTagSelector(String name) {
		return "//ul/li[@data-testid='category-option-" + name + "']";
	}

	protected void handleGeneratedUtterances(String utteranceToSplit) throws InterruptedException, IOException {
		try {
			if (driver.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance))
					.size() == 10) {
				for (String utterance : utteranceToSplit.split(";")) {
					enterText(Create_Intent_Locators.intentAddUtterance, utterance);
					verifyAndClick(Create_Intent_Locators.intentAddButton);
				}
				loggerInfo("Manual utterances added successfully!");
			}
		} catch (IOException e) {
			loggerInfo("Failed to generate utterances, retrying...");
			verifyAndClick(Create_Intent_Locators.intentGenerateUtteranceButton);
		}
	}

	public String workspaceStatusMethodWithSkipButton() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		String status = "";
		waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
		scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
		clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
		waitConditionImplicit();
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
			status = "Ready";
		}
		return status;
	}

	public void workspaceStatusMethodWithCreateEntityButton() throws InterruptedException, IOException, IOException {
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
	}

	public void entitiesExistMethod(String EntityName) throws IOException, InterruptedException, IOException {
		boolean status = false;
		waitForElementVisible(Create_Entities_Locators.entities_Tab_Intent_Related_Entities);
		scrollingToElement(Create_Entities_Locators.entities_Tab_Intent_Related_Entities);
		if (driver.findElement(By.xpath(Create_Entities_Locators.entities_Tab_Intent_Related_Entities))
				.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
			waitForElementVisible(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
			loggerInfo("intent_Expand_in_Intent_Related_Entities is displayed !!!!!!!");
			scrollingToElement(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
			if (driver.findElement(By.xpath(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities))
					.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
				waitForElementVisible(Create_Entities_Locators.entities_Intent_Related_Entities);
				scrollingToElement(Create_Entities_Locators.entities_Intent_Related_Entities);
				if (isDisplayed(Create_Entities_Locators.entities_Intent_Related_Entities)) {
					String txt = getText(Create_Entities_Locators.entities_Intent_Related_Entities);
					if (txt.equalsIgnoreCase(EntityName)) {
						loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
					}
				}
			} else if (driver.findElement(By.xpath(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities))
					.getAttribute("aria-expanded").equalsIgnoreCase("false")) {
				waitForElementVisible(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
				loggerInfo("intent_Expand_in_Intent_Related_Entities is displayed !!!!!!!");
				scrollingToElement(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
				clickWhenReady(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
				waitForElementVisible(Create_Entities_Locators.entities_Intent_Related_Entities);
				scrollingToElement(Create_Entities_Locators.entities_Intent_Related_Entities);
				if (isDisplayed(Create_Entities_Locators.entities_Intent_Related_Entities)) {
					loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
					String txt = getText(Create_Entities_Locators.entities_Intent_Related_Entities);
					if (txt.equalsIgnoreCase(EntityName)) {
						loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
					}
				}
			}
		} else if (driver.findElement(By.xpath(Create_Entities_Locators.entities_Tab_Intent_Related_Entities))
				.getAttribute("aria-expanded").equalsIgnoreCase("false")) {
			waitForElementVisible(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
			scrollingToElement(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
			if (driver.findElement(By.xpath(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities))
					.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
				waitForElementVisible(Create_Entities_Locators.entities_Intent_Related_Entities);
				loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
				scrollingToElement(Create_Entities_Locators.entities_Intent_Related_Entities);
				if (isDisplayed(Create_Entities_Locators.entities_Intent_Related_Entities)) {
					String txt = getText(Create_Entities_Locators.entities_Intent_Related_Entities);
					if (txt.equalsIgnoreCase(EntityName)) {
						loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
					}

				}
			} else if (driver.findElement(By.xpath(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities))
					.getAttribute("aria-expanded").equalsIgnoreCase("false")) {
				clickWhenReady(Create_Entities_Locators.intent_Expand_in_Intent_Related_Entities);
				loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
				waitForElementVisible(Create_Entities_Locators.entities_Intent_Related_Entities);
				scrollingToElement(Create_Entities_Locators.entities_Intent_Related_Entities);
				if (isDisplayed(Create_Entities_Locators.entities_Intent_Related_Entities)) {
					String txt = getText(Create_Entities_Locators.entities_Intent_Related_Entities);
					if (txt.equalsIgnoreCase(EntityName)) {
						loggerInfo("entities_Intent_Related_Entities is displayed !!!!!!!");
					}
				}
			}
		}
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

	public boolean addUtterances() {
		try {
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}
			int generatedUtterancesCount = driver
					.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance)).size();
			if (generatedUtterancesCount == 30) {
				return true;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	public boolean clickOnDeleteIconNextToTeachUtterances() {
		for (WebElement We : driver
				.findElements(By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachDeleteIcon))) {
			scrollingToElement(We);
			We.click();
		}
		return true;
	}

	public boolean clickOnDeleteIconNextToTeachUtterancesFor3rdUtterances() {
		int count = 0;
		for (WebElement We : driver
				.findElements(By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachDeleteIcon))) {
			scrollingToElement(We);
			We.click();
			count++;
			if (count >= 3) {
				break;
			}
		}
		return true;
	}

	public boolean clickOnUndoIconNextToTeachUtterances() {
		for (WebElement We : driver.findElements(By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachUndoIcon))) {
			scrollingToElement(We);
			We.click();
		}
		return true;
	}

	public boolean teachScreenUploadAndManuallyAddingUtterancesInCommerce() {
		try {

			String workspaceName = workspaceCommerceCreation();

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

			navigateToIntentsTab();

			// Step 2: Click 'Create Intent' button if visible
			if (!clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				System.err.println("Create Intent button not found.");
				return false;
			}

			// Step 3: Enter Intent Name & Description
			enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);

			// Step 4: Validate and Click 'Generate Utterance' button
			waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
			if (!isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)) {
				System.err.println("Generate Utterance button not displayed.");
				return false;
			}
			clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

			// Step 5: Validate Generated Utterance Text
			waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);
			if (!getText(Create_Intent_Locators.intentGeneratedUtteranceText)
					.contains("Please find your utterances here")) {
				System.err.println("Generated utterance text is incorrect.");
				return false;
			}

			// Step 7: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 8: Add 20 Manual Utterances
			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}

			// Step 9: Validate 30 Utterances are Present
			int generatedUtterancesCount = driver
					.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance)).size();
			if (generatedUtterancesCount == 30) {
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
				waitForElementVisible(Create_Intent_Locators.intentAddUtterancesMoreThan20UtterancesErrorMessage);
				if (getText(Create_Intent_Locators.intentAddUtterancesMoreThan20UtterancesErrorMessage)
						.contains("Please note the maximum limit of utterances creation has been reached.")) {
					waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
					scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
					if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
						clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
						waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
						if (getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
								.contains("Intent created successfully")
								&& getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
										.contains("Now you can create intent-related entities")
								&& isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
								&& isDisplayed(
										Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)) {
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
							waitForElementVisible(Create_Intent_Locators.intentHomeMessage);
							if (!getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")) {
								return false;
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}

			if (!isDisplayed(tabSelection("Teach")) || !clickIfVisible(tabSelection("Teach"))
					|| !teachFileUpload(UnTrain_Teach_Locators.teachFileUploadFile,
							prop.getInstance().getProperty("TeachScreenFileToUpload"))
					|| !waitForElementInvisible(UnTrain_Teach_Locators.fileUploadProgressMessage)
					|| !isDisplayed(UnTrain_Teach_Locators.fileUploadSucessMessage)
					|| !getText(UnTrain_Teach_Locators.fileUploadSucessMessage)
							.contains(Console_Teach_Screen_Config_Values.TEACHUPLOAD_SUCCESS_MESSAGE)
					|| !clickIfVisible(UnTrain_Teach_Locators.fileUploadSucessPromptContinueButton)
					|| !isDisplayed(UnTrain_Teach_Locators.uploadMoreButton)
					|| !teachFileUpload(UnTrain_Teach_Locators.teachFileUploadMore,
							prop.getInstance().getProperty("TeachScreenFileUploadMore"))
					|| !waitForElementInvisible(UnTrain_Teach_Locators.fileUploadProgressMessage)
					|| !getText(UnTrain_Teach_Locators.fileUploadSucessMessage)
							.contains(Console_Teach_Screen_Config_Values.TEACHUPLOAD_SUCCESS_MESSAGE)
					|| !clickIfVisible(UnTrain_Teach_Locators.fileUploadSucessPromptContinueButton)
					|| !clickIfVisible(UnTrain_Teach_Locators.addYourOwnUtterances)
					|| !waitForAndEnterText(UnTrain_Teach_Locators.teachFileAddUtterancesInputField,
							"Calculate the EMI for a business loan of $67000, with tenure of 4 years and interest rate of 9%.")
					|| !getText(UnTrain_Teach_Locators.successMessageOnAddYourOwnUtterances)
							.contains("Utterance has been added successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean teachScreenUploadAndManuallyAddingUtterancesInGeneric() {
		try {
			String workspaceName = workspaceCreation();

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

			navigateToIntentsTab();

			// Step 2: Click 'Create Intent' button if visible
			if (!clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				System.err.println("Create Intent button not found.");
				return false;
			}

			// Step 3: Enter Intent Name & Description
			enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);

			// Step 4: Validate and Click 'Generate Utterance' button
			waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
			if (!isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)) {
				System.err.println("Generate Utterance button not displayed.");
				return false;
			}
			clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

			// Step 5: Validate Generated Utterance Text
			waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);
			if (!getText(Create_Intent_Locators.intentGeneratedUtteranceText)
					.contains("Please find your utterances here")) {
				System.err.println("Generated utterance text is incorrect.");
				return false;
			}

			// Step 7: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 8: Add 20 Manual Utterances
			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}

			// Step 9: Validate 30 Utterances are Present
			int generatedUtterancesCount = driver
					.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance)).size();
			if (generatedUtterancesCount == 30) {
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
				waitForElementVisible(Create_Intent_Locators.intentAddUtterancesMoreThan20UtterancesErrorMessage);
				if (getText(Create_Intent_Locators.intentAddUtterancesMoreThan20UtterancesErrorMessage)
						.contains("Please note the maximum limit of utterances creation has been reached.")) {
					waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
					scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
					if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
						clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
						waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
						if (getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
								.contains("Intent created successfully")
								&& getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
										.contains("Now you can create intent-related entities")
								&& isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
								&& isDisplayed(
										Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)) {
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
							waitForElementVisible(Create_Intent_Locators.intentHomeMessage);
							if (!getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")) {
								return false;
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}

			if (!clickIfVisible(tabSelection("Teach"))
					|| !teachFileUpload(UnTrain_Teach_Locators.teachFileUploadFile,
							prop.getInstance().getProperty("TeachScreenFileToUpload"))
					|| !waitForElementInvisible(UnTrain_Teach_Locators.fileUploadProgressMessage)
					|| !isDisplayed(UnTrain_Teach_Locators.fileUploadSucessMessage)
					|| !getText(UnTrain_Teach_Locators.fileUploadSucessMessage)
							.contains(Console_Teach_Screen_Config_Values.TEACHUPLOAD_SUCCESS_MESSAGE)
					|| !clickIfVisible(UnTrain_Teach_Locators.fileUploadSucessPromptContinueButton)
					|| !isDisplayed(UnTrain_Teach_Locators.uploadMoreButton)
					|| !teachFileUpload(UnTrain_Teach_Locators.teachFileUploadMore,
							prop.getInstance().getProperty("TeachScreenFileUploadMore"))
					|| !waitForElementInvisible(UnTrain_Teach_Locators.fileUploadProgressMessage)
					|| !getText(UnTrain_Teach_Locators.fileUploadSucessMessage)
							.contains(Console_Teach_Screen_Config_Values.TEACHUPLOAD_SUCCESS_MESSAGE)
					|| !clickIfVisible(UnTrain_Teach_Locators.fileUploadSucessPromptContinueButton)
					|| !clickIfVisible(UnTrain_Teach_Locators.addYourOwnUtterances)
					|| !waitForAndEnterText(UnTrain_Teach_Locators.teachFileAddUtterancesInputField,
							"Calculate the EMI for a business loan of $67000, with tenure of 4 years and interest rate of 9%.")
					|| !getText(UnTrain_Teach_Locators.successMessageOnAddYourOwnUtterances)
							.contains("Utterance has been added successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationOnDeleteIconNextToTeachUtterances()
			throws FileNotFoundException, IOException, CsvException, InterruptedException {
		try {
			if (!teachScreenUploadAndManuallyAddingUtterancesInGeneric()
					|| driver.findElements(By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachDeleteIcon))
							.size() != 21
					|| !clickOnDeleteIconNextToTeachUtterances()
					|| driver
							.findElements(
									By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachDeleteUtterancesOpacity))
							.size() != 21
					|| driver.findElements(By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachUndoIcon))
							.size() != 21
					|| !clickOnUndoIconNextToTeachUtterances()
					|| driver.findElements(By.xpath(UnTrain_Teach_Locators.listElementUtteranceTeachDeleteIcon))
							.size() != 21
					|| !clickOnDeleteIconNextToTeachUtterancesFor3rdUtterances()
					|| !isEnabled(UnTrain_Teach_Locators.teachDataExportIcon)
					|| !clickIfVisible(UnTrain_Teach_Locators.teachDataExportIcon)
					|| !isDisplayed(UnTrain_Teach_Locators.teachDataExportSuccessMessage)) {
				return false;
			}

			Thread.sleep(1000);

			if (csvReader("teachDataExport.csv").size() == 21) {
				removeTheFileFromPath("teachDataExport.csv");
			}

			Thread.sleep(1000);

			if (!clickIfVisible(UnTrain_Teach_Locators.teachUntrainingSaveTrain)
					|| !isDisplayed(UnTrain_Teach_Locators.saveTrainDeletionConfirmationPopup)
					|| !isDisplayed(UnTrain_Teach_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !isDisplayed(UnTrain_Teach_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !clickIfVisible(UnTrain_Teach_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !isDisplayed(UnTrain_Teach_Locators.teachUtteranceDeleteSuccessMessage)
					|| !getText(UnTrain_Teach_Locators.teachUtteranceDeleteSuccessMessage)
							.contains("Utterances have been trained successfully")
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Ready")
					|| !isEnabled(UnTrain_Teach_Locators.teachDataExportIcon)
					|| !clickIfVisible(UnTrain_Teach_Locators.teachDataExportIcon)
					|| !isDisplayed(UnTrain_Teach_Locators.teachDataExportSuccessMessage)) {
				return false;
			}

			if (csvReader("teachDataExport.csv").size() != 18) {
				removeTheFileFromPath("teachDataExport.csv");
			}
			return true;
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			removeTheFileFromPath("teachDataExport.csv");
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			removeTheFileFromPath("teachDataExport.csv");
			return false;
		} catch (CsvException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			removeTheFileFromPath("teachDataExport.csv");
			return false;
		}
	}
}