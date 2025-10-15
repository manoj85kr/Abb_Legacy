package com.automation.pages;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class CreateEntitiesPage extends BasePage {

	private static final Logger logger = LogManager.getLogger(CreateEntitiesPage.class);

	protected ExtentTest test;

	protected PropertyManager prop = PropertyManager.getInstance();

	public String workspaceStatusMethodWithSkipButton() throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		String status = "";
		waitForElementVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
		scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
		clickWhenReady(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train);
		waitConditionImplicit();
//		waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
//		statusWorkspace = getText(Generic_Workspace_Locators.intentSuccessMessagePromptText);
//		waitForElementVisible(Generic_Workspace_Locators.intentSuccessMessagePromptText);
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

	public CreateEntitiesPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public boolean validateField(String locator) {
		waitForElementVisible(locator);
		return isDisplayed(locator);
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

	public boolean enterRegexPattern() {
		if (!validateField(Create_Entities_Locators.entityRegexLabel)) {
			return false;
		}

		sendKeys(Create_Entities_Locators.entityRegexLabelInput, "[abc]");

		return true;
	}

	public boolean enterRootAndAcceptedValues() {
		if (!isDisplayed(Create_Entities_Locators.entityRootValueLabel)) {
			return false;
		}

		actionEnter(Create_Entities_Locators.entityRootValueInput, "Moonlight whispers secrets");
		if (!validateField(Create_Entities_Locators.entityAcceptedValueLabel)) {
			return false;
		}

		clickWhenReady(Create_Entities_Locators.entityAcceptedValueInput);
		actionEnter(Create_Entities_Locators.entityAcceptedValueInput,
				"Books open doors to new worlds above 30 characters");

		return enterRegexPattern();
	}

	private void loggerError(String message) {
		logger.error(message);
	}

	public boolean configureEntityParameters() {
		if (!isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)) {
			return false;
		}

		waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);

		if (!driver.findElement(By.xpath(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown))
				.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
			clickWhenReady(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
		}

		waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues);
		actionEnter(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
				"Books open doors to new worlds");

		return true;
	}

	public boolean deleteParametersSampleValues() {

		// Find all delete buttons
		List<WebElement> deleteButtons = driver.findElements(By.cssSelector(".MuiChip-deleteIcon"));

		// Loop through each delete button and click
		for (WebElement button : deleteButtons) {
			driver.findElement(By.xpath("//*[@name='x']")).click();
			System.out.println("Deleted a chip");

			// Wait for UI update (optional)
			try {
				Thread.sleep(500); // Adjust as needed
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("All sample values deleted successfully.");
		return true;
	}

	public boolean configureEntityParametersValidations() throws InterruptedException, IOException {
		if (!isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)) {
			return false;
		}

		waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);

		if (!driver.findElement(By.xpath(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown))
				.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
			clickWhenReady(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
		}

		waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues);
		actionEnter(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
				"Books open doors to new worlds");

		if (driver
				.findElements(By.xpath(
						Create_Entities_Locators.listElementWorkspaceEntitieAdditionalParametersSampleValuesSize))
				.size() == 1
				&& deleteParametersSampleValues()
				&& waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
						"&T%^$@#%$^&*(*&^%$#^@%!#$%&^*&")
				&& waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
						"14235678tDSZFXGFCiuhgvgcfr4635")
				&& deleteParametersSampleValues()
				&& waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
						"                              ")
				&& waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
						"abzka aldjbvajl aldnbla la bna")
				&& waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
						"14235678tDSZFXGFCiuhgvgcfr4635")
				&& workspaceStatusMethodForEntities().contains("Ready")) {

			return true;
		}
		return false;
	}

	public boolean searchAndEditEntitiesTillAdditionalParameterSection(String workspaceName, String intentName,
			String EntitiesName) {
		// Select AI Admin Menu
		selectAIAdminMenu();

		// Search for the given workspace
		searchWorkspace(workspaceName);

		// Click on the "Entities" tab
		waitForAndClick(tabSelection("Entities"));

		// Click on the specific entity using dynamic XPath
		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, intentName));

		// Check if a specific entity is displayed
		if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, EntitiesName))) {

			// Click to edit the entity
			clickWhenReady(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon, EntitiesName));

			// Wait until the additional parameters dropdown is visible
			waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);

			// Check if the dropdown is expanded, if not, click to expand
			WebElement dropdown = driver
					.findElement(By.xpath(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown));
			if (!"true".equalsIgnoreCase(dropdown.getAttribute("aria-expanded"))) {
				clickWhenReady(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
				return true;
			}
		}
		return false;
	}

	public boolean validateEntityFields() {
		return validateField(Create_Entities_Locators.entityValidationLabel)
				&& validateField(Create_Entities_Locators.entityExtendedLabel)
				&& validateField(Create_Entities_Locators.entityRootValueLabel)
				&& validateField(Create_Entities_Locators.entityAcceptedValueLabel) && enterRootAndAcceptedValues();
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

	public boolean verifyUserCanCreateEntitiesWithAllValues() throws InterruptedException, IOException {
		boolean status = false;
		try {
			selectAIAdminMenu();
			searchWorkspace(GlobalValues.getGeneric_Workspace_Name());
			navigateToEntitiesTab();
			if (enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName) && configureEntityParameters()
					&& validateEntityFields() && workspaceStatusMethodForEntities().contains("Ready")) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean verifyUserCanCreateEntitiesWithAllValuesInCommerce() throws InterruptedException, IOException {
		try {
			selectAIAdminMenu();
			searchWorkspace(GlobalValues.getCommerce_Workspace_Name());
			navigateToEntitiesTab();

			if (!enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName) || !configureEntityParameters()
					|| !validateEntityFields() || !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean validateEntityFieldsEdit() {
		return validateField(Create_Entities_Locators.entityValidationLabel)
				&& validateField(Create_Entities_Locators.entityExtendedLabel)
				&& validateField(Create_Entities_Locators.entityRootValueLabel) && enterRootAndAcceptedValuesEdit();
	}

	public boolean enterRootAndAcceptedValuesEdit() {
		if (!isDisplayed(Create_Entities_Locators.entityRootValueLabel)) {
			return false;
		}

		clearTextBoxInActions(Create_Entities_Locators.entityRootValueInputEdit);
		actionEnter(Create_Entities_Locators.entityRootValueInputEdit, "Edit Moonlight whispers secrets");

		if (!validateField(Create_Entities_Locators.entityAcceptedValueLabel)) {
			return false;
		}

		clickWhenReady(Create_Entities_Locators.entityAcceptedValueInputEdit);
		actionEnter(Create_Entities_Locators.entityAcceptedValueInputEdit, "Edit Books open doors to new worlds");

		return enterRegexPattern();
	}

	public boolean enterRootAndAcceptedValuesEdits() {
		if (!isDisplayed(Create_Entities_Locators.entityRootValueLabel)) {
			return false;
		}

		clearTextBoxInActions("//input[@name='entityExtendedValues.1.name']");
		actionEnter("//input[@name='entityExtendedValues.1.name']", "Edit Moonlight whispers secrets");

		if (!validateField(Create_Entities_Locators.entityAcceptedValueLabel)) {
			return false;
		}

		clickWhenReady(
				"//input[@name='entityExtendedValues.1.name']/ancestor::div[contains(@class, 'styles_root_value_container')]/following-sibling::div//input[@placeholder='Max 30 characters allowed']");
		actionEnter(
				"//input[@name='entityExtendedValues.1.name']/ancestor::div[contains(@class, 'styles_root_value_container')]/following-sibling::div//input[@placeholder='Max 30 characters allowed']",
				"Edit Books open doors to new worlds");

		return enterRegexPattern();
	}

	public boolean verifyUserCanEditEntitiesWithAllValues(String workspace, String intentNameXpath,
			String entitiesNameXpath, String entitiesDescriptionXpath, String entitiesDescriptionValues,
			String assosiatedDropdownValues) throws InterruptedException, IOException {
		try {
			selectAIAdminMenu();
			searchWorkspace(workspace);

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, intentNameXpath))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, entitiesNameXpath))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon, entitiesNameXpath))
					|| !isDisplayed(entitiesDescriptionXpath) || !clearTextBoxInActions(entitiesDescriptionXpath)
					|| !enterText(entitiesDescriptionXpath, entitiesDescriptionValues + " Updated")) {
				return false;
			}

			selectEntityTypeglobal(Create_Entities_Locators.workspaceEntitiesAssociatedIntentsDropDownValues,
					assosiatedDropdownValues);

			if (!configureEntityParametersOnEdit() || !validateEntityFieldsEdit()
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void selectEntityTypeglobal(String dropDownvalues, String values) {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesTypeDropDown);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesTypeDropDown);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesTypeDropDownGlobal);

		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesAssociatedIntents);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesAssociatedIntents);

		clickWhenReady(getDynamicXPath(dropDownvalues, values));

		WebElement body = driver.findElement(By.xpath("//body"));
		body.click();
	}

	protected boolean configureEntityParametersOnEdit() {

		waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);

		if (!driver.findElement(By.xpath(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown))
				.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
			clickWhenReady(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
		}

		waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues);
		actionEnter(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
				"Edited Books open doors to new worlds");

		return true;
	}

	public void navigateToIntentsTab() {
		waitForElementVisible(tabSelection("Intents"));
		clickWhenReady(tabSelection("Intents"));
	}

	public void navigateToEntitiesTab() {
		waitForElementVisible(tabSelection("Entities"));
		clickWhenReady(tabSelection("Entities"));
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesButton);
		clickWhenReady(Create_Entities_Locators.workspaceEntitiesButton);
	}

	public boolean Verify_user_able_to_view_click_on_the_Create_Entity_button_and_Navigates_to_the_create_entity_page()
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
			if (generatedUtterancesCount != 30 || !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !clickIfVisible(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)
					|| !getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
							.contains("Intent created successfully")
					|| !getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
							.contains("Now you can create intent-related entities")
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !isDisplayed(Generic_Workspace_Locators.EntityPageTitle)
					|| !getText(Generic_Workspace_Locators.EntityPageTitle).contains("Create Entity")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
			return false;
		}

	}

	public boolean verify_user_able_to_edit_the_FAQ_intent_and_update_the_description()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		try {
			loggerInfo("Starting category creation and content addition test...");

			workspaceCreation();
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

			waitForElementVisible(Create_Intent_Locators.intentFaqTitle);
			if (!getText(Create_Intent_Locators.intentFaqTitle).contains("FAQ")) {
				System.err.println("Generated utterance text is incorrect.");
				return false;
			}
			clickWhenReady(Create_Intent_Locators.intentFaqTitle);

			waitForElementVisible(Create_Intent_Locators.intentDescriptionField);
			clickWhenReady(Create_Intent_Locators.intentDescriptionField);
			clearTextBoxInActions(Create_Intent_Locators.intentDescriptionField);
			sendKeys(Create_Intent_Locators.intentDescriptionField,
					"Users are inquiring about common topics or issues, looking for straightforward answers or explanations to their questions. They may use different wordings to express their queries.");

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

			if (workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			loggerInfo("Test execution completed.");
		}
		return status;
	}

	public boolean verifyAdditionalParameters() {
		try {
			WebElement dropdown = driver
					.findElement(By.xpath(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown));
			String expandedState = dropdown.getAttribute("aria-expanded");

			if ("false".equalsIgnoreCase(expandedState)) {
				waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
				clickWhenReady(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
			}

			return verifyAndScrollElements(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
					Create_Entities_Locators.workspaceEntitieAdditionalParametersRootValue,
					Create_Entities_Locators.workspaceEntitieAdditionalParametersAcceptedValues,
					Create_Entities_Locators.workspaceEntitieAdditionalParametersRegex);

		} catch (Exception e) {
			return false;
		}
	}

	public boolean verifyAndScrollElements(String... locators) {
		for (String locator : locators) {
			if (!isDisplayed(locator)) {
				return false;
			}
			scrollingToElement(locator);
			waitForElementVisible(locator);
		}
		return true;
	}

	public boolean Verify_user_able_to_view_Name_Label_as_text_field_Type_Label_as_dropdown_Description_Label_as_a_text_area_Mapped_Intent_Label_as_a_Dropdown_and_Additional_Parameters_optional_Label_as_collapse_and_expand_section()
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
			enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);

			if (!isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !clickIfVisible(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)
					|| !getText(Create_Intent_Locators.intentGeneratedUtteranceText)
							.contains("Please find your utterances here")
					|| !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Create_Intent_Locators.intentAddUtterance)) {
				return false;
			}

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
			if (generatedUtterancesCount != 30 || !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !clickIfVisible(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)
					|| !getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
							.contains("Intent created successfully")
					|| !getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
							.contains("Now you can create intent-related entities")
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !isDisplayed(Generic_Workspace_Locators.EntityPageTitle)
					|| !getText(Generic_Workspace_Locators.EntityPageTitle).contains("Create Entity")
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesTypeDropDown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesTypeDropDown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| !verifyAdditionalParameters()
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesName,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !configureEntityParameters() || !validateEntityFields()
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}

	public boolean entitiesNameSpecialAndAlphaNumericCharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesName);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
		sendKeys(Create_Entities_Locators.workspaceEntitiesName,
				Console_Intent_Entities_Config_Values.EntitiesNameSpecialandAlphaNumericCharacter);
		if (isDisplayed(Create_Entities_Locators.entitySpecialCharacterErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean entitiesNameEmptyCharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesName);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
		sendKeys(Create_Entities_Locators.workspaceEntitiesName,
				Console_Intent_Entities_Config_Values.EntitiesNameSpecialandAlphaNumericCharacter);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
		if (isDisplayed(Create_Entities_Locators.entityEmptyErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean entitiesName50CharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesName);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
		sendKeys(Create_Entities_Locators.workspaceEntitiesName,
				Console_Intent_Entities_Config_Values.EntitiesNameGreaterThan50Character);
		if (isDisplayed(Create_Entities_Locators.entityExceed50CharacterErrorMessage)) {
			clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
			sendKeys(Create_Entities_Locators.workspaceEntitiesName,
					Console_Intent_Entities_Config_Values.EntitiesName50Character);
			if (isElementNotPresent(Create_Entities_Locators.entityExceed50CharacterErrorMessage)) {
				return true;
			}
		}
		return false;
	}

	public boolean entitiesNameMinMaxCharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesName);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
		sendKeys(Create_Entities_Locators.workspaceEntitiesName,
				Console_Intent_Entities_Config_Values.EntitiesNameMinimum2Character);
		if (isDisplayed(Create_Entities_Locators.entity3characterErrorMessage)) {
			clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName);
			sendKeys(Create_Entities_Locators.workspaceEntitiesName,
					Console_Intent_Entities_Config_Values.EntitiesNameMinimum3Character);
			if (isElementNotPresent(Create_Entities_Locators.entity3characterErrorMessage)) {
				return true;
			}
		}
		return false;
	}

	public boolean entitiesDescriptionSpecialAndAlphaNumericCharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesDescription);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
		sendKeys(Create_Entities_Locators.workspaceEntitiesDescription,
				Console_Intent_Entities_Config_Values.EntitiesNameSpecialandAlphaNumericCharacter);
		if (isElementNotPresent(Create_Entities_Locators.entitySpecialCharacterErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean entitiesDescriptionEmptyCharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesDescription);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
		sendKeys(Create_Entities_Locators.workspaceEntitiesDescription,
				Console_Intent_Entities_Config_Values.EntitiesDescription15Character);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
		if (isDisplayed(Create_Entities_Locators.entityDescriptionEmptyErrorMessage)) {
			return true;
		}
		return false;
	}

	public boolean entitiesDescription500CharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesDescription);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
		sendKeys(Create_Entities_Locators.workspaceEntitiesDescription,
				Console_Intent_Entities_Config_Values.EntitiesDescriptionGreaterThan500Character);
		if (isDisplayed(Create_Entities_Locators.entityExceed500CharacterErrorMessage)) {
			clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
			sendKeys(Create_Entities_Locators.workspaceEntitiesDescription,
					Console_Intent_Entities_Config_Values.EntitiesDescription500Character);
			if (isElementNotPresent(Create_Entities_Locators.entityExceed500CharacterErrorMessage)) {
				return true;
			}
		}
		return false;
	}

	public boolean entitiesDescriptionMinMaxCharacterValidation() {
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesDescription);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
		sendKeys(Create_Entities_Locators.workspaceEntitiesDescription,
				Console_Intent_Entities_Config_Values.EntitiesDescriptionLessThanMinimum15Character);
		if (isDisplayed(Create_Entities_Locators.entityDescription15characterErrorMessage)) {
			clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
			sendKeys(Create_Entities_Locators.workspaceEntitiesDescription,
					Console_Intent_Entities_Config_Values.EntitiesDescription15Character);
			if (isElementNotPresent(Create_Entities_Locators.entityDescription15characterErrorMessage)) {
				return true;
			}
		}
		return false;
	}

	public boolean ToVerifyEntitiesNameDescriptionFieldValidations()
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
			enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription);

			if (!isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !clickIfVisible(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)
					|| !getText(Create_Intent_Locators.intentGeneratedUtteranceText)
							.contains("Please find your utterances here")
					|| !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Create_Intent_Locators.intentAddUtterance)) {
				return false;
			}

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

			if (generatedUtterancesCount != 30 || !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !clickIfVisible(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)
					|| !getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
							.contains("Intent created successfully")
					|| !getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
							.contains("Now you can create intent-related entities")
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !isDisplayed(Generic_Workspace_Locators.EntityPageTitle)
					|| !getText(Generic_Workspace_Locators.EntityPageTitle).contains("Create Entity")
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesTypeDropDown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesTypeDropDown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| !verifyAdditionalParameters()
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !entitiesNameMinMaxCharacterValidation() && entitiesName50CharacterValidation()
					|| !entitiesNameSpecialAndAlphaNumericCharacterValidation()
					|| !entitiesNameEmptyCharacterValidation()
					|| !entitiesDescriptionSpecialAndAlphaNumericCharacterValidation()
					|| !entitiesDescriptionEmptyCharacterValidation() || !entitiesDescription500CharacterValidation()
					|| !entitiesDescriptionMinMaxCharacterValidation()
					|| !clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName)
					|| !clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesName,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !configureEntityParameters() || !validateEntityFields()
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}

	public boolean intentTypeDropDownvalidations() {
		String we = "//body";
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

			if (!isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !clickIfVisible(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)
					|| !getText(Create_Intent_Locators.intentGeneratedUtteranceText)
							.contains("Please find your utterances here")
					|| !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Create_Intent_Locators.intentAddUtterance)) {
				return false;
			}

			String[] utterances = Console_Intent_Entities_Config_Values.IntentEMIManual20Utterances.split(";");
			for (String utterance : utterances) {
				sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
				waitForElementVisible(Create_Intent_Locators.intentAddButton);
				clickWhenReady(Create_Intent_Locators.intentAddButton);
			}
			// Step 9: Validate 30 Utterances are Present
			int generatedUtterancesCount = driver
					.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance)).size();

			if (generatedUtterancesCount != 30 || !isDisplayed(Create_Intent_Locators.intentAddButton)
					|| !clickIfVisible(Create_Intent_Locators.intentAddButton)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)
					|| !getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
							.contains("Intent created successfully")
					|| !getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
							.contains("Now you can create intent-related entities")
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !isDisplayed(Generic_Workspace_Locators.EntityPageTitle)
					|| !getText(Generic_Workspace_Locators.EntityPageTitle).contains("Create Entity")
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesTypeDropDown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesName)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesTypeDropDown)
					|| !isDisplayed(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| !getText(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
							.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !verifyAdditionalParameters()
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
					|| driver
							.findElements(
									By.xpath(Create_Entities_Locators.listElementWorkspaceEntitiesMappedIntentRelated))
							.size() != 1
					|| !getText(Create_Entities_Locators.workspaceEntitiesMappedIntentRelated)
							.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !clickIfVisible(we) || !clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName)
					|| !clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesName,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !configureEntityParameters() || !validateEntityFields()
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Exception in intentManualUtterancesAdditionValidations: " + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}

	private boolean createIntent(String intentName, String intentDescription, String utterances) {
		try {
			// Step 1: Click 'Create Intent' button
			if (!clickIfVisible(Create_Intent_Locators.intentCreateButton)) {
				return false;
			}

			// Step 2: Enter Intent Name & Description
			enterIntentDetails(intentName, intentDescription);

			// Step 3: Click 'Generate Utterance' and validate response
			waitForElementVisible(Create_Intent_Locators.intentGenerateUtteranceButton);
			clickWhenReady(Create_Intent_Locators.intentGenerateUtteranceButton);

			if (!validateGeneratedUtteranceText()) {
				return false;
			}

			// Step 4: Add Manual Utterances
			addManualUtterances(utterances);

			// Step 5: Validate total utterances
			if (!validateUtterancesCount()) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	private boolean validateGeneratedUtteranceText() {
		waitForElementVisible(Create_Intent_Locators.intentGeneratedUtteranceText);
		String generatedText = getText(Create_Intent_Locators.intentGeneratedUtteranceText);

		if (!generatedText.contains("Please find your utterances here")) {
			return false;
		}

		return true;
	}

	private void addManualUtterances(String utterances) {
		String[] utteranceArray = utterances.split(";");

		for (String utterance : utteranceArray) {
			sendKeys(Create_Intent_Locators.intentAddUtterance, utterance);
			waitForElementVisible(Create_Intent_Locators.intentAddButton);
			clickWhenReady(Create_Intent_Locators.intentAddButton);
		}
	}

	private boolean validateUtterancesCount() throws InterruptedException, IOException {
		int utterancesCount = driver.findElements(By.xpath(Create_Intent_Locators.ListElementintentGeneratedUtterance))
				.size();

		if (utterancesCount != 30) {
			return false;
		}

		return workspaceStatusMethodWithSkipButton().contains("Ready");
	}

	public String intentCreationMobileRecharge() {
		String workspaceName = "";

		try {
			// Define intent names, descriptions, and utterances
			List<String> intentNames = Arrays
					.asList(Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName);

			List<String> intentDescriptions = Arrays
					.asList(Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentDescription);

			List<String> intentManualUtterances = Arrays
					.asList(Console_Intent_Entities_Config_Values.MobileRecharge_Utterances);

			// Step 1: Navigate to AI Admin and create a workspace
			selectAIAdminMenu();
			workspaceName = workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Create Intents
			for (int i = 0; i < intentNames.size(); i++) {
				if (!createIntent(intentNames.get(i), intentDescriptions.get(i), intentManualUtterances.get(i))) {
				} else {
					loggerInfo("Successfully created intent: " + intentNames.get(i));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return workspaceName;
	}

	public String intentCreationOEM() {
		String workspaceName = "";

		try {
			// Define intent names, descriptions, and utterances
			List<String> intentNames = Arrays.asList(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName);

			List<String> intentDescriptions = Arrays.asList(
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription,
					Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentDescription,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription);

			List<String> intentManualUtterances = Arrays.asList(
					Console_Intent_Entities_Config_Values.EMI_Calculator_Utterances,
					Console_Intent_Entities_Config_Values.MobileRecharge_Utterances,
					Console_Intent_Entities_Config_Values.OrderFood_Utterances);

			// Step 1: Navigate to AI Admin and create a workspace
			selectAIAdminMenu();
			workspaceName = workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Create Intents
			for (int i = 0; i < intentNames.size(); i++) {
				if (!createIntent(intentNames.get(i), intentDescriptions.get(i), intentManualUtterances.get(i))) {
				} else {
					loggerInfo("Successfully created intent: " + intentNames.get(i));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return workspaceName;
	}

	public String intentCreation() {
		String workspaceName = "";

		try {
			// Define intent names, descriptions, and utterances
			List<String> intentNames = Arrays.asList(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
					Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName,
					Console_Intent_Entities_Config_Values.ValidFlightBookingIntentName,
					Console_Intent_Entities_Config_Values.ValidFlightCancellationIntentName,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName);

			List<String> intentDescriptions = Arrays.asList(
					Console_Intent_Entities_Config_Values.ValidEMIIntentDescription,
					Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentDescription,
					Console_Intent_Entities_Config_Values.ValidFlightBookingIntentDescription,
					Console_Intent_Entities_Config_Values.ValidFlightCancellationIntentDescription,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription);

			List<String> intentManualUtterances = Arrays.asList(
					Console_Intent_Entities_Config_Values.EMI_Calculator_Utterances,
					Console_Intent_Entities_Config_Values.MobileRecharge_Utterances,
					Console_Intent_Entities_Config_Values.FlightBooking_Utterances,
					Console_Intent_Entities_Config_Values.FlightCancellation_Utterances,
					Console_Intent_Entities_Config_Values.OrderFood_Utterances);

			// Step 1: Navigate to AI Admin and create a workspace
			selectAIAdminMenu();
			workspaceName = workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Create Intents
			for (int i = 0; i < intentNames.size(); i++) {
				if (!createIntent(intentNames.get(i), intentDescriptions.get(i), intentManualUtterances.get(i))) {
				} else {
					loggerInfo("Successfully created intent: " + intentNames.get(i));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return workspaceName;
	}

	public boolean createEntity(String entityName, String entityDescription, String intentName)
			throws InterruptedException, IOException {
		enterEntityDetails(entityName, entityDescription, intentName);

		if (!selectEntityType(intentName) || !configureEntityParameters() || !validateEntityFields()) {
			loggerError("Entity configuration failed for: " + entityName);
			return false;
		}

		if (!workspaceStatusMethodForEntities().contains("Ready")) {
			loggerError("Entity workspace is not ready.");
			return false;
		}

		return true;
	}

	private boolean validateAndEditEntity(String workspaceName, String intentName, String entityName) {
		selectAIAdminMenu();
		searchWorkspace(workspaceName);
		waitForAndClick(tabSelection("Entities"));

		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, intentName));

		if (!isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, entityName))) {
			loggerError("Entity " + entityName + " not found in Intent: " + intentName);
			return false;
		}

		// Edit Entity
		clickWhenReady(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon, entityName));
		waitForElementVisible(Create_Entities_Locators.workspaceEntitiesDescription);
		clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription);
		enterText(Create_Entities_Locators.workspaceEntitiesDescription,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1 + " Updated");

		return true;
	}

	private boolean validateEntityMappingForMobileRecharge(String workspaceName)
			throws InterruptedException, IOException {
		if (!selectEntityType(Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName)
				|| !workspaceStatusMethodForEntities().contains("Ready")) {
			return false;
		}

		selectAIAdminMenu();
		searchWorkspace(workspaceName);
		waitForAndClick(tabSelection("Entities"));

		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName));

		return isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1));
	}

	private boolean validateEntityMappingForGlobal(String workspaceName) throws InterruptedException, IOException {
		selectAIAdminMenu();
		searchWorkspace(workspaceName);
		waitForAndClick(tabSelection("Entities"));

		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName));

		if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
				&& verifyUserCanEditEntitiesWithAllValues(workspaceName,
						Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName,
						Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
						Create_Entities_Locators.workspaceEntitiesDescription,
						Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
						Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)) {
			return true;
		}
		return false;
	}

	public boolean mappedIntentDropdownValidations() throws InterruptedException, IOException {
		// Step 1: Create Intent and get Workspace Name
		String workspaceName = intentCreation();
		if (workspaceName.isEmpty()) {
			loggerError("Workspace creation failed.");
			return false;
		}

		// Step 2: Navigate to Entities Tab and Create Entity
		navigateToEntitiesTab();
		if (!clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)) {
			loggerError("Create Entity button not found.");
			return false;
		}

		if (!createEntity(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
				|| !validateAndEditEntity(workspaceName, Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
						Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1)
				|| !validateEntityMappingForMobileRecharge(workspaceName)
				|| !validateEntityMappingForGlobal(workspaceName)) {
			return false;
		}

		return true;
	}

	public boolean validateElementsEquality(List<WebElement> elements, List<String> elementsSplit) {
		if (elements.size() != elementsSplit.size()) {
			System.out.println("Size mismatch: elements size = " + elements.size() + ", elementsSplit size = "
					+ elementsSplit.size());
			return false;
		}

		for (int i = 0; i < elements.size(); i++) {
			String elementText = elements.get(i).getText().trim();
			String expectedText = elementsSplit.get(i).trim();

			if (!elementText.equals(expectedText)) {
				System.out.println("Mismatch at index " + i + ": expected '" + expectedText + "', but found '"
						+ elementText + "'");
				return false;
			}
		}

		return true;
	}

	public static boolean areListsEqual(List<String> list1, List<String> list2) {
		// Check if both lists have the same size
		if (list1.size() != list2.size()) {
			return false;
		}

		// Check if both lists contain the same elements in the same order
		return list1.equals(list2);
	}

	/**
	 * Validates if the displayed UI elements match the expected values.
	 *
	 * @param workspaceName  The name of the workspace to search.
	 * @param expectedValues A comma-separated string of expected values.
	 * @return true if elements match, false otherwise.
	 */
	public boolean validateUIElements(String workspaceName, String expectedValues) {

		List<String> elementInUI = new ArrayList<String>();

		selectAIAdminMenu();

		searchWorkspace(workspaceName);

		// Navigate to Entities Tab
		waitForAndClick(tabSelection("Entities"));

		// Click on the required entity
		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName));

		// Check if the entity is displayed
		if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
				&& waitForAndClick(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
						Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
				&& isDisplayed(
						Create_Entities_Locators.listElementWorkspaceEntitieAdditionalParametersSampleValuesSizeInReadOnlyMode)) {

			// Fetch list of elements from the UI
			List<WebElement> elements = driver.findElements(By.xpath(
					Create_Entities_Locators.listElementWorkspaceEntitieAdditionalParametersSampleValuesSizeInReadOnlyMode));
			for (WebElement we : elements) {
				elementInUI.add(we.getText());
			}

			// Convert expected values to a list
			List<String> elementsSplit = Arrays.asList(expectedValues.split(","));

			boolean isValid = areListsEqual(elementInUI, elementsSplit);
			// Validate if UI elements match expected values
			// boolean isValid = validateElementsEquality(elements, elementsSplit);

			return isValid;
		}

		return false; // Return false if entity is not found
	}

	public boolean editEntites(String workspaceName) throws InterruptedException, IOException {

		selectAIAdminMenu();

		searchWorkspace(workspaceName);

		waitForAndClick(tabSelection("Entities"));
		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName));

		if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))) {

			clickWhenReady(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon,
					Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1));

			waitForElementVisible(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);

			if (!driver.findElement(By.xpath(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown))
					.getAttribute("aria-expanded").equalsIgnoreCase("true")) {
				clickWhenReady(Create_Entities_Locators.workspaceEntitieAdditionalParametersDropdown);
			}

			if (deleteParametersSampleValues() && workspaceStatusMethodForEntities().contains("Ready")) {

				selectAIAdminMenu();

				searchWorkspace(workspaceName);

				// Navigate to Entities Tab
				waitForAndClick(tabSelection("Entities"));

				// Click on the required entity
				clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
						Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName));

				// Check if the entity is displayed
				if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
						Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
						&& waitForAndClick(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
								Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))) {

					// Fetch list of elements from the UI
					List<WebElement> elements = driver.findElements(By.xpath(
							Create_Entities_Locators.listElementWorkspaceEntitieAdditionalParametersSampleValuesSizeInReadOnlyMode));

					if (elements.size() == 0) {
						return true;
					}
				}
			}
		}
		return false;
	}

	/**
	 * Validates if the displayed UI elements match the expected values.
	 *
	 * @param workspaceName  The name of the workspace to search.
	 * @param expectedValues A comma-separated string of expected values.
	 * @return true if elements match, false otherwise.
	 */
	public boolean validateUIElementsWithEmptySampleValues(String workspaceName, String expectedValues) {

		selectAIAdminMenu();

		searchWorkspace(workspaceName);

		// Navigate to Entities Tab
		waitForAndClick(tabSelection("Entities"));

		// Click on the required entity
		clickWhenReady(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName));

		// Check if the entity is displayed
		if (isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
				Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
				&& waitForAndClick(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
						Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))) {

			// Fetch list of elements from the UI
			List<WebElement> elements = driver.findElements(By.xpath(
					Create_Entities_Locators.listElementWorkspaceEntitieAdditionalParametersSampleValuesSizeInReadOnlyMode));

			// Convert expected values to a list
			List<String> elementsSplit = Arrays.asList(expectedValues.split(","));

			// Validate if UI elements match expected values
			boolean isValid = validateElementsEquality(elements, elementsSplit);

			return isValid;
		}

		return false; // Return false if entity is not found
	}

	public boolean validateUIElementsAcceptedValuesFields(String enteredAcceptedValues, String acceptedValuesXpath) {

		List<WebElement> elementsSplit = driver.findElements(By.xpath(acceptedValuesXpath));

		List<String> acceptedValues = new ArrayList<>(Arrays.asList(enteredAcceptedValues.split(",")));

		// Validate if UI elements match expected values
		boolean isValid = validateElementsEquality(elementsSplit, acceptedValues);

		return isValid;
	}

	public boolean addingMultipleAddValues() {
		int count = 0;
		Random random = new Random(); // Random instance for generating random values

		while (count <= 10) {
			count++;

			if (clickIfVisible(Create_Entities_Locators.entityAddValues)) {
				// Generating dynamic values for root and accepted values
				String rootValue = "Root_" + count + "_" + randomString(5);
				String acceptedValue = "Accepted_" + count + "_" + randomString(8);

				waitForAndEnterText("//input[@name='entityExtendedValues." + count + ".name']", rootValue);
				waitForAndEnterText("//input[@name='entityExtendedValues." + count
						+ ".name']/ancestor::div[contains(@class, 'styles_root_value_container')]/following-sibling::div//input[@placeholder='Max 30 characters allowed']",
						acceptedValue);
			} else {
				String rootValue = "Root_" + count + "_" + randomString(5);
				String acceptedValue = "Accepted_" + count + "_" + randomString(8);

				waitForAndEnterText(Create_Entities_Locators.entityRootValueInput, rootValue);
				waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput, acceptedValue);
			}
		}
		return true;
	}

	// Helper method to generate a random string of given length
	private String randomString(int length) {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder sb = new StringBuilder();
		Random random = new Random();

		for (int i = 0; i < length; i++) {
			sb.append(chars.charAt(random.nextInt(chars.length())));
		}
		return sb.toString();
	}

	public boolean deleteAllDisplayedIcons(String deleteIconXpath) {
		List<WebElement> deleteIcons = driver.findElements(By.xpath(deleteIconXpath));

		if (deleteIcons.isEmpty()) {
			return false; // No delete icons found, nothing to delete
		}

		while (!deleteIcons.isEmpty()) { // Keep deleting as long as icons exist
			for (WebElement deleteIcon : deleteIcons) {
				if (deleteIcon.isDisplayed()) {
					deleteIcon.click();
					waitForElementsToUpdate(); // Wait for UI to refresh
				}
			}
			deleteIcons = driver.findElements(By.xpath(deleteIconXpath)); // Refresh list
		}

		// Confirm all icons are deleted
		return driver.findElements(By.xpath(deleteIconXpath)).isEmpty();
	}

	// Helper method to wait for UI updates (Adjust as needed)
	private void waitForElementsToUpdate() {
		try {
			Thread.sleep(1000); // Short delay (use WebDriverWait for production)
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public boolean additionalParametersValidations() throws InterruptedException {
		try {
			String workspaceName = "";

			// Step 1: Navigate to AI Admin and create a workspace
			selectAIAdminMenu();
			workspaceName = workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Create Intents

			if (!createIntent(Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription,
					Console_Intent_Entities_Config_Values.OrderFood_Utterances)) {

			}

			if (workspaceName.isEmpty()) {
				loggerError("Workspace creation failed.");
				return false;
			}

			// Step 2: Navigate to Entities Tab and Create Entity
			navigateToEntitiesTab();
			if (!clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !configureEntityParametersValidations()
					|| !validateUIElements(workspaceName,
							"abzka aldjbvajl aldnbla la bna" + "," + "14235678tDSZFXGFCiuhgvgcfr4635")
					|| !editEntites(workspaceName)
					|| !searchAndEditEntitiesTillAdditionalParameterSection(workspaceName,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1)
					|| !validateEntityFields()
					|| !validateTooltip(Create_Entities_Locators.entityValidationIButton,
							"Provide validations for the Entity to ensure input provided by the user is accurate.")
					|| !validateTooltip(Create_Entities_Locators.entityExtendedLabelIButton,
							"Provide extended values for some specific words. These values give additional information and provide more context.")
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput,
							"The quick brown fox jumps high")
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput,
							"The quick brown fox jumps so high")
					|| !isDisplayed(Create_Entities_Locators.entityRootValueInputMaximumCharacterErrorMessage)
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput,
							"76^%^(*(*^%*$&*(_*&*^$#%^*&(*")
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput,
							"76785TYFGCH GUIBJGYbhi HUVBUI")
					|| !waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput,
							"asfl TYHGYH albambklaslfbnalng")
					|| !clearTextBoxInActions(Create_Entities_Locators.entityRootValueInput)
					|| !isDisplayed(Create_Entities_Locators.entityRootValueInputEmptyErrorMessage)
					|| !deleteParametersSampleValues()
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput, "     ")
					|| !isDisplayed(Create_Entities_Locators.entityRootValueInputEmptyErrorMessage)
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput,
							"The quick brown fox jumps so high")
					|| !waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput,
							"asfl TYHGYH albambklaslfbnalng")
					|| !waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput,
							"Hello TYHGYH albambklaslfbnaln")
					|| !validateUIElementsAcceptedValuesFields(
							"asfl TYHGYH albambklaslfbnalng" + "," + "Hello TYHGYH albambklaslfbnaln",
							Create_Entities_Locators.listElementEntityAcceptedValuesSize)
					|| !waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput,
							"^%&$ TYHGYH ^&%$#%@bklaslfbnalng")
					|| !waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput,
							"456 TYHGYH ^&%$#%@bklaslfbnalng")
					|| !isDisplayed(Create_Entities_Locators.entityAddValues) || !addingMultipleAddValues()
					|| !deleteAllDisplayedIcons(Create_Entities_Locators.entityAddValuesDeleteButton)
					|| !isDisplayed(Create_Entities_Locators.entityRegexLabel)
					|| !waitForAndEnterText(Create_Entities_Locators.entityRegexLabelInput, "[def]")
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !searchAndEditEntitiesTillAdditionalParameterSection(workspaceName,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitieAdditionalParametersSampleValues,
							"Books open doors to new worlds")
					|| !waitForAndEnterText(Create_Entities_Locators.entityRootValueInput,
							"The quick brown fox jumps so high")
					|| !waitForAndEnterText(Create_Entities_Locators.entityAcceptedValueInput,
							"The quick brown fox jumps so high")
					|| !addingMultipleAddValues() || !isDisplayed(Create_Entities_Locators.entityRegexLabel)
					|| !waitForAndEnterText(Create_Entities_Locators.entityRegexLabelInput, "[GHI]")
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean backButtonClicked() {
		if (!clickIfVisible(Create_Entities_Locators.backButtonIcon)) {
			loggerError("Create Entity button not found.");
			return false;
		}
		return true;
	}

	public boolean verifyUserCanEditEntities(String entitiesDescriptionXpath, String entitiesDescriptionValues,
			String assosiatedDropdownValues) throws InterruptedException, IOException {
		boolean status = false;

		try {

			waitForElementVisible(entitiesDescriptionXpath);
			clearTextBoxInActions(entitiesDescriptionXpath);
			enterText(entitiesDescriptionXpath, entitiesDescriptionValues + " Updated");

			selectEntityTypeglobal(Create_Entities_Locators.workspaceEntitiesAssociatedIntentsDropDownValues,
					assosiatedDropdownValues);

			if (configureEntityParametersOnEdit() && validateEntityFieldsEdit()) {
				status = true;
			}

			if (workspaceStatusMethodForEntities().contains("Ready")) {
				status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public boolean entitiesIntentTypeValidations() throws InterruptedException, IOException {
		try {
			String workspaceName = "";

			// Step 1: Navigate to AI Admin and create a workspace
			selectAIAdminMenu();
			workspaceName = workspaceCreation();
			navigateToIntentsTab();

			// Step 2: Create Intents

			if (!createIntent(Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription,
					Console_Intent_Entities_Config_Values.OrderFood_Utterances)) {

			}

			// Step 2: Navigate to Entities Tab and Create Entity
			navigateToEntitiesTab();

			if (!enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName) || !backButtonClicked()
					|| !isDisplayed(Create_Entities_Locators.unsavedChanges)
					|| !isDisplayed(Create_Entities_Locators.unsavedChangesNoButton)
					|| !isDisplayed(Create_Entities_Locators.unsavedChangesYesButton)
					|| !clickIfVisible(Create_Entities_Locators.unsavedChangesNoButton) || !backButtonClicked()
					|| !isDisplayed(Create_Entities_Locators.unsavedChangesYesButton)
					|| !clickIfVisible(Create_Entities_Locators.unsavedChangesYesButton)
					|| !isDisplayed(Create_Entities_Locators.list_Of_Entities)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !createEntity(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !isDisplayed(Create_Entities_Locators.list_Of_Entities)
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Entities_Locators.intentRelatedEntities,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Entity"))
					|| !isDisplayed(Create_Entities_Locators.editEntitiesIsInDisabledStatus)
					|| !verifyUserCanEditEntities(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1 + "Updated",
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !isDisplayed(getDynamicXPath(Create_Entities_Locators.globalEntities,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	public boolean selectAllIntentInGlobalType(String locator) {
		try {
			// Wait until at least one element is visible
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			List<WebElement> intentList = wait
					.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(locator)));

			// Check if the list is empty
			if (intentList.isEmpty()) {
				System.out.println("No intents found with the given XPath: " + locator);
				return false;
			}
			// Click on each intent
			for (WebElement intent : intentList) {
				intent.click();
			}
			WebElement body = driver.findElement(By.xpath("//body"));
			body.click();
			return true; // Return true if all clicks are successful

		} catch (TimeoutException e) {
			System.out.println("Timeout: No elements found with XPath: " + locator);
		} catch (Exception e) {
			System.out.println("Exception occurred: " + e.getMessage());
		}

		return false; // Return false if any issue occurs
	}

	public boolean compareIntents(List<String> extractedIntents) {
		// Define the expected list of intents
		List<String> expectedIntents = Arrays.asList("Order_Food", "Flight_Cancellation", "Flight_Booking",
				"mobile_recharge", "emi_calculator");

		// Compare both lists ignoring order
		return new HashSet<>(extractedIntents).equals(new HashSet<>(expectedIntents));
	}

	public List<String> getAssociatedIntents() {
		try {

			// Locate the element containing the intents
			WebElement intentElement = driver.findElement(By.xpath(
					"//div[@data-testid='ai_autobot_associated_intents_wrapper']//p[@data-testid='ai_autobot_associated_intents']"));

			// Extract the text
			String intentText = intentElement.getText();

			// Split by comma, trim spaces, and return the list
			return Arrays.stream(intentText.split(",")).map(String::trim).collect(Collectors.toList());

		} catch (NoSuchElementException e) {
			System.out.println("Element not found: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Exception occurred: " + e.getMessage());
		}

		return Collections.emptyList(); // Return an empty list in case of failure
	}

	public boolean intentRelatedToGlobalReletedValidations() throws InterruptedException, IOException {
		try {
			String workspaceName = "";

			// Step 1: Navigate to AI Admin and create a workspace
			selectAIAdminMenu();
			workspaceName = intentCreation();

			// Step 2: Navigate to Entities Tab and Create Entity
			navigateToEntitiesTab();

			if (!enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(Create_Entities_Locators.list_Of_Entities)
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Entities_Locators.intentRelatedEntities,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Entity"))
					|| !isDisplayed(Create_Entities_Locators.editEntitiesIsInDisabledStatus)
					|| !verifyUserCanEditEntities(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1 + "Updated",
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !isDisplayed(getDynamicXPath(Create_Entities_Locators.globalEntities,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Entity"))
					|| !isDisplayed(Create_Entities_Locators.editEntitiesIntentTypeGlobalDisabledStatus)
					|| !waitForElementvisible(Create_Entities_Locators.workspaceEntitiesAssociatedIntents)
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesAssociatedIntents)
					|| !isDisplayed(Create_Entities_Locators.editEntitiesIntentTypeGlobalSelectFirstIntents)
					|| !clickIfVisible(Create_Entities_Locators.editEntitiesIntentTypeGlobalSelectFirstIntents)
					|| !selectAllIntentInGlobalType(
							Create_Entities_Locators.editEntitiesIntentTypeGlobalSelectAllIntents)
					|| !workspaceStatusMethodForEntities().contains("Ready")
					|| !isDisplayed(getDynamicXPath(Create_Entities_Locators.globalEntities,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Entities_Locators.globalEntities,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1))
					|| !compareIntents(getAssociatedIntents())
					|| !enterEntityDetails(Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesName1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodEntitiesDescription1,
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Create_Entities_Locators.entityExistErrorToastMessage)) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}

	public boolean createIntentFirstMessage() throws InterruptedException, IOException {

		try {
			String workspaceName = "";
			selectAIAdminMenu();
			workspaceName = workspaceCreation();
			navigateToEntitiesTab();
			if (!isDisplayed(Create_Entities_Locators.entityCreateIntentFirst)
					|| !isDisplayed(Create_Entities_Locators.entityCreateIntentFirstPromptWithCancelButton)
					|| !isDisplayed(Create_Entities_Locators.entityCreateIntentFirstPromptWithCreateIntentButton)
					|| !clickIfVisible(Create_Entities_Locators.entityCreateIntentFirstPromptWithCreateIntentButton)
					|| !isDisplayed(Create_Intent_Locators.IntentHomePageWelcomeMessage)) {
				return false;
			}
			return true;
		} catch (InterruptedException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}
