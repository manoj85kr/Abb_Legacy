package com.automation.pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Validate_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class ValidateWorkspacePage extends BasePage {

	String workspaceName = "";

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();
	CreateEntitiesPage entityPage = new CreateEntitiesPage(driver);

	public ValidateWorkspacePage(WebDriver driver) {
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

	protected boolean handleGeneratedUtterances(String utteranceToSplit) throws InterruptedException, IOException {
		try {
			if (driver.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance))
					.size() == 10) {
				for (String utterance : utteranceToSplit.split(";")) {
					enterText(Create_Intent_Locators.intentAddUtterance, utterance);
					verifyAndClick(Create_Intent_Locators.intentAddButton);
				}
				loggerInfo("Manual utterances added successfully!");
				return true;
			}
		} catch (IOException e) {
			loggerInfo("Failed to generate utterances, retrying...");
			verifyAndClick(Create_Intent_Locators.intentGenerateUtteranceButton);
		}
		return false;
	}

	public String workspaceStatusMethodWithSkipButton() throws InterruptedException, IOException, IOException {

		String statusWorkspace = "";

		try {
			// Click on Save & Train button
			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);

			// Handle toast message if appears
			try {
				waitForElementVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message);
				clickWhenReady(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon);
			} catch (Exception e) {
				e.printStackTrace();
			}

			try {
				waitConditionImplicit();
				waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
				loggerInfo("workspace Intent Success Message prompt Text Skip Button is displayed !!!!!!!");
				clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton);
				waitConditionImplicit();
			} catch (Exception e) {
				e.printStackTrace();
			}

			// Wait for workspace status to be visible
			waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);

			// Wait until workspace status is no longer "In Progress"
			do {
				waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			} while ("In Progress".equals(statusWorkspace));

			// If status is "Ready", handle success scenario
			if ("Ready".equals(statusWorkspace)) {
				loggerInfo("Workspace status is Ready!");
				try {
					clickWhenReady(Generic_Workspace_Locators.intentSuccessMessageToastCloseButton);
				} catch (NoSuchElementException e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return statusWorkspace;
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

	public boolean validationOfWorkspaceHealth() {
		try {

			workspaceName = workspaceCreation();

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

			if (!workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
							"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_Missing,
							"FAQ"))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_Missing,
							"FAQ"))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.IntentManualFAQUpdatedUtterances)
					|| !utterancesGenerationMethod() || !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"FAQ"))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"FAQ"))
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances, "Tell me on FAQ's")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !waitForElementInvisible(Validate_Workspace_Locators.validation_Message_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationOfErrorIcons() {

		try {
			workspaceName = workspaceCreation();

			ContentTabNavigation("Files");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			loggerInfo("Files uploaded successfully.");

			if (!workspaceStatusMethod().contains("Ready")
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)) {
				return false;
			}

			searchWorkspaceWithoutClick(workspaceName);

			if (!isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationsBasedOnTheScenarios() {
		try {
			workspaceName = workspaceCreation();
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)
					|| !utterancesGenerationMethod()
					|| !handleGeneratedUtterances(Console_Intent_Entities_Config_Values.OrderFood_Utterances)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section_Sub_Text)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section_Sub_Text)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing_Sub_Text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(Validate_Workspace_Locators.validationCrossButton)
					|| !clickIfVisible(Validate_Workspace_Locators.validationCrossButton)
					|| !isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Precision_Threshold)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Precision_Threshold)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Precision_Threshold, "10")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Precision_Threshold_less_than_30_Percentage)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Precision_Threshold_less_than_30_Percentage_Sub_text)) {

				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationsBasedOnTheWarningRecommendations() {
		try {
			workspaceName = workspaceCreation();
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section_Sub_Text)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section_Sub_Text)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing_Sub_Text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(Validate_Workspace_Locators.validationCrossButton)
					|| !clickIfVisible(Validate_Workspace_Locators.validationCrossButton)
					|| !isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Precision_Threshold)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Precision_Threshold)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Precision_Threshold, "10")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Precision_Threshold_less_than_30_Percentage)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Precision_Threshold_less_than_30_Percentage_Sub_text)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription + " Updated")
					|| !utterancesGenerationMethod()
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances,
							"I want to order Italian vegetarian food for 2 people delivered in 45 minutes")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_Missing)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationsBasedOnTheWarningRecommendationsInTheListingPage() {
		try {
			workspaceName = workspaceCreation("WS_Validation");
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return false;
			}

			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !ContentTabNavigations("Files") || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceStatusMethod().contains("Ready")) {
				return false;
			}

			try {
				if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
						|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
						|| !searchWorkspaceWithoutClick(workspaceName)
						|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
						|| !clickIfVisible(
								getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
						|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
						|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
						|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
						|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
						|| !waitForElementInvisible(
								Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
						|| !isDisplayed(
								Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
						|| !clickIfVisible(
								Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
						|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
						|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
						|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
								"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
						|| !workspaceStatusMethod().contains("Ready")) {
					return false;
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesButton)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !actionMoveToElement(
							getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
							.contains("Action Required: Check Workspace Validation")
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !entityPage.configureEntityParameters()
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !actionMoveToElement(
							getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
							.contains("Action Required: Check Workspace Validation")
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Add_extended_values_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Add_extended_values_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Add_extended_values_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !entityPage.validateEntityFields() || !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !actionMoveToElement(
							getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
							.contains("Action Required: Check Workspace Validation")
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Add_extended_values_for_Entity)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationsIconColorHiddenRedirectionValidations() {
		try {
			workspaceName = workspaceCreation();
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !ContentTabNavigations("Files") || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
							"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesButton)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !entityPage.configureEntityParameters() || !entityPage.validateEntityFields()
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"FAQ"))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"FAQ"))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.IntentManualFAQUpdatedUtterances)
					|| !utterancesGenerationMethod()
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances, "Tell me on FAQ's")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.IntentManualOrderFoodUpdatedUtterances)
					|| !utterancesGenerationMethod()
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances,
							"Get me a Turkish kebab platter for 7 deliver within 40 minutes.")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !waitForElementInvisible(Validate_Workspace_Locators.validation_Message_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean validationsProductSearchQNA() {
		try {
			workspaceName = workspaceCommerceCreation();
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Content_Missing_in_Content_section)
					|| !ContentTabNavigations("Catalog")
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
							"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !waitForElementInvisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Instruction_Settings_Section)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Warnings_Tab_Intent_Entity_Mapping_Missing)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesButton)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !entityPage.configureEntityParameters() || !entityPage.validateEntityFields()
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "price_range"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "price_range"))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
							"Books open doors to new worlds")
					|| !entityPage.validateEntityFields() || !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "product_category"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "product_category"))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
							"Books open doors to new worlds")
					|| !entityPage.validateEntityFields() || !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity_Sub_text)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Sample_values_missing_for_Entity)
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "tags"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "tags"))
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
							"Books open doors to new worlds")
					|| !entityPage.validateEntityFields() || !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"Product Search, Q&A"))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							"Product Search, Q&A"))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.IntentManualProductSearchQNAUpdatedUtterances)
					|| !utterancesGenerationMethod()
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances,
							"Tell me on Product search QNA")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon)
					|| !isDisplayed(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !clickIfVisible(Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent)
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent)
					|| !isDisplayed(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Manual_Utterance_not_added_for_intent_Missing,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clickIfVisible(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !clearSelectAllTextBoxInActions(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description)
					|| !waitForAndEnterText(
							Validate_Workspace_Locators.validation_Message_Icon_Recommendation_Tab_Less_than_10_utterances_mapped_to_intent_FAQ_Description,
							Console_Intent_Entities_Config_Values.IntentManualOrderFoodUpdatedUtterances)
					|| !utterancesGenerationMethod()
					|| !isDisplayed(Validate_Workspace_Locators.intent_Add_Own_Utterances)
					|| !waitForAndEnterText(Validate_Workspace_Locators.intent_Add_Own_Utterances,
							"Get me a Turkish kebab platter for 7 deliver within 40 minutes.")
					|| !clickIfVisible(Validate_Workspace_Locators.intent_Add_Own_Utterances_Plus_Button)
					|| !workspaceStatusMethodWithSkipButton().contentEquals("Ready")
					|| !waitForElementInvisible(Validate_Workspace_Locators.validation_Message_Icon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}