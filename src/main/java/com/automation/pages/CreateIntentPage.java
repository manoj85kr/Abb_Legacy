package com.automation.pages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class CreateIntentPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public CreateIntentPage(WebDriver driver) {
		super(driver);
	}

	public String chooseProject(String projectName) {
		return "//div[contains(text(),'" + projectName + "')]";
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
		if (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				&& clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				&& isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
				&& clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
				&& isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			waitConditionImplicit();
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
		}
		if (statusWorkspace.contentEquals("Ready")) {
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

	public boolean VerifyUserAbleToCreateIntentWithManualUtterances() throws InterruptedException, IOException {
		try {
			selectAIAdminMenu();
			searchWorkspace(GlobalValues.getGeneric_Workspace_Name());
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !enterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !enterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)) {
				return false;
			}

			if (utterancesGenerationMethod()) {
				handleGeneratedUtterances(Console_Intent_Entities_Config_Values.OrderFood_Utterances);
			}

			if (!workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			loggerInfo("Exception occurred: " + e.getMessage());
			return false;
		}
	}

	public boolean VerifyUserAbleToEditIntentWithManualUtterances(String workspace)
			throws InterruptedException, IOException {
		try {
			selectAIAdminMenu();
			searchWorkspace(workspace);
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.IntentName,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !enterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription + " Updated")) {
				return false;
			}

			// Generate utterances
			if (utterancesGenerationCommonMethod()) {
				handleGeneratedUtterances(Console_Intent_Entities_Config_Values.Editied_OrderFood_Utterances);
			}

			if (!workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			loggerInfo("Exception occurred: " + e.getMessage());
			return false;
		}
	}

	public boolean VerifyUserAbleToCreateIntentWithManualUtterancesInCommerce()
			throws InterruptedException, IOException {
		try {
			selectAIAdminMenu();
			searchWorkspace(GlobalValues.getCommerce_Workspace_Name());
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !enterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !enterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription)) {
				return false;
			}
			if (utterancesGenerationMethod()) {
				handleGeneratedUtterances(Console_Intent_Entities_Config_Values.OrderFood_Utterances);
			}
			if (!workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			loggerInfo("Exception occurred: " + e.getMessage());
			return false;
		}
	}

	public boolean To_verify_user_able_to_land_on_Intents_tab() throws InterruptedException, IOException, IOException {
		boolean status = false;
		String statusWorkspace = "";
		selectAIAdminMenu();
		workspaceCreation();
		if (To_verify_user_able_to_view_message_as_You_have_not_created_any_Intents_message_is_displayed_if_there_is_no_intent_is_created() == true) {
			status = true;
		}
		if (status) {
			ContentTabNavigation("ContentTag" + 01);
			workspaceLinks(Console_8_0_Config.url);
			maxDepthOfScraping("Unlimited depth");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			workspaceTextInput(Console_8_0_Config.textInput);
			if (workspaceStatusMethod().contains("Ready")) {
				waitForElementVisible(tabSelection("Intents"));
				loggerInfo("Intent tab is displayed !!!!!!!");
				clickWhenReady(tabSelection("Intents"));
				waitForElementVisible(Create_Intent_Locators.intentHomeMessage);
				if (isDisplayed(Create_Intent_Locators.intentHomeMessage)) {
					statusWorkspace = getText(Create_Intent_Locators.intentHomeMessage);
					if (statusWorkspace.contains("List of Intents")) {
						if (isDisplayed(Create_Intent_Locators.intentFaqTitle)) {
							if (getText(Create_Intent_Locators.intentFaqTitle).contains("FAQ")) {
								status = true;
							}
						}
					}
				}
			}
		}
		return status;
	}

	public boolean To_verify_user_able_to_view_message_as_You_have_not_created_any_Intents_message_is_displayed_if_there_is_no_intent_is_created()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		waitForElementVisible(tabSelection("Intents"));
		clickWhenReady(tabSelection("Intents"));
		waitForElementVisible(Create_Intent_Locators.noIntentCreatedMessage);
		if (isDisplayed(Create_Intent_Locators.noIntentCreatedMessage)) {
			loggerInfo("no Intent Created Message is displayed !!!!!!!");
			if (getText(Create_Intent_Locators.noIntentCreatedMessage).contains("You have not created any Intents")) {
				if (getText(Create_Intent_Locators.noIntentCreatedSubLineMessage)
						.contains("Describe the goal you have when typing in a query or comment.")) {
					status = true;
				}
			}
		}
		return status;
	}

	public boolean validateIntentPage() {
		waitForElementVisible(Create_Intent_Locators.IntentHomePageWelcomeMessage);
		return isDisplayed(Create_Intent_Locators.IntentHomePageWelcomeMessage)
				&& getText(Create_Intent_Locators.IntentHomePageWelcomeMessage)
						.contains("Enter the details and generate AI-powered utterances instantly")
				&& checkVisibility(Create_Intent_Locators.intentLabelName)
				&& checkVisibility(Create_Intent_Locators.intentLabelDescription)
				&& validateTooltip(Create_Intent_Locators.intent_I_Label,
						"Create an Intent by providing a name along with a detailed description of the goal behind the user's input.")
				&& checkVisibility(Create_Intent_Locators.intentSeeSampleLink);
	}

	public boolean fillIntentForm() {
		return enterText(Create_Intent_Locators.intentNameField,
				Console_Intent_Entities_Config_Values.ValidEMIIntentName)
				&& enterText(Create_Intent_Locators.intentDescriptionField,
						Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)
				&& checkVisibility(Create_Intent_Locators.intentGenerateUtteranceButton);
	}

	public boolean verifyUserCanViewCreateIntentButton() throws InterruptedException, IOException {
		try {
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();
			// Validate and click "Create Intent" button
			if (clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				if (validateIntentPage()) {
					return fillIntentForm();
				}
			}

		} catch (Exception e) {
			System.err.println("Error in verifyUserCanViewCreateIntentButton: " + e.getMessage());
		}
		return false;
	}

	public boolean intentPageFieldValidation() {
		try {
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();
			if (clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				waitForElementVisible(Create_Intent_Locators.intentNameField);
				waitForElementVisible(Create_Intent_Locators.intentLabelDescription);
				waitForElementVisible(Create_Intent_Locators.intentSeeSampleLink);
				if (driver.findElement(By.xpath(Create_Intent_Locators.intentNameField)).getAttribute("placeholder")
						.contains("Enter the Intent Name")
						&& driver.findElement(By.xpath(Create_Intent_Locators.intentLabelDescription))
								.getAttribute("placeholder")
								.contains("Describe the goal you want to achieve through a prompt. \n"
										+ "For example: Please book a flight from Mumbai To New Delhi in the next week for two people.")) {
					clickWhenReady(Create_Intent_Locators.intentSeeSampleLink);
					waitForElementVisible(Create_Intent_Locators.sampleTitle);
					if (getText(Create_Intent_Locators.sampleTitle).contains(
							"If your intent is to set up a booking process, please give a description of the journey's objective.")) {
						waitForElementVisible(Create_Intent_Locators.searchUtterancesCrossButton);
						clickWhenReady(Create_Intent_Locators.searchUtterancesCrossButton);
						return true;
					}
				}
			}
		} catch (Exception e) {
			System.err.println("Error in verifyUserCanViewCreateIntentButton: " + e.getMessage());
		}
		return false;
	}

	public boolean intentEmptyErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, " ");
		if (isDisplayed(Create_Intent_Locators.intentEmptyErrorMessage)) {
			if (getText(Create_Intent_Locators.intentEmptyErrorMessage)
					.contains("Please ensure the Intent name has a minimum of 5 characters.")) {
				return true;
			}
		}
		return false;
	}

	public boolean characterLimit50ErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "jbnsjndbjnbjfnblsfnjlbnyuigigysjfnbljnfjlbnslfnjlbnjfbnlj");
		if (isDisplayed(Create_Intent_Locators.intent50CharacterErrorMessage)) {
			if (getText(Create_Intent_Locators.intent50CharacterErrorMessage)
					.contains("Maximum characters exceeded. Please ensure the Intent name is within 50 characters.")) {
				return true;
			}
		}
		return false;
	}

	public boolean minimumCharacterErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "h");
		if (isDisplayed(Create_Intent_Locators.intentEmptyErrorMessage)) {
			if (getText(Create_Intent_Locators.intentEmptyErrorMessage)
					.contains("Please ensure the Intent name has a minimum of 5 characters.")) {
				return true;
			}
		}
		return false;
	}

	public boolean mandatoryCharacterErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "");
		if (isDisplayed(Create_Intent_Locators.intentMandatoryErrorMessage)) {
			if (getText(Create_Intent_Locators.intentMandatoryErrorMessage)
					.contains("To proceed ahead, please enter the Intent name.")) {
				return true;
			}
		}
		return false;
	}

	public boolean specialCharacterErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "79879*&(*^(^(*");
		if (isDisplayed(Create_Intent_Locators.intentSpecialCharacterErrorMessage)) {
			if (getText(Create_Intent_Locators.intentSpecialCharacterErrorMessage)
					.contains("Please enter valid characters. Only alphanumeric, underscore and hyphen are allowed.")) {
				return true;
			}
		}
		return false;
	}

	public boolean validIntentNameNoErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, Console_Intent_Entities_Config_Values.ValidEMIIntentName);
		if (!isDisplayed(Create_Intent_Locators.intentMandatoryErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean intentNameFieldValidationsWithCharacters() {
		try {
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();
			clickIfVisible(Create_Intent_Locators.intentCreateButton);
			if (intentEmptyErrorMessage() && characterLimit50ErrorMessage() && minimumCharacterErrorMessage()
					&& specialCharacterErrorMessage() && validIntentNameNoErrorMessage()
					&& mandatoryCharacterErrorMessage()) {
				return true;
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	public boolean To_Verify_user_able_to_view_the_message_if_user_enters_the_Duplicate_Intent_Name()
			throws InterruptedException, IOException, IOException {
		String statusWorkspaces = "";
		selectAIAdminMenu();
		workspaceCreation();
		navigateToIntentsTab();
		clickIfVisible(Create_Intent_Locators.intentCreateButton);
		enterIntentDetails("DuplicateIntent",
				"DuplicateIntent Description to test the functionality whether duplicate intent exist");
		if (workspaceStatusMethodWithSkipButton().contains("Ready")) {
			clickIfVisible(Create_Intent_Locators.intentCreateButton);
			enterIntentDetails("DuplicateIntent",
					"DuplicateIntent Description to test the functionality whether duplicate intent exist");
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitForElementVisible(Create_Intent_Locators.duplicateIntentErrorMessage);
			try {
				if (isDisplayed(Create_Intent_Locators.duplicateIntentErrorMessage)) {
					String[] res = getText(Create_Intent_Locators.duplicateIntentErrorMessage).split("\n");
					statusWorkspaces = res[0];
					if (statusWorkspaces.contains("Please provide a different name")) {
						return true;
					}
				}
			} catch (Exception e) {
				return false;
			}
		}
		return false;
	}

	public boolean mandatoryDescriptionCharacterErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "book ticket");
		waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
		clickWhenReady(Create_Intent_Locators.intentDescriptionField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		sendKeys(Create_Intent_Locators.intentDescriptionField, "SomeText");
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		if (isDisplayed(Create_Intent_Locators.descriptionMandatoryErrorMessage)) {
			if (getText(Create_Intent_Locators.descriptionMandatoryErrorMessage)
					.contains("To proceed ahead, please enter the Intent description.")) {
				return true;
			}
		}
		return false;
	}

	public boolean descriptionCharacterLimitExceeds500ErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "book ticket");
		waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
		clickWhenReady(Create_Intent_Locators.intentDescriptionField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		sendKeys(Create_Intent_Locators.intentDescriptionField,
				Console_Intent_Entities_Config_Values.IntentDescriptionGreaterThan500Character);
		if (isDisplayed(Create_Intent_Locators.description500CharacterErrorMessage)) {
			if (getText(Create_Intent_Locators.description500CharacterErrorMessage).contains(
					"Maximum characters exceeded. Please ensure the Intent description is within 500 characters.")) {
				return true;
			}
		}
		return false;
	}

	public boolean descriptionCharacterLimitLessThan15CharacterErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "book ticket");
		waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
		clickWhenReady(Create_Intent_Locators.intentDescriptionField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		sendKeys(Create_Intent_Locators.intentDescriptionField,
				Console_Intent_Entities_Config_Values.IntentDescriptionMinimum15Character);
		if (isDisplayed(Create_Intent_Locators.IntentDescriptionMinimumErrorMessage)) {
			if (getText(Create_Intent_Locators.IntentDescriptionMinimumErrorMessage)
					.contains("Please ensure the Intent description has a minimum of 15 characters.")) {
				return true;
			}
		}
		return false;
	}

	public boolean validDescriptionWithCharacterLimitOf15CharacterNoErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "book ticket");
		waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
		clickWhenReady(Create_Intent_Locators.intentDescriptionField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		sendKeys(Create_Intent_Locators.intentDescriptionField,
				Console_Intent_Entities_Config_Values.IntentDescription15Character);
		if (!isDisplayed(Create_Intent_Locators.descriptionMandatoryErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean validDescriptionWithCharacterLimitOf500CharacterNoErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "book ticket");
		waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
		clickWhenReady(Create_Intent_Locators.intentDescriptionField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		sendKeys(Create_Intent_Locators.intentDescriptionField,
				"book ticket Description to test the functionality whether duplicate intent existbook ticket Description to test the functionalitybook ticket Description to test the functionality whether duplicate intent existbook ticket Description to test the functionalitybook ticket Description to test the functionality whether duplicate intent existbook ticket Description to test the functionalitybook ticket Description to test the functionality whether duplicate intent existbook ticket Description to test ");
		if (!isDisplayed(Create_Intent_Locators.descriptionMandatoryErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean validDescriptionWithSpecialCharacterAlphaNUmbericNoErrorMessage() {
		waitForElementVisible(Create_Intent_Locators.intentNameField);
		clickWhenReady(Create_Intent_Locators.intentNameField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentNameField);
		sendKeys(Create_Intent_Locators.intentNameField, "book ticket");
		waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
		clickWhenReady(Create_Intent_Locators.intentDescriptionField);
		clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
		sendKeys(Create_Intent_Locators.intentDescriptionField,
				Console_Intent_Entities_Config_Values.IntentDescription15SpecialandAlphaNumericCharacter);
		if (!isDisplayed(Create_Intent_Locators.descriptionMandatoryErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean intentDescriptionFieldValidations() {
		try {
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();
			clickIfVisible(Create_Intent_Locators.intentCreateButton);
			if (mandatoryDescriptionCharacterErrorMessage() && descriptionCharacterLimitExceeds500ErrorMessage()
					&& descriptionCharacterLimitLessThan15CharacterErrorMessage()
					&& validDescriptionWithCharacterLimitOf15CharacterNoErrorMessage()
					&& validDescriptionWithCharacterLimitOf500CharacterNoErrorMessage()
					&& validDescriptionWithSpecialCharacterAlphaNUmbericNoErrorMessage()) {
				return true;
			}
		} catch (InterruptedException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	public boolean intentUtterancesGenerationRegenerationValidations() {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Click 'Create Intent' button if visible
			if (clickIfVisible(Create_Intent_Locators.intentCreateButton)) {

				// Step 3: Enter Intent Name & Description
				enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
						Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);

				if (utterancesGenerationMethod() && utterancesReGenerationMethod()) {

					// Step 8: Validate 'Add Utterance' Section
					waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
					waitForElementVisible(Create_Intent_Locators.intentAddButton);
					scrollingToElement(Create_Intent_Locators.intentAddUtterance);

					// Step 9: Validate Input Placeholder & Character Limit
					WebElement utteranceInput = driver.findElement(By.xpath(Create_Intent_Locators.intentAddUtterance));
					if (utteranceInput.getAttribute("placeholder").contains("Add your own utterance")
							&& isDisplayed(Create_Intent_Locators.intentAddButton)) {

						// Step 10: Input Utterance & Validate Character Limit
						sendKeys(Create_Intent_Locators.intentAddUtterance,
								Console_Intent_Entities_Config_Values.IntentManualUtterancesMoreThan120Character);

						waitForElementVisible(Create_Intent_Locators.intentAddUtterances120CharacterErrorMessage);

						if (getText(Create_Intent_Locators.intentAddUtterances120CharacterErrorMessage).contains(
								"Maximum characters exceeded. Please ensure the utterance is within 120 characters.")) {
							return true; // Test Passed
						}
					}
				}
			}
		} catch (Exception e) {
			System.err.println("Exception in intentUtterancesGenerationRegenerationValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean intentManualUtterancesAdditionValidations() {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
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

			// Step 6: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 7: Add 20 Manual Utterances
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
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton);
							waitForElementVisible(Generic_Workspace_Locators.EntityPageTitle);
							if (getText(Generic_Workspace_Locators.EntityPageTitle).contains("Create Entity")) {
								return true;
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean intentListingPagevalidations() {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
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

			// Step 6: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 7: Add 20 Manual Utterances
			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}

			// Step 8: Validate 30 Utterances are Present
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
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessageToastCloseButton);
							waitForElementVisible(Create_Intent_Locators.intentHomeMessage);
							if (getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")
									&& getText(Create_Intent_Locators.intentFaqTitle)
											.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
									&& getText(Create_Intent_Locators.intentDescriptionSubTitle).contains(
											Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)) {
								return true;
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}

		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean editIntentValidations() {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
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

			// Step 6: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 7: Add 20 Manual Utterances
			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}

			// Step 8: Validate 30 Utterances are Present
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
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessageToastCloseButton);
							waitForElementVisible(Create_Intent_Locators.intentHomeMessage);

							if (workspaceStatus().contains("Ready")
									&& getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")
									&& getText(Create_Intent_Locators.intentFaqTitle)
											.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
									&& getText(Create_Intent_Locators.intentDescriptionSubTitle).contains(
											Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)) {
								clickWhenReady(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
										Console_Intent_Entities_Config_Values.ValidEMIIntentName));
								if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Intent"))
										&& validateTooltip(Create_Intent_Locators.edit_Intent_I_Label,
												"Edit the Intent by simply changing the description to align with the user's new objective."))
									return true;
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}

		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean generateUtterancesButtonValidations() {
		try {
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();

			if (!clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				System.err.println("Create Intent button not found.");
				return false;
			}

			enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);

			waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
			if (!isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)) {
				System.err.println("Generate Utterance button not displayed.");
				return false;
			}

			clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

			waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);
			if (!getText(Create_Intent_Locators.intentGeneratedUtteranceText)
					.contains("Please find your utterances here")) {
				System.err.println("Generated utterance text is incorrect.");
				return false;
			}

			waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceButton);
			if (!isDisplayed(Create_Intent_Locators.intentRegeneratedUtteranceButton)) {
				System.err.println("Generate Utterance button not displayed.");
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean intentGenerateUtterancesDescriptionValidations() {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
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

			// Step 6: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 7: Add 20 Manual Utterances
			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}

			// Step 8: Validate 30 Utterances are Present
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
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessageToastCloseButton);
							waitForElementVisible(Create_Intent_Locators.intentHomeMessage);
							if (getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")
									&& getText(Create_Intent_Locators.intentFaqTitle)
											.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
									&& getText(Create_Intent_Locators.intentDescriptionSubTitle).contains(
											Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)) {
								clickWhenReady(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
										Console_Intent_Entities_Config_Values.ValidEMIIntentName));
								if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Intent"))
										&& validateTooltip(Create_Intent_Locators.edit_Intent_I_Label,
												"Edit the Intent by simply changing the description to align with the user's new objective.")
										&& isDisplayed(Create_Intent_Locators.intentDescriptionField))
									clickWhenReady(Create_Intent_Locators.intentDescriptionField);
								clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
								sendKeys(Create_Intent_Locators.intentDescriptionField,
										Console_Intent_Entities_Config_Values.ValidEMIIntentDescription + " Editied");
								if (workspaceStatusMethodWithSkipButton().contains("Ready")
										&& getText(Create_Intent_Locators.intentDescriptionSubTitle).contains(
												Console_Intent_Entities_Config_Values.ValidEMIIntentDescription
														+ " Editied")) {
									clickWhenReady(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
											Console_Intent_Entities_Config_Values.ValidEMIIntentName));
									if (isDisplayed(
											getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Intent"))) {
										clickWhenReady(Create_Intent_Locators.intentDescriptionField);
										clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
										sendKeys(Create_Intent_Locators.intentDescriptionField,
												Console_Intent_Entities_Config_Values.ValidEMIIntentDescription
														+ " Editied");
										waitForElementVisible(Create_Intent_Locators.intentRegeneratedUtteranceButton);
										if (isDisplayed(Create_Intent_Locators.intentRegeneratedUtteranceButton)) {
											clickWhenReady(Create_Intent_Locators.intentRegeneratedUtteranceButton);
											waitForElementVisible(Create_Intent_Locators.intentRegeneratedPopup);
											if (isDisplayed(Create_Intent_Locators.intentRegeneratedPopup)
													&& isDisplayed(
															Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton)) {
												clickWhenReady(
														Create_Intent_Locators.intentRegeneratedUtteranceRemoveButton);
												waitForElementInvisible(
														Create_Intent_Locators.intentGeneratingUtteranceProgressMessage);
												// Step 5: Validate Generated Utterance Text
												waitForElementVisible(
														Create_Intent_Locators.intentGeneratedUtteranceText);
												if (!getText(Create_Intent_Locators.intentGeneratedUtteranceText)
														.contains("Please find your utterances here")) {
													System.err.println("Generated utterance text is incorrect.");
													return false;
												}
												if (driver.findElements(By.xpath(
														Create_Intent_Locators.ListElementintentGeneratedUtterance))
														.size() == 10
														&& workspaceStatusMethodWithSkipButton().contains("Ready")) {
													return true;
												}
											}
										}
									}
								}
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean unSavedChangesValidations() {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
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

			// Step 6: Validate 'Add Utterance' Section
			waitForElementVisible(Create_Intent_Locators.intentAddUtterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			scrollingToElement(Create_Intent_Locators.intentAddUtterance);

			// Step 7: Add 20 Manual Utterances
			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}

			// Step 8: Validate 30 Utterances are Present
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
							clickWhenReady(Generic_Workspace_Locators.intentSuccessMessageToastCloseButton);
							waitForElementVisible(Create_Intent_Locators.intentHomeMessage);
							if (getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")
									&& getText(Create_Intent_Locators.intentFaqTitle)
											.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
									&& getText(Create_Intent_Locators.intentDescriptionSubTitle).contains(
											Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)) {
								clickWhenReady(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
										Console_Intent_Entities_Config_Values.ValidEMIIntentName));
								if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Intent"))
										&& validateTooltip(Create_Intent_Locators.edit_Intent_I_Label,
												"Edit the Intent by simply changing the description to align with the user's new objective.")
										&& isDisplayed(Create_Intent_Locators.intentDescriptionField))
									clickWhenReady(Create_Intent_Locators.intentDescriptionField);
								clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
								sendKeys(Create_Intent_Locators.intentDescriptionField,
										Console_Intent_Entities_Config_Values.ValidEMIIntentDescription + " Editied");
								waitForElementVisible(Create_Intent_Locators.backButtonIcon);
								scrollingToElement(Create_Intent_Locators.backButtonIcon);
								clickWhenReady(Create_Intent_Locators.backButtonIcon);
								if (isDisplayed(Create_Intent_Locators.unsavedChanges)) {
									waitForElementVisible(Create_Intent_Locators.unsavedChangesNoButton);
									clickWhenReady(Create_Intent_Locators.unsavedChangesNoButton);
									if (isDisplayed(
											getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Intent"))) {
										waitForElementVisible(Create_Intent_Locators.backButtonIcon);
										scrollingToElement(Create_Intent_Locators.backButtonIcon);
										clickWhenReady(Create_Intent_Locators.backButtonIcon);
										if (isDisplayed(Create_Intent_Locators.unsavedChanges)) {
											waitForElementVisible(Create_Intent_Locators.unsavedChangesYesButton);
											clickWhenReady(Create_Intent_Locators.unsavedChangesYesButton);
											if (getText(Create_Intent_Locators.intentHomeMessage)
													.contains("List of Intents")) {
												return true;
											}
										}
									}
								}
							}
						}
					}
				}
			} else {
				System.err.println("Expected 30 utterances but found: " + generatedUtterancesCount);
			}
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean To_verify_user_able_create_maximum_of_20_intent()
			throws InterruptedException, IOException, IOException {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Click 'Create Intent' button if visible
			if (!clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				System.err.println("Create Intent button not found.");
				return false;
			}

			for (int j = 0; j <= 19; j++) {
				waitForElementVisible(Create_Intent_Locators.intentCreateButton);
				clickWhenReady(Create_Intent_Locators.intentCreateButton);
				waitForElementVisible(Create_Intent_Locators.intentNameField);
				clickWhenReady(Create_Intent_Locators.intentNameField);
				sendKeys(Create_Intent_Locators.intentNameField, "Intent" + (j + 1));
				waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
				clickWhenReady(Create_Intent_Locators.intentDescriptionField);
				sendKeys(Create_Intent_Locators.intentDescriptionField,
						"This is Test intent Description for Automation intent");
				if (workspaceStatusMethodWithSkipButton().contains("Ready")) {
					if (driver.findElements(By.xpath(Create_Intent_Locators.ListElementIntentsList)).size() == 20) {
						return true;
					}
				}
			}
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false; // Test Failed
	}

	public boolean To_verify_user_able_to_view_the_error_message_if_the_user_is_trying_to_create_a_FAQ_intent()
			throws InterruptedException, IOException, IOException {
		try {
			// Step 1: Navigate to Intents Page
			selectAIAdminMenu();
			workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Click 'Create Intent' button if visible
			if (!clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				System.err.println("Create Intent button not found.");
				return false;
			}

			// Step 3: Enter Intent Name & Description
			enterIntentDetails("FAQ  ", "This is Test intent Description for Automation intent");

			waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
			waitConditionImplicit();
			if (isDisplayed(Create_Intent_Locators.duplicateIntentErrorMessage)) {
				String[] res = getText(Create_Intent_Locators.duplicateIntentErrorMessage).split("\n");
				if (res[0].contains(
						"FAQ is a system-generated intent post successfully training of content in the Content Tab")) {
					return true;
				}
			}
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}

}
