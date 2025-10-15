package com.automation.pages;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Training_Audit_Locators;
import com.automation.locators.Validate_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class WorkspaceAuditConsumptionAIExportPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();
	String globalWorkspaceName = "";
	CreateEntitiesPage entityPage = new CreateEntitiesPage(driver);

	public WorkspaceAuditConsumptionAIExportPage(WebDriver driver) {
		super(driver);
	}

	public boolean To_verify_user_able_to_track_the_training_history_per_workspace()
			throws InterruptedException, IOException {
		try {
			String WorkspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, WorkspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, WorkspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_training_audit_would_consists_of_1_Workspace_Creation_Deletion_2_Intent_Entity_Creation_Deletion_3_Content_Update_Deletion_4_Settings_Update()
			throws InterruptedException, IOException {
		String workspaceName = "";
		try {
			workspaceName = workspaceCreation("WS_Audits");
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Content")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Content Added")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Intent")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Intent Added")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentDescription + " Editied")
					|| !workspaceStatusMethodForUpdateWithSkipButton().contains("Ready")) {
				return false;
			}

			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Intent")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Intent Edited")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesName,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !entityPage.configureEntityParameters() || !entityPage.validateEntityFields()
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}

			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Entity")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Entity Added")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Entity"))
					|| !isDisplayed(Create_Entities_Locators.editEntitiesIsInDisabledStatus)
					|| !entityPage.verifyUserCanEditEntities(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1 + "Updated",
							Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Entity")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Entity Edited")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Training_Audit_Locators.contentTabEditContent)
					|| !clickIfVisible(Training_Audit_Locators.contentTabEditContent)) {
				return false;
			}

			for (WebElement we : driver
					.findElements(By.xpath(Training_Audit_Locators.listElementTrainingAuditWorkspaceFilesDeleteIcon))) {
				we.click();
			}

			if (!workspaceStatusMethodWithDeletionPopup().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Content")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails)
							.contains("Content Edited")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Button)
//					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Button)
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
							"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Settings")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails)
							.contains("Settings Updated")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("NA")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean To_verify_user_able_to_view_Monitoring_section_on_Workspace_listing_page()
			throws InterruptedException, IOException {
		String workspaceName = "";
		try {
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.teach_Add_Utterances_Field,
							"What is the purpose of Gupshups Conversational AI?")
					|| !isDisplayed(Training_Audit_Locators.teach_Utterance_Added_SuccessFully_Message)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_filters_options_like_Date_Workspace_Training_Status_()
			throws InterruptedException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Date_Picker)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Select_Workspace)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Training_Status)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_workspace_dropdown_() throws InterruptedException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Date_Picker)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Select_Workspace)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Select_Workspace)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Select_Workspace_Select_All_Option)
					|| !clickOnESC()) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_Training_status_dropdown() throws InterruptedException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Training_Status)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Training_Status)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Select_Workspace_Select_All_Option)
					|| !clickOnESC()) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

//	public boolean To_verify_user_able_to_view_the_Retention_Period_of_data() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Retention_Period_for_Last_90_Days_OR_top_1000_rows()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Refresh_Rate_on_Adding_a_value_in_table_on_each_training_completion()
//			throws InterruptedException, IOException {
//		return false;
//	}
//

	public int getRowCount(String fileName) {
		String csvFile = System.getProperty("user.dir") + "/Downloads/" + fileName;
		String line;
		int rowCount = 0;
		try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
			while ((line = br.readLine()) != null) {
				rowCount++;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return rowCount;
	}

	public boolean To_verify_user_able_to_view_the_Data_present_in_the_table_will_be_exported_in_csv_format()
			throws InterruptedException, IOException {
		String text = "";
		String fileName = "";
		int UI_Row_Counts;
		int exported_Row_Counts;
		boolean status = false;
		fileName = "Automated" + textGenerator();
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)) {
				return false;
			}

			String[] ui = getText(Training_Audit_Locators.Export_Summary_Results_Counts).split(" of ");

			if (!isDisplayed(Training_Audit_Locators.training_Audit_Export_Button)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Export_Button)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_Popup_Header)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Export_Popup_Header)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_File_Name)
					|| !waitForAndEnterText(Training_Audit_Locators.training_Audit_Export_File_Name, fileName)) {
				return false;
			}

			WebElement checkbox = driver.findElement(By.xpath("//input[@value='all']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", checkbox);

			if (!isDisplayed(Training_Audit_Locators.Export_Summary_Export_Button)
					|| !clickIfVisible(Training_Audit_Locators.Export_Summary_Export_Button)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.exportSummaryDownloadIcon, fileName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.exportSummaryDownloadIcon, fileName))
					|| !isDisplayed(Training_Audit_Locators.Export_Summary_Notification_Message)) {
				return false;
			}

			status = getTheFileFromPath(fileName + ".csv");
			exported_Row_Counts = getRowCount(fileName + ".csv");
			removeTheFileFromPath(fileName + ".csv");
			UI_Row_Counts = Integer.parseInt(ui[1]);
			if (exported_Row_Counts - 1 == UI_Row_Counts) {
				status = true;
			}
			return status;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_AI_Admin_Monitoring_tab() throws InterruptedException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Summary_Side_Hug()
			throws InterruptedException, IOException, ParseException {
		try {
			String[] date = null;
			String workspaceName = "";
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.teach_Add_Utterances_Field,
							"What is the purpose of Gupshups Conversational AI?")
					|| !isDisplayed(Training_Audit_Locators.teach_Utterance_Added_SuccessFully_Message)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.trainingAuditSideHugSummaryAuditInfo)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Date)) {
				return false;
			}

			date = getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Date).split(",");

			if (!isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info_Download_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info_Download_Icon)
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)) {
				return false;
			}

			System.out.println("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv");
			if (getTheFileFromPath("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv")) {
				removeTheFileFromPath("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv");
			}
			return true;
		} catch (InterruptedException e) {
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		} catch (ParseException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Export_functionality_on_Teach_for_utterances()
			throws InterruptedException, IOException {
		try {
			String workspaceName = "";
			String fileName = "Automated" + textGenerator();
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.teach_Add_Utterances_Field,
							"What is the purpose of Gupshups Conversational AI?")
					|| !isDisplayed(Training_Audit_Locators.teach_Utterance_Added_SuccessFully_Message)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_Button)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Export_Button)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_Popup_Header)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Export_Popup_Header)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_File_Name)
					|| !waitForAndEnterText(Training_Audit_Locators.training_Audit_Export_File_Name, fileName)) {
				return false;
			}

			WebElement checkbox = driver.findElement(By.xpath("//input[@value='all']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", checkbox);

			if (!isDisplayed(Training_Audit_Locators.Export_Summary_Export_Button)
					|| !clickIfVisible(Training_Audit_Locators.Export_Summary_Export_Button)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.exportSummaryDownloadIcon, fileName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.exportSummaryDownloadIcon, fileName))
					|| !isDisplayed(Training_Audit_Locators.Export_Summary_Notification_Message)) {
				return false;
			}

			if (getTheFileFromPath(fileName + ".csv")) {
				removeTheFileFromPath(fileName + ".csv");
			}
			return true;
		} catch (InterruptedException e) {
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Export_functionality_on_Training_Date_Audit_for_utterances()
			throws InterruptedException, IOException {
		String fileName = "";
		int UI_Row_Counts;
		boolean status = false;
		int exported_Row_Counts;
		try {
			fileName = "Automated" + textGenerator();
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)) {
				return false;
			}

			String[] ui = getText(Training_Audit_Locators.Export_Summary_Results_Counts).split(" of ");

			if (!isDisplayed(Training_Audit_Locators.training_Audit_Export_Button)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Export_Button)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_Popup_Header)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Export_Popup_Header)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Export_File_Name)
					|| !waitForAndEnterText(Training_Audit_Locators.training_Audit_Export_File_Name, fileName)) {
				return false;
			}

			WebElement checkbox = driver.findElement(By.xpath("//input[@value='all']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", checkbox);

			if (!isDisplayed(Training_Audit_Locators.Export_Summary_Export_Button)
					|| !clickIfVisible(Training_Audit_Locators.Export_Summary_Export_Button)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.exportSummaryDownloadIcon, fileName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.exportSummaryDownloadIcon, fileName))
					|| !isDisplayed(Training_Audit_Locators.Export_Summary_Notification_Message)) {
				return false;
			}

			if (getTheFileFromPath(fileName + ".csv")) {
				exported_Row_Counts = getRowCount(fileName + ".csv");
				removeTheFileFromPath(fileName + ".csv");
				UI_Row_Counts = Integer.parseInt(ui[1]);
				if (exported_Row_Counts - 1 == UI_Row_Counts) {
					status = true;
				}
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_filters() throws InterruptedException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Date_Picker)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Select_Workspace)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Training_Status)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_training_logs()
			throws InterruptedException, IOException, ParseException {
		boolean status = false;
		try {
			String[] date = null;
			String workspaceName = "";
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.teach_Add_Utterances_Field,
							"What is the purpose of Gupshups Conversational AI?")
					|| !isDisplayed(Training_Audit_Locators.teach_Utterance_Added_SuccessFully_Message)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
							.contains("Success")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Details)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Details)
							.contains("Data Added")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Added)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Added).contains("Yes")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Edited_Deleted)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Edited_Deleted)
							.contains("No")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Answer_Text_Field)
					|| !clearSelectAllTextBoxInActions(Training_Audit_Locators.teach_Answer_Text_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.teach_Answer_Text_Field,
							"Im sorry but I dont know the answer to that question updated.")
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Edited"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Edited"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
							.contains("Success")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Details)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Details)
							.contains("Data Edited")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Added)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Added).contains("No")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Edited_Deleted)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Utterance_Edited_Deleted)
							.contains("Yes")
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Date)) {
				return false;
			}

			date = getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Date).split(",");
			if (!isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info_Download_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info_Download_Icon)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)) {
				return false;
			}

			System.out.println("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv");
			status = getTheFileFromPath("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv");
			Thread.sleep(500);
			List<String> teachData = readCSV("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv");
			for (String val : teachData) {
				if (val.contains("Im sorry but I dont know the answer to that question updated.")) {
					status = true;
					break;
				}
			}
			removeTheFileFromPath("teach_" + workspaceName + "_" + date_Format_Changer(date[0]) + ".csv");
			return status;
		} catch (InterruptedException e) {
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		} catch (ParseException e) {
			e.printStackTrace();
			return false;
		}
	}

	// To_verify_user_able_to_view_Workspace_Audit_Logs_Table_with_following_options_Sr_No_Workspace_Name_Date_Time_Module_Training_Details_Training_Status_Trained_by_Workspace_Status_Time_Taken
	public boolean To_verify_user_able_to_view_workspace_Audit_Logs_Table() throws InterruptedException, IOException {
		String trainingAuditWorkspaceHeader = "";
		boolean status = false;
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)) {
				return false;
			}

			for (WebElement header : driver
					.findElements(By.xpath(Training_Audit_Locators.listElementTrainingHeaderName))) {
				trainingAuditWorkspaceHeader += header.getText() + "|";
			}
			if (trainingAuditWorkspaceHeader.contains(
					"S.No|Workspace Name|Date & Time|Module|Training Details|Training Status|Workspace Status|Time Taken|")) {
				status = true;
			}
			return status;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_if_user_updated_the_workspace_name_it_will_reflect_on_all_past_New_data()
			throws InterruptedException, IOException {
		String workspaceName = "";
		try {
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !waitForAndSendText(Training_Audit_Locators.teach_Add_Utterances_Field,
							"What is the purpose of Gupshups Conversational AI?")
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Button)
					|| !isDisplayed(Training_Audit_Locators.teach_Utterance_Added_SuccessFully_Message)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
							.contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !workspaceFieldNameChange("Updated_WorkspaceName")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							"Updated_WorkspaceName", "Data Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							"Updated_WorkspaceName", "Data Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_WorkspaceName)
							.contains("Updated_WorkspaceName")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Date_Time_will_be_as_per_as_the_project_timezone()
			throws InterruptedException, IOException {
		String workspaceName = "";
		String trainingDate_Time = "";
		String trainingDate_TimeZone_Changed = "";
		boolean status = false;
		try {
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Training_Audit_Locators.teach_Screen_Tab)
					|| !clickIfVisible(Training_Audit_Locators.teach_Screen_Tab)
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Field)
					|| !waitForAndSendText(Training_Audit_Locators.teach_Add_Utterances_Field,
							"What is the purpose of Gupshups Conversational AI?")
					|| !isDisplayed(Training_Audit_Locators.teach_Add_Utterances_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Add_Utterances_Button)
					|| !isDisplayed(Training_Audit_Locators.teach_Utterance_Added_SuccessFully_Message)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.teach_Trained_Utterances,
							"What is the purpose of Gupshups Conversational AI?"))
					|| !isDisplayed(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !clickIfVisible(Training_Audit_Locators.teach_Generate_AI_Button)
					|| !workspaceStatusMethod().contentEquals("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
							.contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			trainingDate_Time = getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Date);

			if (!clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !isDisplayed(Training_Audit_Locators.manage_Project)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_tab)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_tab)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Location_Edit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_Location_Edit_Icon)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Dropdown)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_Time_Zone_Dropdown)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup_Search_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup_Search_Field,
							"Etc/GMT+12 (GMT-12:00)")
					|| !isDisplayed(
							getDynamicXPath(Training_Audit_Locators.manage_Time_Zone_values, "Etc/GMT+12 (GMT-12:00)"))
					|| !clickIfVisible(
							getDynamicXPath(Training_Audit_Locators.manage_Time_Zone_values, "Etc/GMT+12 (GMT-12:00)"))
					|| !isDisplayed(Training_Audit_Locators.manage_Project_Update_Time_Zone_Button)) {
				return false;
			}

			javaExecutorClick(
					driver.findElement(By.xpath(Training_Audit_Locators.manage_Project_Update_Time_Zone_Button)));

			if (!isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Updated_Success_Message)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_Bot_Studio)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_Bot_Studio)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Data Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Audit_Info)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
					|| !getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Training_Status)
							.contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			trainingDate_TimeZone_Changed = getText(Training_Audit_Locators.training_Audit_Side_Hug_Summary_Date);
			if (trainingDate_Time.contains(TimeZoneConverter(trainingDate_Time))) {
				status = false;
			} else {
				status = true;
			}

			if (!clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !isDisplayed(Training_Audit_Locators.manage_Project)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_tab)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_tab)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Location_Edit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_Location_Edit_Icon)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Dropdown)
					|| !clickIfVisible(Training_Audit_Locators.manage_Project_General_Time_Zone_Dropdown)
					|| !isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup_Search_Field)
					|| !waitForAndEnterText(Training_Audit_Locators.manage_Project_General_Time_Zone_Popup_Search_Field,
							"Asia/Kolkata (GMT+05:30)")
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.manage_Time_Zone_values,
							"Asia/Kolkata (GMT+05:30)"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.manage_Time_Zone_values,
							"Asia/Kolkata (GMT+05:30)"))
					|| !isDisplayed(Training_Audit_Locators.manage_Project_Update_Time_Zone_Button)) {
				return false;
			}

			javaExecutorClick(
					driver.findElement(By.xpath(Training_Audit_Locators.manage_Project_Update_Time_Zone_Button)));

			if (!isDisplayed(Training_Audit_Locators.manage_Project_General_Time_Zone_Updated_Success_Message)) {
				return false;
			}
			return status;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_it_shows_50_data_per_page() throws InterruptedException, IOException {
		try {
			projectToChange("ai_project1");
			if (!isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Calendar_Open)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Calendar_Open)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Calendar_Last_Month)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Calendar_Last_Month)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Calendar_Apply_Button)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Calendar_Apply_Button)) {
				return false;
			}
			if (driver.findElements(By.xpath(Training_Audit_Locators.list_Element_Training_Audit_Record_Size))
					.size() != 50) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_it_shows_pagination_once_the_data_is_more_than_50_per_page()
			throws InterruptedException, IOException {
		boolean status = false;
		projectToChange("ai_Project");
		if (!isDisplayed(Training_Audit_Locators.training_Audit_Icon)
				|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
				|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
				|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
				|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
				|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Calendar_Open)
				|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Calendar_Open)
				|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Calendar_Last_Month)
				|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Calendar_Last_Month)
				|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Calendar_Apply_Button)
				|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Calendar_Apply_Button)
				|| driver.findElements(By.xpath(Training_Audit_Locators.list_Element_Training_Audit_Record_Size))
						.size() != 50) {
			return false;
		}
		if (driver.findElements(By.xpath(Training_Audit_Locators.list_Element_Training_Audit_Pagination)).size() > 1) {
			status = true;
		}
		return status;
	}

//	public boolean To_verify_sidehug_should_be_based_on_Scenario_sheet_refer_the_PRD()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
	public boolean To_verify_when_a_user_selects_any_table_row_then_a_summary_side_hug_will_appear()
			throws InterruptedException, IOException {
		String workspaceName = "";
		try {
			workspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditWorkspace, workspaceName))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			return true;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_fields_of_summary_side_hug_will_vary_as_per_available_values_in_each_module()
			throws InterruptedException, IOException {
		String workspaceName = "";
		try {
			workspaceName = workspaceCreation("WS_Audit");
			ContentTabNavigation("ContentTag" + 01);
			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.textInput) || !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Content Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Content Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Content")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Content Added")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentDescription)
					|| !workspaceStatusMethodWithSkipButton().contains("Ready")) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Intent Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Intent Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Intent")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Intent Added")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.intentNameTitleInListPage,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !clearSelectAllTextBoxInActions(Create_Intent_Locators.intentDescriptionField)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							Console_Intent_Entities_Config_Values.ValidEMIIntentDescription + " Editied")
					|| !workspaceStatusMethodForUpdateWithSkipButton().contains("Ready")) {
				return false;
			}

			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Intent Edited"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Intent Edited"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Intent")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Intent Edited")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !clickIfVisible(Create_Entities_Locators.workspaceEntitiesButton)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesName,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !entityPage.configureEntityParameters() || !entityPage.validateEntityFields()
					|| !isEnabled(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !workspaceStatusMethodForEntities().contains("Ready")) {
				return false;
			}

			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Entity Added"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Entity Added"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Entity")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Entity Added")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIIntentName))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1))
					|| !clickIfVisible(getDynamicXPath(Create_Intent_Locators.entitiesEditIcon,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1))
					|| !isDisplayed(getDynamicXPath(Create_Intent_Locators.DYNAMIC_XPATH, "Edit Entity"))
					|| !isDisplayed(Create_Entities_Locators.editEntitiesIsInDisabledStatus)
					|| !entityPage.verifyUserCanEditEntities(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1 + "Updated",
							Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Entity Edited"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Entity Edited"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Entity")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails).contains("Entity Edited")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Training_Audit_Locators.contentTabEditContent)
					|| !clickIfVisible(Training_Audit_Locators.contentTabEditContent)) {
				return false;
			}

			for (WebElement we : driver
					.findElements(By.xpath(Training_Audit_Locators.listElementTrainingAuditWorkspaceFilesDeleteIcon))) {
				we.click();
			}

			if (!workspaceStatusMethodWithDeletionPopup().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Content Edited"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Content Edited"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Content")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails)
							.contains("Content Edited")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("Success")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !searchWorkspaceWithoutClick(workspaceName)
					|| !isDisplayed(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !clickIfVisible(getDynamicXPath(Validate_Workspace_Locators.actionRequiredIcon, workspaceName))
					|| !isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !clickIfVisible(Validate_Workspace_Locators.edit_Settings_Input_Description)
					|| !waitForAndEnterText(Validate_Workspace_Locators.edit_Settings_Input_Description,
							"This is the generic workspace give the response based on the training data only and check the catagory and provide the response accurately")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Icon)
					|| !clickIfVisible(Training_Audit_Locators.training_Audit_Icon)
					|| !isDisplayed(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(Training_Audit_Locators.llm_Consumptiont_Tab)
					|| !clickIfVisible(Training_Audit_Locators.workspace_Audit_Tab)
					|| !isDisplayed(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Settings Updated"))
					|| !clickIfVisible(getDynamicXPath(Training_Audit_Locators.trainingAuditTeachDataWorkspace,
							workspaceName, "Settings Updated"))
					|| !isDisplayed(Training_Audit_Locators.training_Audit_Side_Hug_Summary)
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceModule).contains("Settings")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingDetails)
							.contains("Settings Updated")
					|| !getText(Training_Audit_Locators.trainingAuditWorkspaceTrainingStatus).contains("NA")
					|| !isDisplayed(Training_Audit_Locators.validationCrossButton)
					|| !clickIfVisible(Training_Audit_Locators.validationCrossButton)
					|| !waitForElementInvisible(Training_Audit_Locators.training_Audit_Side_Hug_Summary)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

//	public boolean To_verify_All_columns_and_side_hug_displayed_with_all_the_respective_columns_including_utterance_added_deleted_sample_values_added_and_view_website_and_files_link()
//			throws InterruptedException, IOException {
//		ArrayList<String> utteranceTextSideHug = new ArrayList<>();
//		String statusWorkspace = "";
//		boolean status = false;
//		String intent_Name = "";
//		String intent_Description = "";
//		String entities_Name = "";
//		String entities_Description = "";
//		String entities_Type = "";
//		String associated_Intents = "";
//		String sample_Values = "";
//		String extended_Values = "";
//		String Regex = "";
//		String trainingStatus = "";
//		String contentTag = "";
//		String Files = "";
//		int FilesSize;
//		String websiteLinks = "";
//		String filesRemoved = "";
//		String description = "";
//		String precision_Threshold = "";
//		String WorkspaceName = "Auto" + textGenerator();
//		int utterancesAdded;
//		int utterancesDeleted;
//		workspaceCreationGeneric(WorkspaceName);
//		ArrayList<String> utteranceTextGeneratedUtterances = new ArrayList<>(intentCreationWithCreateEntity(
//				Console_8_0_Config.ValidEMIIntentName, Console_8_0_Config.ValidEMIIntentDescription,
//				Console_8_0_Config.IntentEMIManual20Utterances, intentGeneratedUtteranceListText));
//		workspaceStatusMethodWithCreateEntityButton();
//		entityCreationMethod(Console_8_0_Config.ValidEMIEntitiesName, Console_8_0_Config.ValidEMIEntitiesDescription,
//				Console_8_0_Config.ValidEMIIntentName);
//		navigating_To_Training_Audit();
//		waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Added"));
//		clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Added"));
//		waitForElementVisible(training_Audit_Side_Hug_Summary);
//		waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//		waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//		trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//		if (trainingStatus.contains("Success")) {
//			intent_Name = training_Audit_Side_Hug_Summary_Intent_Name.getText();
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//			intent_Description = training_Audit_Side_Hug_Summary_Intent_Description.getText();
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Added);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Added);
//			utterancesAdded = training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Size.size();
//			for (WebElement We : training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Size) {
//				String[] Utter = We.getText().split("\\.");
//				utteranceTextSideHug.add(Utter[1].trim());
//			}
//			Collections.sort(utteranceTextSideHug);
//			Collections.sort(utteranceTextGeneratedUtterances);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Side_Hug_Header_Back_Button);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Side_Hug_Header_Back_Button);
//			clickWhenReady(validationCrossButton);
//			if (intent_Name.contains(Console_8_0_Config.ValidEMIIntentName)
//					&& intent_Description.contains(Console_8_0_Config.ValidEMIIntentDescription)) {
//				status = utteranceTextSideHug.size() == utteranceTextGeneratedUtterances.size();
//				if (status == true) {
//					if (utterancesAdded == 20) {
//						status = true;
//					}
//				}
//			}
//		}
//		if (status == true) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Added"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Added"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Success")) {
//				entities_Name = training_Audit_Side_Hug_Summary_Entities_Name.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//				entities_Description = training_Audit_Side_Hug_Summary_Entities_Description.getText();
//				entities_Type = training_Audit_Side_Hug_Summary_Entities_Type.getText();
//				associated_Intents = training_Audit_Side_Hug_Summary_Associated_Intent.getText();
//				sample_Values = training_Audit_Side_Hug_Summary_Sample_values.getText();
//				extended_Values = training_Audit_Side_Hug_Summary_Extended_values.getText();
//				Regex = training_Audit_Side_Hug_Summary_Regex.getText();
//				clickWhenReady(validationCrossButton);
//				if (entities_Name.contains(Console_8_0_Config.ValidEMIEntitiesName)
//						&& entities_Description.contains(Console_8_0_Config.ValidEMIEntitiesDescription)) {
//					if (entities_Type.contains("Intent Related")
//							&& associated_Intents.contains(Console_8_0_Config.ValidEMIIntentName)) {
//						if (sample_Values.contains("Sample Values") && extended_Values
//								.contains("Moonlight whispers secrets: Books open doors to new worlds")) {
//							status = true;
//						}
//					}
//				}
//			}
//		}
//		if (status == true) {
//			navigateToBotStudioAiAdmin();
//			waitForElementVisible(viewTrainedLinksSearchBar);
//			clickWhenReady(viewTrainedLinksSearchBar);
//			viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//			if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//				String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//				if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//					waitForElementVisible(containsXpath(WorkspaceName));
//					clickWhenReady(containsXpath(WorkspaceName));
//					waitForPageLoad();
//					waitForElementVisible(intent_Description_Tile);
//					clickWhenReady(intent_Description_Tile);
//					waitForElementVisible(intentDescriptionField);
//					clickWhenReady(intentDescriptionField);
//					clearTextBoxInActions(intentDescriptionField);
//					intentDescriptionField
//							.sendKeys("Calculate the EMI (Equated Monthly Instalment) for a loan updated.");
//					loggerInfo("intent Description Field is displayed !!!!!!!");
//					for (WebElement We : userAdded_Utterances_Delete_Icon) {
//						We.click();
//					}
//					workspaceStatusMethodWithSkipButtonAndDeleteConfirmationOption();
//					tabNavigation("Entities");
//					entitiesExistMethod(Console_8_0_Config.ValidEMIEntitiesName);
//					waitForElementVisible(entities_Edit_Icon);
//					clickWhenReady(entities_Edit_Icon);
//					waitForElementVisible(workspaceEntitiesDescription);
//					clickWhenReady(workspaceEntitiesDescription);
//					clearTextBoxInActions(workspaceEntitiesDescription);
//					workspaceEntitiesDescription.sendKeys(
//							"Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs updated.");
//					waitForElementVisible(create_New_WorkSpace_Save_Train);
//					scrollingToElement(create_New_WorkSpace_Save_Train);
//					if (create_New_WorkSpace_Save_Train.isDisplayed()) {
//						clickWhenReady(create_New_WorkSpace_Save_Train);
//						workspaceStatusMethodAfterSaveTrainButtonClicked();
//						status = true;
//					}
//				}
//			}
//		}
//		if (status = true) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Edited"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Edited"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Success")) {
//				intent_Name = training_Audit_Side_Hug_Summary_Intent_Name.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//				intent_Description = training_Audit_Side_Hug_Summary_Intent_Description.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted);
//				utterancesDeleted = training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Size.size();
//				waitForElementVisible(
//						training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Side_Hug_Header_Back_Button);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Side_Hug_Header_Back_Button);
//				waitForElementVisible(validationCrossButton);
//				clickWhenReady(validationCrossButton);
//				if (intent_Name.contains(Console_8_0_Config.ValidEMIIntentName) && intent_Description
//						.contains("Calculate the EMI (Equated Monthly Instalment) for a loan updated.")) {
//					if (utterancesDeleted == 20) {
//						status = true;
//					}
//				}
//			}
//			if (status == true) {
//				navigating_To_Training_Audit();
//				waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Edited"));
//				clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Edited"));
//				waitForElementVisible(training_Audit_Side_Hug_Summary);
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//				trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//				if (trainingStatus.contains("Success")) {
//					entities_Name = training_Audit_Side_Hug_Summary_Entities_Name.getText();
//					waitForElementVisible(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//					clickWhenReady(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//					entities_Description = training_Audit_Side_Hug_Summary_Entities_Description.getText();
//					waitForElementVisible(validationCrossButton);
//					clickWhenReady(validationCrossButton);
//					if (entities_Name.contains(Console_8_0_Config.ValidEMIEntitiesName)
//							&& entities_Description.contains(
//									"Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs updated.")) {
//						status = true;
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Content");
//						ContentTagCreation("Content" + "01");
//						workspaceLinks("https://www.gupshup.io/");
//						maxDepthOfScraping("Unlimited depth");
//						scrollingToElement(fileuploadAccordionText);
//						if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//							waitConditionClick(driver, fileuploadAccordionText);
//						} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//							waitConditionImplicit();
//						}
//						List<String> pathList = new ArrayList<>();
//						String[] paths = Console_8_0_Config.allFormatFiles.split(",");
//						for (String path : paths) {
//							pathList.add(path.trim());
//						}
//						for (String file : pathList) {
//							fileupload.sendKeys(System.getProperty("user.dir") + file);
//							waitConditionClick(driver, fileuploadedcountMessagePopUpClose);
//						}
//						if (workspaceStatusMethod().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Added"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Added"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("Success")) {
//								contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//								websiteLinks = training_Audit_Side_Hug_Summary_Website_Links.getText();
//								waitForElementVisible(training_Audit_Side_Hug_Summary_Files_Added);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Files_Added);
//								FilesSize = training_Audit_Side_Hug_Summary_Files_Added_Size.size();
//								waitForElementVisible(
//										training_Audit_Side_Hug_Summary_Files_Added_Side_Hug_Header_Back_Button);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Files_Added_Side_Hug_Header_Back_Button);
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (contentTag.contains("Content" + "01")
//										&& websiteLinks.contains("https://www.gupshup.io/")) {
//									if (paths.length == FilesSize) {
//										status = true;
//									}
//								}
//							}
//						}
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Content");
//						waitForElementVisible(btn_Edit_Content);
//						clickWhenReady(btn_Edit_Content);
//						loggerInfo("EditContent button is displayed !!!!!!");
//						scrollingToElement(fileuploadAccordionText);
//						if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//							waitConditionClick(driver, fileuploadAccordionText);
//						} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//							waitConditionImplicit();
//						}
//						waitForElementVisible(fileDeleteIcon("IPC.pdf"));
//						clickWhenReady(fileDeleteIcon("IPC.pdf"));
//						if (workspaceStatusMethodForFileDelete().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Edited"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Edited"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("Success")) {
//								contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//								filesRemoved = training_Audit_Side_Hug_Summary_Files_Removed.getText();
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (contentTag.contains("Content" + "01") && filesRemoved.contains("IPC.pdf")) {
//									status = true;
//								}
//							}
//						}
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Settings");
//						waitForElementVisible(edit_Settings_Button);
//						clickWhenReady(edit_Settings_Button);
//						waitForElementVisible(edit_Settings_Input_Description);
//						clearTextBoxInActions(edit_Settings_Input_Description);
//						actionEnter(edit_Settings_Input_Description, "This is updated through Automation");
//						waitForElementVisible(edit_Settings_Input_Precision_Threshold);
//						clearTextBoxInActions(edit_Settings_Input_Precision_Threshold);
//						actionEnter(edit_Settings_Input_Precision_Threshold, "45");
//						if (workspaceStatusMethod().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Settings Updated"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Settings Updated"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("NA")) {
//								waitForElementVisible(training_Audit_Side_Hug_Summary_Settings_Description_Dropdown);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Settings_Description_Dropdown);
//								description = training_Audit_Side_Hug_Summary_Description.getText();
//								precision_Threshold = training_Audit_Side_Hug_Precision_Threshold.getText();
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (description.contains("This is updated through Automation")
//										&& precision_Threshold.contains("45")) {
//									status = true;
//								}
//							}
//						}
//					}
//				}
//			}
//		}
//		return status;
//	}
//
//	public boolean To_verify_Logs_for_every_successful_training_to_be_captured_in_table_post_completion()
//			throws InterruptedException, IOException {
//		ArrayList<String> utteranceTextSideHug = new ArrayList<>();
//		String statusWorkspace = "";
//		boolean status = false;
//		String intent_Name = "";
//		String intent_Description = "";
//		String entities_Name = "";
//		String entities_Description = "";
//		String entities_Type = "";
//		String associated_Intents = "";
//		String sample_Values = "";
//		String extended_Values = "";
//		String Regex = "";
//		String trainingStatus = "";
//		String contentTag = "";
//		String Files = "";
//		int FilesSize;
//		String websiteLinks = "";
//		String filesRemoved = "";
//		String description = "";
//		String precision_Threshold = "";
//		String WorkspaceName = "Auto" + textGenerator();
//		int utterancesAdded;
//		int utterancesDeleted;
//		workspaceCreationGeneric(WorkspaceName);
//		ArrayList<String> utteranceTextGeneratedUtterances = new ArrayList<>(intentCreationWithCreateEntity(
//				Console_8_0_Config.ValidEMIIntentName, Console_8_0_Config.ValidEMIIntentDescription,
//				Console_8_0_Config.IntentEMIManual20Utterances, intentGeneratedUtteranceListText));
//		workspaceStatusMethodWithCreateEntityButton();
//		entityCreationMethod(Console_8_0_Config.ValidEMIEntitiesName, Console_8_0_Config.ValidEMIEntitiesDescription,
//				Console_8_0_Config.ValidEMIIntentName);
//		navigating_To_Training_Audit();
//		waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Added"));
//		clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Added"));
//		waitForElementVisible(training_Audit_Side_Hug_Summary);
//		waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//		waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//		trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//		if (trainingStatus.contains("Success")) {
//			intent_Name = training_Audit_Side_Hug_Summary_Intent_Name.getText();
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//			intent_Description = training_Audit_Side_Hug_Summary_Intent_Description.getText();
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Added);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Added);
//			utterancesAdded = training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Size.size();
//			for (WebElement We : training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Size) {
//				String[] Utter = We.getText().split("\\.");
//				utteranceTextSideHug.add(Utter[1].trim());
//			}
//			Collections.sort(utteranceTextSideHug);
//			Collections.sort(utteranceTextGeneratedUtterances);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Side_Hug_Header_Back_Button);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Side_Hug_Header_Back_Button);
//			clickWhenReady(validationCrossButton);
//			if (intent_Name.contains(Console_8_0_Config.ValidEMIIntentName)
//					&& intent_Description.contains(Console_8_0_Config.ValidEMIIntentDescription)) {
//				status = utteranceTextSideHug.size() == utteranceTextGeneratedUtterances.size();
//				if (status == true) {
//					if (utterancesAdded == 20) {
//						status = true;
//					}
//				}
//			}
//		}
//		if (status == true) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Added"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Added"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Success")) {
//				entities_Name = training_Audit_Side_Hug_Summary_Entities_Name.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//				entities_Description = training_Audit_Side_Hug_Summary_Entities_Description.getText();
//				entities_Type = training_Audit_Side_Hug_Summary_Entities_Type.getText();
//				associated_Intents = training_Audit_Side_Hug_Summary_Associated_Intent.getText();
//				sample_Values = training_Audit_Side_Hug_Summary_Sample_values.getText();
//				extended_Values = training_Audit_Side_Hug_Summary_Extended_values.getText();
//				Regex = training_Audit_Side_Hug_Summary_Regex.getText();
//				clickWhenReady(validationCrossButton);
//				if (entities_Name.contains(Console_8_0_Config.ValidEMIEntitiesName)
//						&& entities_Description.contains(Console_8_0_Config.ValidEMIEntitiesDescription)) {
//					if (entities_Type.contains("Intent Related")
//							&& associated_Intents.contains(Console_8_0_Config.ValidEMIIntentName)) {
//						if (sample_Values.contains("Sample Values") && extended_Values
//								.contains("Moonlight whispers secrets: Books open doors to new worlds")) {
//							status = true;
//						}
//					}
//				}
//			}
//		}
//		if (status == true) {
//			navigateToBotStudioAiAdmin();
//			waitForElementVisible(viewTrainedLinksSearchBar);
//			clickWhenReady(viewTrainedLinksSearchBar);
//			viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//			if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//				String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//				if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//					waitForElementVisible(containsXpath(WorkspaceName));
//					clickWhenReady(containsXpath(WorkspaceName));
//					waitForPageLoad();
//					waitForElementVisible(intent_Description_Tile);
//					clickWhenReady(intent_Description_Tile);
//					waitForElementVisible(intentDescriptionField);
//					clickWhenReady(intentDescriptionField);
//					clearTextBoxInActions(intentDescriptionField);
//					intentDescriptionField
//							.sendKeys("Calculate the EMI (Equated Monthly Instalment) for a loan updated.");
//					loggerInfo("intent Description Field is displayed !!!!!!!");
//					for (WebElement We : userAdded_Utterances_Delete_Icon) {
//						We.click();
//					}
//					workspaceStatusMethodWithSkipButtonAndDeleteConfirmationOption();
//					tabNavigation("Entities");
//					entitiesExistMethod(Console_8_0_Config.ValidEMIEntitiesName);
//					waitForElementVisible(entities_Edit_Icon);
//					clickWhenReady(entities_Edit_Icon);
//					waitForElementVisible(workspaceEntitiesDescription);
//					clickWhenReady(workspaceEntitiesDescription);
//					clearTextBoxInActions(workspaceEntitiesDescription);
//					workspaceEntitiesDescription.sendKeys(
//							"Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs updated.");
//					waitForElementVisible(create_New_WorkSpace_Save_Train);
//					scrollingToElement(create_New_WorkSpace_Save_Train);
//					if (create_New_WorkSpace_Save_Train.isDisplayed()) {
//						clickWhenReady(create_New_WorkSpace_Save_Train);
//						workspaceStatusMethodAfterSaveTrainButtonClicked();
//						status = true;
//					}
//				}
//			}
//		}
//		if (status = true) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Edited"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Edited"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Success")) {
//				intent_Name = training_Audit_Side_Hug_Summary_Intent_Name.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//				intent_Description = training_Audit_Side_Hug_Summary_Intent_Description.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted);
//				utterancesDeleted = training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Size.size();
//				waitForElementVisible(
//						training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Side_Hug_Header_Back_Button);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Side_Hug_Header_Back_Button);
//				waitForElementVisible(validationCrossButton);
//				clickWhenReady(validationCrossButton);
//				if (intent_Name.contains(Console_8_0_Config.ValidEMIIntentName) && intent_Description
//						.contains("Calculate the EMI (Equated Monthly Instalment) for a loan updated.")) {
//					if (utterancesDeleted == 20) {
//						status = true;
//					}
//				}
//			}
//			if (status == true) {
//				navigating_To_Training_Audit();
//				waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Edited"));
//				clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Edited"));
//				waitForElementVisible(training_Audit_Side_Hug_Summary);
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//				trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//				if (trainingStatus.contains("Success")) {
//					entities_Name = training_Audit_Side_Hug_Summary_Entities_Name.getText();
//					waitForElementVisible(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//					clickWhenReady(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//					entities_Description = training_Audit_Side_Hug_Summary_Entities_Description.getText();
//					waitForElementVisible(validationCrossButton);
//					clickWhenReady(validationCrossButton);
//					if (entities_Name.contains(Console_8_0_Config.ValidEMIEntitiesName)
//							&& entities_Description.contains(
//									"Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs updated.")) {
//						status = true;
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Content");
//						ContentTagCreation("Content" + "01");
//						workspaceLinks("https://www.gupshup.io/");
//						maxDepthOfScraping("Unlimited depth");
//						scrollingToElement(fileuploadAccordionText);
//						if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//							waitConditionClick(driver, fileuploadAccordionText);
//						} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//							waitConditionImplicit();
//						}
//						List<String> pathList = new ArrayList<>();
//						String[] paths = Console_8_0_Config.allFormatFiles.split(",");
//						for (String path : paths) {
//							pathList.add(path.trim());
//						}
//						for (String file : pathList) {
//							fileupload.sendKeys(System.getProperty("user.dir") + file);
//							waitConditionClick(driver, fileuploadedcountMessagePopUpClose);
//						}
//						if (workspaceStatusMethod().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Added"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Added"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("Success")) {
//								contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//								websiteLinks = training_Audit_Side_Hug_Summary_Website_Links.getText();
//								waitForElementVisible(training_Audit_Side_Hug_Summary_Files_Added);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Files_Added);
//								FilesSize = training_Audit_Side_Hug_Summary_Files_Added_Size.size();
//								waitForElementVisible(
//										training_Audit_Side_Hug_Summary_Files_Added_Side_Hug_Header_Back_Button);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Files_Added_Side_Hug_Header_Back_Button);
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (contentTag.contains("Content" + "01")
//										&& websiteLinks.contains("https://www.gupshup.io/")) {
//									if (paths.length == FilesSize) {
//										status = true;
//									}
//								}
//							}
//						}
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Content");
//						waitForElementVisible(btn_Edit_Content);
//						clickWhenReady(btn_Edit_Content);
//						loggerInfo("EditContent button is displayed !!!!!!");
//						scrollingToElement(fileuploadAccordionText);
//						if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//							waitConditionClick(driver, fileuploadAccordionText);
//						} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//							waitConditionImplicit();
//						}
//						waitForElementVisible(fileDeleteIcon("IPC.pdf"));
//						clickWhenReady(fileDeleteIcon("IPC.pdf"));
//						if (workspaceStatusMethodForFileDelete().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Edited"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Edited"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("Success")) {
//								contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//								filesRemoved = training_Audit_Side_Hug_Summary_Files_Removed.getText();
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (contentTag.contains("Content" + "01") && filesRemoved.contains("IPC.pdf")) {
//									status = true;
//								}
//							}
//						}
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Settings");
//						waitForElementVisible(edit_Settings_Button);
//						clickWhenReady(edit_Settings_Button);
//						waitForElementVisible(edit_Settings_Input_Description);
//						clearTextBoxInActions(edit_Settings_Input_Description);
//						actionEnter(edit_Settings_Input_Description, "This is updated through Automation");
//						waitForElementVisible(edit_Settings_Input_Precision_Threshold);
//						clearTextBoxInActions(edit_Settings_Input_Precision_Threshold);
//						actionEnter(edit_Settings_Input_Precision_Threshold, "45");
//						if (workspaceStatusMethod().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Settings Updated"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Settings Updated"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("NA")) {
//								waitForElementVisible(training_Audit_Side_Hug_Summary_Settings_Description_Dropdown);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Settings_Description_Dropdown);
//								description = training_Audit_Side_Hug_Summary_Description.getText();
//								precision_Threshold = training_Audit_Side_Hug_Precision_Threshold.getText();
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (description.contains("This is updated through Automation")
//										&& precision_Threshold.contains("45")) {
//									status = true;
//								}
//							}
//						}
//					}
//				}
//			}
//		}
//		return status;
//	}
//
//	public boolean To_verify_Logs_for_every_failed_training_to_be_captured_in_table_post_completion()
//			throws InterruptedException, IOException {
//		String statusWorkspace = "";
//		boolean status = false;
//		String intent_Name = "";
//		String intent_Description = "";
//		String entities_Name = "";
//		String entities_Description = "";
//		String entities_Type = "";
//		String associated_Intents = "";
//		String sample_Values = "";
//		String extended_Values = "";
//		String Regex = "";
//		String trainingStatus = "";
//		String contentTag = "";
//		String websiteLinks = "";
//		String filesRemoved = "";
//		String description = "";
//		String failure_Reason = "";
//		String precision_Threshold = "";
//		String WorkspaceName = "Auto" + textGenerator();
//		workspaceCreationGeneric(WorkspaceName);
//		tabNavigation("Content");
//		ContentTagCreation("Content" + "01");
//		workspaceLinks("https://www.gups78965hup.io/");
//		maxDepthOfScraping("Unlimited depth");
//		scrollingToElement(fileuploadAccordionText);
//		if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//			waitConditionClick(driver, fileuploadAccordionText);
//		} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//			waitConditionImplicit();
//		}
//		List<String> pathList = new ArrayList<>();
//		String[] paths = Console_8_0_Config.allFormatFiles.split(",");
//		for (String path : paths) {
//			pathList.add(path.trim());
//		}
//		for (String file : pathList) {
//			fileupload.sendKeys(System.getProperty("user.dir") + file);
//			waitConditionClick(driver, fileuploadedcountMessagePopUpClose);
//		}
//		if (workspaceFailedStatusMethod().contentEquals("Failed")) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Addition Failed"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Addition Failed"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Failed")) {
//				contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//				websiteLinks = training_Audit_Side_Hug_Summary_Website_Links.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Failure_Reason_drodown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Failure_Reason_drodown);
//				failure_Reason = training_Audit_Side_Hug_Summary_Failure_Reason.getText();
//				waitForElementVisible(validationCrossButton);
//				clickWhenReady(validationCrossButton);
//				if (contentTag.contains("Content" + "01") && websiteLinks.contains("https://www.gups78965hup.io/")) {
//					if (failure_Reason.contains(
//							"Unable to extract data from website due to page not found or internal server error")) {
//						status = true;
//					}
//				}
//			}
//		}
//		return status;
//	}
//
//	public boolean To_verify_Show_Information_in_summary_side_hug_for_all_applicable_fields()
//			throws InterruptedException, IOException {
//		ArrayList<String> utteranceTextSideHug = new ArrayList<>();
//		String statusWorkspace = "";
//		boolean status = false;
//		String intent_Name = "";
//		String intent_Description = "";
//		String entities_Name = "";
//		String entities_Description = "";
//		String entities_Type = "";
//		String associated_Intents = "";
//		String sample_Values = "";
//		String extended_Values = "";
//		String Regex = "";
//		String trainingStatus = "";
//		String contentTag = "";
//		String Files = "";
//		int FilesSize;
//		String websiteLinks = "";
//		String filesRemoved = "";
//		String description = "";
//		String precision_Threshold = "";
//		String WorkspaceName = "Auto" + textGenerator();
//		int utterancesAdded;
//		int utterancesDeleted;
//		workspaceCreationGeneric(WorkspaceName);
//		ArrayList<String> utteranceTextGeneratedUtterances = new ArrayList<>(intentCreationWithCreateEntity(
//				Console_8_0_Config.ValidEMIIntentName, Console_8_0_Config.ValidEMIIntentDescription,
//				Console_8_0_Config.IntentEMIManual20Utterances, intentGeneratedUtteranceListText));
//		workspaceStatusMethodWithCreateEntityButton();
//		entityCreationMethod(Console_8_0_Config.ValidEMIEntitiesName, Console_8_0_Config.ValidEMIEntitiesDescription,
//				Console_8_0_Config.ValidEMIIntentName);
//		navigating_To_Training_Audit();
//		waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Added"));
//		clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Added"));
//		waitForElementVisible(training_Audit_Side_Hug_Summary);
//		waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//		waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//		trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//		if (trainingStatus.contains("Success")) {
//			intent_Name = training_Audit_Side_Hug_Summary_Intent_Name.getText();
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//			intent_Description = training_Audit_Side_Hug_Summary_Intent_Description.getText();
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Added);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Added);
//			utterancesAdded = training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Size.size();
//			for (WebElement We : training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Size) {
//				String[] Utter = We.getText().split("\\.");
//				utteranceTextSideHug.add(Utter[1].trim());
//			}
//			Collections.sort(utteranceTextSideHug);
//			Collections.sort(utteranceTextGeneratedUtterances);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Side_Hug_Header_Back_Button);
//			clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Added_Side_Hug_Header_Back_Button);
//			clickWhenReady(validationCrossButton);
//			if (intent_Name.contains(Console_8_0_Config.ValidEMIIntentName)
//					&& intent_Description.contains(Console_8_0_Config.ValidEMIIntentDescription)) {
//				status = utteranceTextSideHug.size() == utteranceTextGeneratedUtterances.size();
//				if (status == true) {
//					if (utterancesAdded == 20) {
//						status = true;
//					}
//				}
//			}
//		}
//		if (status == true) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Added"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Added"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Success")) {
//				entities_Name = training_Audit_Side_Hug_Summary_Entities_Name.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//				entities_Description = training_Audit_Side_Hug_Summary_Entities_Description.getText();
//				entities_Type = training_Audit_Side_Hug_Summary_Entities_Type.getText();
//				associated_Intents = training_Audit_Side_Hug_Summary_Associated_Intent.getText();
//				sample_Values = training_Audit_Side_Hug_Summary_Sample_values.getText();
//				extended_Values = training_Audit_Side_Hug_Summary_Extended_values.getText();
//				Regex = training_Audit_Side_Hug_Summary_Regex.getText();
//				clickWhenReady(validationCrossButton);
//				if (entities_Name.contains(Console_8_0_Config.ValidEMIEntitiesName)
//						&& entities_Description.contains(Console_8_0_Config.ValidEMIEntitiesDescription)) {
//					if (entities_Type.contains("Intent Related")
//							&& associated_Intents.contains(Console_8_0_Config.ValidEMIIntentName)) {
//						if (sample_Values.contains("Sample Values") && extended_Values
//								.contains("Moonlight whispers secrets: Books open doors to new worlds")) {
//							status = true;
//						}
//					}
//				}
//			}
//		}
//		if (status == true) {
//			navigateToBotStudioAiAdmin();
//			waitForElementVisible(viewTrainedLinksSearchBar);
//			clickWhenReady(viewTrainedLinksSearchBar);
//			viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//			if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//				String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//				if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//					waitForElementVisible(containsXpath(WorkspaceName));
//					clickWhenReady(containsXpath(WorkspaceName));
//					waitForPageLoad();
//					waitForElementVisible(intent_Description_Tile);
//					clickWhenReady(intent_Description_Tile);
//					waitForElementVisible(intentDescriptionField);
//					clickWhenReady(intentDescriptionField);
//					clearTextBoxInActions(intentDescriptionField);
//					intentDescriptionField
//							.sendKeys("Calculate the EMI (Equated Monthly Instalment) for a loan updated.");
//					loggerInfo("intent Description Field is displayed !!!!!!!");
//					for (WebElement We : userAdded_Utterances_Delete_Icon) {
//						We.click();
//					}
//					workspaceStatusMethodWithSkipButtonAndDeleteConfirmationOption();
//					tabNavigation("Entities");
//					entitiesExistMethod(Console_8_0_Config.ValidEMIEntitiesName);
//					waitForElementVisible(entities_Edit_Icon);
//					clickWhenReady(entities_Edit_Icon);
//					waitForElementVisible(workspaceEntitiesDescription);
//					clickWhenReady(workspaceEntitiesDescription);
//					clearTextBoxInActions(workspaceEntitiesDescription);
//					workspaceEntitiesDescription.sendKeys(
//							"Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs updated.");
//					waitForElementVisible(create_New_WorkSpace_Save_Train);
//					scrollingToElement(create_New_WorkSpace_Save_Train);
//					if (create_New_WorkSpace_Save_Train.isDisplayed()) {
//						clickWhenReady(create_New_WorkSpace_Save_Train);
//						workspaceStatusMethodAfterSaveTrainButtonClicked();
//						status = true;
//					}
//				}
//			}
//		}
//		if (status = true) {
//			navigating_To_Training_Audit();
//			waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Edited"));
//			clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Intent Edited"));
//			waitForElementVisible(training_Audit_Side_Hug_Summary);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//			waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//			trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//			if (trainingStatus.contains("Success")) {
//				intent_Name = training_Audit_Side_Hug_Summary_Intent_Name.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Description_drodown);
//				intent_Description = training_Audit_Side_Hug_Summary_Intent_Description.getText();
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted);
//				utterancesDeleted = training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Size.size();
//				waitForElementVisible(
//						training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Side_Hug_Header_Back_Button);
//				clickWhenReady(training_Audit_Side_Hug_Summary_Intent_Utterances_Deleted_Side_Hug_Header_Back_Button);
//				waitForElementVisible(validationCrossButton);
//				clickWhenReady(validationCrossButton);
//				if (intent_Name.contains(Console_8_0_Config.ValidEMIIntentName) && intent_Description
//						.contains("Calculate the EMI (Equated Monthly Instalment) for a loan updated.")) {
//					if (utterancesDeleted == 20) {
//						status = true;
//					}
//				}
//			}
//			if (status == true) {
//				navigating_To_Training_Audit();
//				waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Edited"));
//				clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Entity Edited"));
//				waitForElementVisible(training_Audit_Side_Hug_Summary);
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//				waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//				trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//				if (trainingStatus.contains("Success")) {
//					entities_Name = training_Audit_Side_Hug_Summary_Entities_Name.getText();
//					waitForElementVisible(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//					clickWhenReady(training_Audit_Side_Hug_Summary_Entities_Description_Dropdown);
//					entities_Description = training_Audit_Side_Hug_Summary_Entities_Description.getText();
//					waitForElementVisible(validationCrossButton);
//					clickWhenReady(validationCrossButton);
//					if (entities_Name.contains(Console_8_0_Config.ValidEMIEntitiesName)
//							&& entities_Description.contains(
//									"Loan amount refers to the total sum of money that a borrower receives from a lender, typically a financial institution, with the understanding that it must be repaid over a specified period of time, often with interest. This financial term is a crucial aspect of the borrowing process, representing the principal amount that individuals, businesses, or other entities seek to acquire to meet various financial needs updated.")) {
//						status = true;
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Content");
//						ContentTagCreation("Content" + "01");
//						workspaceLinks("https://www.gupshup.io/");
//						maxDepthOfScraping("Unlimited depth");
//						scrollingToElement(fileuploadAccordionText);
//						if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//							waitConditionClick(driver, fileuploadAccordionText);
//						} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//							waitConditionImplicit();
//						}
//						List<String> pathList = new ArrayList<>();
//						String[] paths = Console_8_0_Config.allFormatFiles.split(",");
//						for (String path : paths) {
//							pathList.add(path.trim());
//						}
//						for (String file : pathList) {
//							fileupload.sendKeys(System.getProperty("user.dir") + file);
//							waitConditionClick(driver, fileuploadedcountMessagePopUpClose);
//						}
//						if (workspaceStatusMethod().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Added"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Added"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("Success")) {
//								contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//								websiteLinks = training_Audit_Side_Hug_Summary_Website_Links.getText();
//								waitForElementVisible(training_Audit_Side_Hug_Summary_Files_Added);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Files_Added);
//								FilesSize = training_Audit_Side_Hug_Summary_Files_Added_Size.size();
//								waitForElementVisible(
//										training_Audit_Side_Hug_Summary_Files_Added_Side_Hug_Header_Back_Button);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Files_Added_Side_Hug_Header_Back_Button);
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (contentTag.contains("Content" + "01")
//										&& websiteLinks.contains("https://www.gupshup.io/")) {
//									if (paths.length == FilesSize) {
//										status = true;
//									}
//								}
//							}
//						}
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Content");
//						waitForElementVisible(btn_Edit_Content);
//						clickWhenReady(btn_Edit_Content);
//						loggerInfo("EditContent button is displayed !!!!!!");
//						scrollingToElement(fileuploadAccordionText);
//						if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
//							waitConditionClick(driver, fileuploadAccordionText);
//						} else if (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
//							waitConditionImplicit();
//						}
//						waitForElementVisible(fileDeleteIcon("IPC.pdf"));
//						clickWhenReady(fileDeleteIcon("IPC.pdf"));
//						if (workspaceStatusMethodForFileDelete().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Edited"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Content Edited"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("Success")) {
//								contentTag = training_Audit_Side_Hug_Summary_Content_Tag.getText();
//								filesRemoved = training_Audit_Side_Hug_Summary_Files_Removed.getText();
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (contentTag.contains("Content" + "01") && filesRemoved.contains("IPC.pdf")) {
//									status = true;
//								}
//							}
//						}
//					}
//				}
//			}
//			if (status == true) {
//				navigateToBotStudioAiAdmin();
//				waitForElementVisible(viewTrainedLinksSearchBar);
//				clickWhenReady(viewTrainedLinksSearchBar);
//				viewTrainedLinksSearchBar.sendKeys(WorkspaceName);
//				if (actionRequiredIcon(WorkspaceName).isDisplayed()) {
//					String message = actionMoveToElement(actionRequiredIcon(WorkspaceName));
//					if (message.equalsIgnoreCase("Action Required: Check Workspace Validation")) {
//						waitForElementVisible(containsXpath(WorkspaceName));
//						clickWhenReady(containsXpath(WorkspaceName));
//						waitForPageLoad();
//						tabNavigation("Settings");
//						waitForElementVisible(edit_Settings_Button);
//						clickWhenReady(edit_Settings_Button);
//						waitForElementVisible(edit_Settings_Input_Description);
//						clearTextBoxInActions(edit_Settings_Input_Description);
//						actionEnter(edit_Settings_Input_Description, "This is updated through Automation");
//						waitForElementVisible(edit_Settings_Input_Precision_Threshold);
//						clearTextBoxInActions(edit_Settings_Input_Precision_Threshold);
//						actionEnter(edit_Settings_Input_Precision_Threshold, "45");
//						if (workspaceStatusMethod().contentEquals("Ready")) {
//							navigating_To_Training_Audit();
//							waitForElementVisible(trainingAuditTeachDataWorkspace(WorkspaceName, "Settings Updated"));
//							clickWhenReady(trainingAuditTeachDataWorkspace(WorkspaceName, "Settings Updated"));
//							waitForElementVisible(training_Audit_Side_Hug_Summary);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Details);
//							waitForElementVisible(training_Audit_Side_Hug_Summary_Training_Status);
//							trainingStatus = training_Audit_Side_Hug_Summary_Training_Status.getText();
//							if (trainingStatus.contains("NA")) {
//								waitForElementVisible(training_Audit_Side_Hug_Summary_Settings_Description_Dropdown);
//								clickWhenReady(training_Audit_Side_Hug_Summary_Settings_Description_Dropdown);
//								description = training_Audit_Side_Hug_Summary_Description.getText();
//								precision_Threshold = training_Audit_Side_Hug_Precision_Threshold.getText();
//								waitForElementVisible(validationCrossButton);
//								clickWhenReady(validationCrossButton);
//								if (description.contains("This is updated through Automation")
//										&& precision_Threshold.contains("45")) {
//									status = true;
//								}
//							}
//						}
//					}
//				}
//			}
//		}
//		return status;
//	}

//	public boolean To_verify_user_able_to_track_the_consumption_of_AI_LLM_calls_per_workspace()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_setting_options_in_the_AI_Admin_listing_page()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_click_on_the_settings_option_from_AI_Admin_listing_page()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_navigate_to_the_Monitoring_page() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_LLM_Consumption_tab() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_old_data_of_365_days() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_view_the_Refresh_rate_of_data_by_daily_once()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_consumption_data_shows_based_on_the_users_timezone()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Export_the_Data() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Table_data_will_be_downloaded_in_CSV_format() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_export_data_synced_with_the_table_data_in_the_UI()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_data_Visualization() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Consumption_data_using_the_Widgets()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Consumption_data_using_the_line_charts()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Consumption_data_using_the_table()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_filter_as_date_Workspace_and_LLM_at_the_page()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Select_date_label_date_picker()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Select_Workspace_labeled_dropdown()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Select_LLM_labeled_dropdown()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_choose_different_rate_range() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_select_the_Multiple_workspace_() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_select_the_Multiple_LLM_models() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_default_duration_of_date_selection_is_1_Week()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_workspace_is_selected_with_All_Values_selected_in_Workspace_drodown()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_LLM_is_selected_with_All_Values_selected_in_LLM_Dropdown()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Data_Parameter_dropdown() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_click_on_the_Data_Parameter_dropdown()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_choose_the_Data_Parameter_from_the_dropdown_with_1_API_call_2_Token_Usage()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_choose_the_value_from_dropdown_single_select()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Apply_Button() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_click_on_the_Apply_Button() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_chart_and_parameter_is_shown_based_on_the_Applied_parameter_values()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Export_button() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_click_on_the_Export_button() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_exported_file_() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_exported_file_in_CSV_format()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_two_widgets_as_Total_LLM_API_Calls_and_Total_LLM_Tokens_Consumed()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_two_widgets_as_Total_LLM_API_Calls_and_Total_LLM_Tokens_Consumed_with_counts()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Chart_in_the_Consumption_Trend()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Y_Axis_in_the_No_of_API_Calls()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_X_Axis_in_the_Date_range_selected()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_trend_for_API_Call_Token_Usage_for_a_selected_timeline()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Data_Parameter_filter_is_applicable_for_this_line_chart()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Y_axis_will_change_based_on_the_selected_filter_Filter_single_select_option_1_API_call_2_Token_Usage()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Data_in_line_charts_will_also_be_populated_based_on_selected_values_in_Date_Workspace_LLM_filter()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_the_Line_Chart_correctly_shows_the_trend_for_API_Calls_based_on_the_selected_filters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_the_Line_Chart_correctly_shows_the_trend_for_Token_Usage_based_on_the_selected_filters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_ensure_that_the_Line_Chart_updates_correctly_when_filters_are_changed()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_ensure_that_the_Line_Chart_displays_accurate_data_points_based_on_the_selected_filters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_ensure_that_the_Line_Chart_displays_accurate_trends_across_different_timeframes()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_ensure_that_the_Line_Chart_displays_an_appropriate_message_when_no_data_is_available_for_the_selected_filters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Consumption_table() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_consumption_table_with_Sr_No_Workspace_Name_LLM_Type_API_Call_Token_Date()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_50_data_per_page() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_pagination_if_exceeds_more_than_50_data_per_page()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_data_is_changed_based_on_the_filter_values()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_exported_Table_columns_in_csv_format_should_be_synced_with_the_UI()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Widget_for_API_Call__Token_Consumed()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_aggregate_count_of_usage_based_on_selected_filters_present_at_page_level_in_the_Widget()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_widget_for_API_Call_Token_Consumed_based_on_the_filtered_data_range()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Consumption_Trend_Line_Chart()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Y_axis_name_value_will_populate_based_on_selected_value_in_data_parameter_Ex_for_Token_Usage_Data_parameter_Y_axis_name_will_be_No_of_Token_Used()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_values_shown_on_line_chart_will_be_the_aggregated_value_for_all_the_selected_filters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Consumption_Data_Table() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Consumption_Data_Table_for_each_training_we_will_record_following_fields_in_the_table()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_Table_headers_as_Sr_No_Workspace_LLM_Type_API_Call_Token_Date()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_pagination_for_table_data_if_it_exceeds_Maximum_of_50_entry_on_single_page()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_navigate_to_in_a_condition_Where_no_workspace_AI_journey_is_created()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Widget_will_show___in_both_widget() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Line_chart_shows_message_like_No_Data_Available_Please_create_Workspace_and_AI_journey_for_your_bot()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_table_with_message_as_No_Data_Available()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_navigate_to_in_a_condition_Where_workspace_AI_journey_is_created_but_no_consumption_available_for_selected_date_range()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Widget_will_Show_0_in_both_widget() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Line_chart_shows_message_like_No_data_present_for_selected_date_range()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_table_with_message_as_No_Data_Available_2()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_check_populate_correct_available_data_in_widget_line_chart_table_for_selected_filters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Export_table_data_in_csv_format()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_Notify_user_when_no_data_is_available_for_selected_date_range()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_Notify_user_when_no_workspace_AI_journey_is_created()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_Consumption_data() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_parameters_as_1_project_id_2_org_id_3_date_IST_4_workspace_id_5_API_calls_6_tokens_7_type_of_llm()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_captured_data_1_project_id_2_org_id_3_date_IST_4_workspace_id_5_API_calls_6_tokens_7_type_of_llm()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_data_should_flow_to_Oracle_location_shared_below_on_a_daily_frequency()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_file_format_in_CSV() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_downloaded_files_populated_parameters()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_downloaded_files_populated_parameters_1_project_id_2_workspace_id_3_service_id_date_level_which_can_be_aggregated_by_Oracle_Team()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_some_fields_to_be_populated_from_AI() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_oracle_data_is_correct() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_folder_structure_is_proper_as_per_PRD() throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_the_billing_data_to_be_in_csv_format()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_user_able_to_view_folder_is_added_under_new_date()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_If_folder_structure_doesnt_exist_new_folder_will_be_created()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_sent_for_AI_API_calls_made_during_design_time_training_the_content_for_a_specific_workspace_ID_and_project_ID()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_sent_for_AI_API_calls_made_during_run_time_for_a_specific_workspace_ID_and_project_ID()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_not_sent_for_Multi_Lingual_API_translation_calls()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_accurately_associated_with_the_correct_workspace_ID_and_project_ID()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_sent_for_multiple_AI_API_calls_made_in_both_design_time_and_run_time_within_the_same_workspace_and_project()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_sent_correctly_when_switching_between_different_workspaces_within_the_same_project()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_sent_correctly_when_working_across_multiple_projects()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_the_format_and_content_of_the_consumption_details_sent_for_AI_API_calls()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_consumption_details_are_sent_in_real_time_or_within_an_acceptable_delay_after_the_AI_API_calls_are_made()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_the_systems_behavior_when_an_AI_API_call_fails_during_design_time_or_run_time()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_that_historical_consumption_details_for_past_AI_API_calls_in_both_design_time_and_run_time_are_accessible_and_accurate()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_the_systems_performance_when_a_large_number_of_AI_API_calls_are_made_simultaneously_in_both_design_time_and_run_time()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_Verify_single_CSV_file_will_be_generated_with_IST_time()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_Verify_Beta_Environment_will_also_be_associated_with_the_Project_ID()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_consumption_populated_in_the_respective_consumption_ids()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
//	public boolean To_verify_Inference_request_time_would_be_considered_for_populating_the_Consumption_API()
//			throws InterruptedException, IOException {
//		return false;
//	}
//
	public boolean To_verify_user_able_to_view_the_AI_Tab_in_Analytics() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Export_button_2() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_click_on_the_Export_button_2() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_downloaded_file() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_downloaded_file_in_excel() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_download_the_analytics_file() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_download_the_analytics_file_multiple_times()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Export_Data_popup() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Export_data_for_the_range_field_in_the_popup()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_selected_date_range_which_is_selected_in_the_Date_picker_while_export()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_File_name_field() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_enter_the_File_Name_field() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_enter_the_minimum_character_field() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_enter_the_maximum_character_field() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_error_message_when_enters_above_the_minimum_character_field()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_error_message_when_enters_above_the_maximum_character_field()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_error_message_if_user_enters_empty_character_in_the_File_Name_field()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_View_Export_Summary_links_in_the_Export_popup()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_click_View_Export_Summary_links_in_the_Export_popup()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Export_Summary_Page() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_AI_summary_details_in_the_Export__Summary__Page()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Summary_headers_as_1_SNo_2_File_Name_3_Date_Range_4_Previous_Data_5_Created_On_6_Expiry_Date()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_download_option() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_exported_file_consist_of_different_tabs_for_each_section()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_Total_Utterances_is_displayed_in_separate_tabs() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_FAQ_Utterances_is_displayed_in_the_separate_tabs()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_Product_Search_Q_A_Utterances_is_displayed_in_the_separate_tabs()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_Total_utterances_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Total_Utterances_data_count_table_in_the_Total_utterances_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_Total_utterances_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_TOTAL_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Total_Utterances_table_in_the_TOTAL_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_TOTAL_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_FAQ_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_FAQ_UTTERANCES_data_count_table_in_the_FAQ_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_FAQ_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_FAQ_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Total_Utterances_table_in_the_FAQ_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_FAQ_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_PS_Q_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_PS_Q_UTTERANCES_data_count_table_in_the_PS_Q_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_PS_Q_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Date_Range_2024_06_13_2024_06_20_in_the_PS_Q_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Total_Utterances_table_in_the_PS_Q_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_in_the_PS_Q_UTTERANCES_TABLE_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Metrics() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Total_Utterances_Identified_Intents_Unidentified_Intents_as_columns_in_the_TOTAL_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Intent_Triggered_Number_of_Times_Triggered_columns_in_the_TOTAL_UTTERANCES_TABLE()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_TOTAL_UTTERANCES_TABLE()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Total_FAQ_Utterances_Answered_FAQ_Unanswered_FAQ_as_columns_in_the_FAQ_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Content_Tag_Triggered_Number_of_Times_Triggered_columns_in_the_FAQ_UTTERANCES_TABLE()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_FAQ_UTTERANCES_TABLE()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Total_Product_Search_Query_Utterances_Answered_Unanswered_as_columns_in_the_PS_Q_UTTERANCES_tab()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Workspace_Name_Journey_Name_Content_Tag_Triggered_Number_of_Times_Triggered_columns_in_the_PS_Q_UTTERANCES_TABLE()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_Channel_List_Journey_List_Workspace_List_columns_in_the_PS_Q_UTTERANCES_TABLE()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_all_the_data_in_the_table_in_the_date_wise()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_table_data_in_the_ascending_order()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_last_7_days_data_in_the_table()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_previous_data_is_not_inphase()
			throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Exported_Summary() throws InterruptedException, IOException {
		return false;
	}

	public boolean To_verify_user_able_to_view_the_Exported_Summary_data() throws InterruptedException, IOException {
		return false;
	}
}
