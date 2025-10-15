package com.automation.pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.UnTrain_Intent_Locators;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class UntrainingIntentPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public UntrainingIntentPage(WebDriver driver) {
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

	public boolean clickOnDeleteIconNextToIntent() {
		for (WebElement We : driver
				.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesDeleteIconList))) {
			scrollingToElement(We);
			We.click();
		}
		return true;
	}

	public boolean clickOnUndoIconNextToIntent() {
		for (WebElement We : driver
				.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))) {
			scrollingToElement(We);
			We.click();
		}
		return true;
	}

	public boolean createIntentButtonvalidations() {
		try {
			selectAIAdminMenu();
			workspaceCreation("UnTrain_Intents");
			navigateToIntentsTab();
			if (!isDisplayed(Create_Intent_Locators.intentCreateButton)
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !isDisplayed(Create_Intent_Locators.intentNameField)
					|| !isDisplayed(Create_Intent_Locators.intentLabelDescription)
					|| !enterIntentDetails(Console_Intent_Entities_Config_Values.ValidEMIIntentName,
							Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)
					|| !isDisplayed(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !clickIfVisible(Create_Intent_Locators.intentGenerateUtteranceButton)
					|| !isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)
					|| !getText(Create_Intent_Locators.intentGeneratedUtteranceText)
							.contains("Please find your utterances here")
					|| !isDisplayed(Create_Intent_Locators.intentAddButton) || !addUtterances()
					|| !(driver
							.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesDeleteIconList))
							.size() == 20)
					|| !clickOnDeleteIconNextToIntent()
					|| !(driver.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))
							.size() == 20)
					|| !clickOnUndoIconNextToIntent()
					|| !(driver
							.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesDeleteIconList))
							.size() == 20)
					|| !clickOnDeleteIconNextToIntent()
					|| !(driver.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))
							.size() == 20)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopup)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !clickIfVisible(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !(driver.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))
							.size() == 20)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopup)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !clickIfVisible(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptText)
					|| !getText(Generic_Workspace_Locators.intentSuccessMessagePromptText)
							.contains("Intent created successfully")
					|| !getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
							.contains("Now you can create intent-related entities")
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !workspaceStatus().contains("Ready") || !isDisplayed(Create_Intent_Locators.intentHomeMessage)
					|| !getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")
					|| !getText(Create_Intent_Locators.intentFaqTitle)
							.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !getText(Create_Intent_Locators.intentDescriptionSubTitle)
							.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Error in verifyUserCanViewCreateIntentButton: " + e.getMessage());
		}
		return false;
	}

	public boolean createEditIntentButtonvalidations() {
		try {
			if (!clickIfVisible(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
					Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Intent"))
					|| !validateTooltip(Create_Intent_Locators.edit_Intent_I_Label,
							"Edit the Intent by simply changing the description to align with the user's new objective.")
					|| !isDisplayed(Create_Intent_Locators.intentNameField)
					|| !isDisplayed(Create_Intent_Locators.intentLabelDescription)
					|| !clickIfVisible(Create_Intent_Locators.intentDescriptionField)
					|| !clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentDescription + " Editied")
					|| !isDisplayed(Create_Intent_Locators.intentRegeneratedUtteranceButton)
					|| !clickIfVisible(Create_Intent_Locators.intentRegeneratedUtteranceButton)
					|| !waitForElementInvisible(Create_Intent_Locators.intentGeneratingUtteranceProgressMessage)
					|| !isDisplayed(Create_Intent_Locators.intentGeneratedUtteranceText)
					|| !getText(Create_Intent_Locators.intentGeneratedUtteranceText)
							.contains("Please find your utterances here")
					|| !isDisplayed(Create_Intent_Locators.intentAddButton) || !addUtterances()
					|| !(driver
							.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesDeleteIconList))
							.size() == 20)
					|| !clickOnDeleteIconNextToIntent()
					|| !(driver.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))
							.size() == 20)
					|| !clickOnUndoIconNextToIntent()
					|| !(driver
							.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesDeleteIconList))
							.size() == 20)
					|| !clickOnDeleteIconNextToIntent()
					|| !(driver.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))
							.size() == 20)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopup)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !clickIfVisible(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !(driver.findElements(By.xpath(UnTrain_Intent_Locators.listElementIntentUtterancesUndoIconList))
							.size() == 20)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopup)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupCancelButton)
					|| !isDisplayed(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !clickIfVisible(UnTrain_Intent_Locators.saveTrainDeletionConfirmationPopupConfirmButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentUpdatedSuccessMessagePromptText)
					|| !getText(Generic_Workspace_Locators.intentUpdatedSuccessMessagePromptText)
							.contains("Intent updated successfully")
					|| !getText(Generic_Workspace_Locators.intentSuccessSubTextMessagePromptText)
							.contains("Now you can create intent-related entities")
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !isDisplayed(Generic_Workspace_Locators.intentSuccessMessagePromptTextCreateEntityButton)
					|| !clickIfVisible(Generic_Workspace_Locators.intentSuccessMessagePromptTextSkipButton)
					|| !workspaceStatus().contains("Ready") || !isDisplayed(Create_Intent_Locators.intentHomeMessage)
					|| !getText(Create_Intent_Locators.intentHomeMessage).contains("List of Intents")
					|| !getText(Create_Intent_Locators.intentFaqTitle)
							.contains(Console_Intent_Entities_Config_Values.ValidEMIIntentName)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			System.err.println("Error in verifyUserCanViewCreateIntentButton: " + e.getMessage());
		}
		return false;
	}
}
