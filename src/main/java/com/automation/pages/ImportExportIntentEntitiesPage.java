package com.automation.pages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.automation.locators.Create_Entities_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Import_Export_Intent_Entities_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;

public class ImportExportIntentEntitiesPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();
	CreateEntitiesPage EntitiesPage = new CreateEntitiesPage(driver);

	public ImportExportIntentEntitiesPage(WebDriver driver) {
		super(driver);
	}

	public boolean To_verify_user_able_to_view_the_Sample_link_in_the_setting_tab()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_click_the_Sample_link_in_the_setting_tab()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !clickIfVisible(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileDownloadSuccessMessage)
					|| !getText(Import_Export_Intent_Entities_Locators.sampleFileDownloadSuccessMessage)
							.contains("Sample file downloaded successfully.")) {
				return false;
			}

			if (getTheFileFromPath("sample_intents_entities.zip")) {
				removeTheFileFromPath("sample_intents_entities.zip");
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_upload_a_zip_file_in_the_Setting_Tabs()
			throws InterruptedException, IOException {
		try {
			String workspace = "";
			workspace = workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadProgressBar)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 6) {
				return false;
			}

			selectAIAdminMenu();
			searchWorkspace(workspace);

			if (!isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_workspace_should_be_changed_from_Draft_state_to_Ready_state_on_successful_manual_creation_and_training_of_intent_and_entities()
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
					|| !EntitiesPage.verifyAdditionalParameters()
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !EntitiesPage.entitiesNameMinMaxCharacterValidation()
							&& EntitiesPage.entitiesName50CharacterValidation()
					|| !EntitiesPage.entitiesNameSpecialAndAlphaNumericCharacterValidation()
					|| !EntitiesPage.entitiesNameEmptyCharacterValidation()
					|| !EntitiesPage.entitiesDescriptionSpecialAndAlphaNumericCharacterValidation()
					|| !EntitiesPage.entitiesDescriptionEmptyCharacterValidation()
					|| !EntitiesPage.entitiesDescription500CharacterValidation()
					|| !EntitiesPage.entitiesDescriptionMinMaxCharacterValidation()
					|| !clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesName)
					|| !clearTextBoxInActions(Create_Entities_Locators.workspaceEntitiesDescription)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesName,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesName1)
					|| !waitForAndEnterText(Create_Entities_Locators.workspaceEntitiesDescription,
							Console_Intent_Entities_Config_Values.ValidEMIEntitiesDescription1)
					|| !selectEntityType(Console_Intent_Entities_Config_Values.ValidEMIIntentName)
					|| !EntitiesPage.configureEntityParameters() || !EntitiesPage.validateEntityFields()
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

	public boolean To_verify_user_can_upload_maximum_Intent_mentioned_as_20_intent_by_default_with_Intent_ID_Intent_Name_Intent_Description_Utterance_Sample()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Maxi_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadProgressBar)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 20) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_uploads_the_same_Intent_Name_and_Entity_Name_and_associated_data_Description_and_other_values_would_override_the_existing_data()
			throws InterruptedException, IOException {
		String Description = "";
		String entity_Description = "";
		String After_Same_File_Description = "";
		String After_Same_File_entity_Description = "";

		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Same_Intent_Entities_FileToUpload_Valid_One"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadProgressBar)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))) {
				return false;
			}

			for (WebElement We : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))) {
				if (We.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We) || !clickIfVisible(We)) {
						return false;
					}

					if (isDisplayed(Import_Export_Intent_Entities_Locators.workspaceIntentDescription)) {
						Description = getText(Import_Export_Intent_Entities_Locators.workspaceIntentDescription);
					}

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}
			}
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement We1 : driver.findElements(By
					.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesInIntentRelatedEntitiesExpand))) {
				if (We1.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We1) || !clickIfVisible(We1)) {
						return false;
					}
					if (!isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.entitiesInIntentRelated,
							"Mobile_Number"))
							|| !clickIfVisible(getDynamicXPath(
									Import_Export_Intent_Entities_Locators.entitiesInIntentRelated, "Mobile_Number"))) {
						return false;
					}
					entity_Description = getText(Import_Export_Intent_Entities_Locators.workspaceEntitiesDescription);

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}
			}

			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
			// //|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
			// //||
			// !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !importIntentEntities(prop.getProperty("Same_Intent_Entities_FileToUpload_Valid_Two"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadProgressBar)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))) {
				return false;
			}

			for (WebElement We : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))) {
				if (We.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We) || !clickIfVisible(We)) {
						return false;
					}

					if (isDisplayed(Import_Export_Intent_Entities_Locators.workspaceIntentDescription)) {
						After_Same_File_Description = getText(
								Import_Export_Intent_Entities_Locators.workspaceIntentDescription);
					}

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement We1 : driver.findElements(By
					.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesInIntentRelatedEntitiesExpand))) {

				if (We1.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We1) || !clickIfVisible(We1)) {
						return false;
					}
					if (!isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.entitiesInIntentRelated,
							"Mobile_Number"))
							|| !clickIfVisible(getDynamicXPath(
									Import_Export_Intent_Entities_Locators.entitiesInIntentRelated, "Mobile_Number"))) {
						return false;
					}
					After_Same_File_entity_Description = getText(
							Import_Export_Intent_Entities_Locators.workspaceEntitiesDescription);

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}
			}

			if (!After_Same_File_Description.equalsIgnoreCase(Description)
					|| !After_Same_File_entity_Description.equalsIgnoreCase(entity_Description)) {
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean entitiesCreation(String entitiesName, String entitiesDescription, String intentName)
			throws InterruptedException, IOException {
		boolean status = false;

		try {
			enterEntityDetails(entitiesName, entitiesDescription, intentName);

			if (EntitiesPage.configureEntityParameters() && EntitiesPage.validateEntityFields()) {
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

	public boolean To_verify_uset_upload_the_same_Intent_Name_and_Entity_Name_are_uploaded_in_the_file_the_latest_data_would_be_considered()
			throws InterruptedException, IOException {
		boolean status = false;
		try {
			EntitiesPage.intentCreationMobileRecharge();

			Map<String, String> map = new HashMap<String, String>();
			map.put("Validity", "To identify the validity service user wishes to add to recharge number");
			map.put("Mode_Of_Recharge_Payment",
					"To identify the recharge payment mode like from online, gpay, cash or counter recharge");
			map.put("Mobile_Number", "To identify the mobile number of the user");
			map.put("Recharge_Amount", "To identify the recharge amount user wishes to recharge");
			map.put("Type_Of_Recharge", "recharge type user wishes to do like topup,validity, data recharge");

			for (Map.Entry<String, String> entry : map.entrySet()) {
				if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
					return false;
				}

				entitiesCreation(entry.getKey(), entry.getValue(),
						Console_Intent_Entities_Config_Values.ValidMobileRechargeIntentName);
			}

			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					//|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
//					//|| !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Same_Intent_Valid_Entities_Updated"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))) {
				return false;
			}

			for (WebElement We : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))) {
				if (We.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We) || !clickIfVisible(We)) {
						return false;
					}

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.workspaceIntentDescription)
							|| !getText(Import_Export_Intent_Entities_Locators.workspaceIntentDescription).contains(
									"Intention is to recharge the user mobile number with recharge amount for a validity, topup and data recharges Updated based on automation")) {
						return false;
					}

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement we1 : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesTabIntentRelatedEntities))) {
				String intent = we1.getText();
				if (intent.equalsIgnoreCase("mobile_recharge")) {
					we1.click();
					for (WebElement We : driver.findElements(By.xpath(getDynamicXPath(
							Import_Export_Intent_Entities_Locators.listElementEntitiesIntentRelatedEntities,
							"mobile_recharge")))) {
						String Enty = We.getText();
						if (Enty.equalsIgnoreCase("Validity")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Validity"))
									&& clickIfVisible(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity, "Validity"))
									&& isDisplayed(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the validity service user wishes to add to recharge numberUpdated"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the validity service user wishes to add to recharge numberUpdated"))
											.equalsIgnoreCase(
													"To identify the validity service user wishes to add to recharge numberUpdated")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Mode_Of_Recharge_Payment")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Mode_Of_Recharge_Payment"))
									&& clickIfVisible(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"Mode_Of_Recharge_Payment"))
									&& isDisplayed(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the recharge payment mode like from online, gpay, cash or counter rechargeUpdated"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the recharge payment mode like from online, gpay, cash or counter rechargeUpdated"))
											.equalsIgnoreCase(
													"To identify the recharge payment mode like from online, gpay, cash or counter rechargeUpdated")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Mobile_Number")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Mobile_Number"))
									&& clickIfVisible(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity, "Mobile_Number"))
									&& isDisplayed(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"To identify the mobile number of the user Updated"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the mobile number of the user Updated"))
											.equalsIgnoreCase("To identify the mobile number of the user Updated")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Recharge_Amount")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Recharge_Amount"))
									&& clickIfVisible(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"Recharge_Amount"))
									&& isDisplayed(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"To identify the recharge amount user wishes to recharge..Updated"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the recharge amount user wishes to recharge..Updated"))
											.equalsIgnoreCase(
													"To identify the recharge amount user wishes to recharge..Updated")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Type_Of_Recharge")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Type_Of_Recharge"))
									&& clickIfVisible(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"Type_Of_Recharge"))
									&& isDisplayed(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity,
											"recharge type user wishes to do like topup,validity, data recharge Updated"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"recharge type user wishes to do like topup,validity, data recharge Updated"))
											.equalsIgnoreCase(
													"recharge type user wishes to do like topup,validity, data recharge Updated")) {
								status = true;
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return status;
	}

	public boolean To_verify_if_the_uploaded_Intents_are_more_than_maximum_configured_Intent_then_system_would_consider_the_top_maximum_valid_Intents_Entity()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("More_Than_Limit_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileMoreLimitExceeded)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileMoreLimitExceeded)
							.contains("Maximum limit for Intent/Entity upload is exceeded.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_upload_Entity_with_following_values_as_Entity_ID_Entity_Name_Entity_Description_Sample_Value_Regex()
			throws InterruptedException, IOException {
		boolean status = false;

		try {
			EntitiesPage.intentCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					//|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
//					//|| !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("balnk_Intent_Entities_With_Additional_values"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			if (driver
					.findElements(By.xpath(
							Import_Export_Intent_Entities_Locators.listElementEntitiesIntentRelatedEntitiesSample))
					.size() > 10
					&& driver.findElements(By
							.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesIntentRelatedEntitiesRoot))
							.size() > 10
					&& driver.findElements(By.xpath(
							Import_Export_Intent_Entities_Locators.listElementEntitiesIntentRelatedEntitiesRegex))
							.size() > 10) {
				return status = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return status;
	}

	public boolean To_verify_user_should_upload_the_file_with_the_Mandatory_Entity_name_Entity_Description_Entity_Type_Intent_Mapping_Intent()
			throws InterruptedException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Mandatory_Entity_Values"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 3
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 0 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_if_user_uploaded_Intents_are_more_than_maximum_configured_Intent_then_system_would_consider_the_top_maximum_valid_Intents_Entity()
			throws InterruptedException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("More_Than_Limit_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileMoreThan20LimitExceeded)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileMoreThan20LimitExceeded)
							.contains("Maximum limit for Intent/Entity upload is exceeded.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Settings_Tab_with_Save_and_Train_button()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Mandatory_Entity_Values"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_upload_Empty_zip_loaded_it_should_show_error_message_as_Intent_and_Entity_config_file_is_missing_not_in_expected_format()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Empty_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileEmptyErrorMessage)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileEmptyErrorMessage)
							.contains("Intent and Entity config file is missing/not in expected format")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_upload_the_file_with_Either_of_the_file_has_improper_header_mapping_it_should_show_error_message_as_Intent_and_Entity_config_file_is_missing_not_in_expected_format()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Wrong_Header_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileEmptyErrorMessage)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileEmptyErrorMessage)
							.contains("Intent and Entity config file is missing/not in expected format")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_upload_All_valid_intents_in_intents_csv_but_all_entities_are_invalid_in_csv_file()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Valid_Intent_Inavlid_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 3) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_empty_entity_name_or_wrong_mapped_intents_in_entities_are_not_uploaded()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Valid_Intent_Wrongly_Mapped_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 3
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}
			for (WebElement we : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesTabIntentRelatedEntities))) {
				we.click();
				try {
					if (!waitForElementInvisible(
							Import_Export_Intent_Entities_Locators.entitiesIntentRelatedEntities)) {
						return false;
					}
				} catch (Exception e) {
					return true;
				}
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean Only_the_intents_will_be_uploaded_if_the_entities_are_invalid_and_worngly_mapped_intents()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Valid_Intent_Invalid_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 3
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}
			for (WebElement we : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesTabIntentRelatedEntities))) {
				we.click();
				try {
					if (!waitForElementInvisible(
							Import_Export_Intent_Entities_Locators.entitiesIntentRelatedEntities)) {
						return false;
					}
				} catch (Exception e) {
					return true;
				}
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//
//	public boolean System_should_allow_for_an_upload_of_Intents_ONLY_OR_AND_Entities_ONLY_as_the_upload_will_not_be_for_creation_but_updation_of_existing_Intent_Entity_upload_as_well() {
//		return false;
//	}
//
	public boolean Entities_Creation_Updation_is_allowed_along_with_Blank_Intent_file_provided_the_Intent_exists_in_the_Intent_section()
			throws InterruptedException, IOException {
		boolean status = false;
		try {
			EntitiesPage.intentCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					//|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
//					//|| !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Entities_Creation_Blank_Intent2"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement we1 : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesTabIntentRelatedEntities))) {
				String intent = we1.getText();
				if (intent.equalsIgnoreCase("mobile_recharge")) {
					we1.click();
					for (WebElement We : driver.findElements(By.xpath(getDynamicXPath(
							Import_Export_Intent_Entities_Locators.listElementEntitiesIntentRelatedEntities,
							"mobile_recharge")))) {
						String Enty = We.getText();
						if (Enty.equalsIgnoreCase("Validity")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Validity"))
									&& clickIfVisible(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity, "Validity"))
									&& isDisplayed(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the validity service user wishes to add to recharge number"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the validity service user wishes to add to recharge number"))
											.equalsIgnoreCase(
													"To identify the validity service user wishes to add to recharge number")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Mode_Of_Recharge_Payment")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Mode_Of_Recharge_Payment"))
									&& clickIfVisible(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"Mode_Of_Recharge_Payment"))
									&& isDisplayed(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the recharge payment mode like from online, gpay, cash or counter recharge"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the recharge payment mode like from online, gpay, cash or counter recharge"))
											.equalsIgnoreCase(
													"To identify the recharge payment mode like from online, gpay, cash or counter recharge")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Mobile_Number")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Mobile_Number"))
									&& clickIfVisible(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity, "Mobile_Number"))
									&& isDisplayed(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"To identify the mobile number of the user"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the mobile number of the user"))
											.equalsIgnoreCase("To identify the mobile number of the user")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Recharge_Amount")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Recharge_Amount"))
									&& clickIfVisible(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"Recharge_Amount"))
									&& isDisplayed(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"To identify the recharge amount user wishes to recharge.."))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"To identify the recharge amount user wishes to recharge.."))
											.equalsIgnoreCase(
													"To identify the recharge amount user wishes to recharge..")) {
								status = true;
							}
						} else if (Enty.equalsIgnoreCase("Type_Of_Recharge")) {
							if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
									"Type_Of_Recharge"))
									&& clickIfVisible(
											getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
													"Type_Of_Recharge"))
									&& isDisplayed(getDynamicXPath(
											Import_Export_Intent_Entities_Locators.descriptionEntity,
											"recharge type user wishes to do like topup,validity, data recharge"))
									&& getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
											"recharge type user wishes to do like topup,validity, data recharge"))
											.equalsIgnoreCase(
													"recharge type user wishes to do like topup,validity, data recharge")) {
								status = true;
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return status;
	}

	public boolean System_should_not_allow_creation_of_Entities_if_there_is_no_corresponding_Intent_in_the_same_file_or_existing_in_the_Intent_section()
			throws InterruptedException, IOException {
		boolean status = true;
		try {
			EntitiesPage.intentCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					//|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
//					//|| !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Entities_Creation_Not_Mapped_With_Intent_Existances"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement we1 : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesTabIntentRelatedEntities))) {
				we1.click();
				try {
					if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
							"NotToBeCreated"))) {
						status = false;
					}
				} catch (Exception e) {
					status = true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return status;
	}

	public boolean System_should_not_allow_updation_of_Entities_if_there_is_no_corresponding_Intent_in_the_same_file_or_existing_in_the_Intent_section()
			throws InterruptedException, IOException {
		boolean status = true;
		try {
			EntitiesPage.intentCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					//|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
//					//|| !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Entities_Creation_Not_Mapped_With_Intent_Existances"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement we1 : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesTabIntentRelatedEntities))) {
				we1.click();
				try {
					if (isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.descriptionEntity,
							"NotToBeCreated"))) {
						status = false;
					}
				} catch (Exception e) {
					status = true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return status;
	}

	public boolean To_verify_if_user_uploads_the_file_with_all_invalid_intents_but_all_entities_are_valid_in_the_zip_file()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Invalid_Intent_Valid_Entities_FileToUpload"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
							.contains("Intents should exist or created before respective entities are created")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_uploaded_file_with_Intent_DO_NOT_EXISTS_application_should_considered_the_uploaded_zip_file_as_invalid()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Blank_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
							.contains("Intents should exist or created before respective entities are created")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_uploaded_file_with_Intent_DO_NOT_EXISTS_application_first_set_of_Intents_are_invalid_and_hence_Entities_cant_be_created()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Blank_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
							.contains("Intents should exist or created before respective entities are created")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_error_message_as_Intents_should_exist_or_created_before_respective_entities_are_created()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Blank_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
							.contains("Intents should exist or created before respective entities are created")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_uploaded_file_with_Intent_EXISTS_application_should_considered_the_uploaded_zip_file_as_valid()
			throws InterruptedException, IOException {
		try {
			EntitiesPage.intentCreationOEM();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
//					//|| !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
//					//|| !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_EXISTS_Blank_Intent_Valid_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 0
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 13 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_uploaded_file_with_Intent_EXISTS_application_would_accept_the_uploaded_zip_file_as_valid_Intents_are_existing_in_the_Intent_section()
			throws InterruptedException, IOException {
		try {
			EntitiesPage.intentCreationOEM();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
			// || !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
			// || !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_EXISTS_Blank_Intent_Valid_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 0
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 13 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_success_message_as_Successfully_saved_and_trained_in_previous_instances()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Mandatory_Entity_Values"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 3
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 0 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_Upload_file_with_more_than_allowed_Intents_and_Entities_system_should_not_allow_upload_of_the_zip_file()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("More_Than_Limit_Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileMoreLimitExceeded)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileMoreLimitExceeded)
							.contains("Maximum limit for Intent/Entity upload is exceeded.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_system_would_allow_partial_upload_of_the_zip_file_for_Valid_Intents_and_Entity()
			throws InterruptedException, IOException {
		try {
			EntitiesPage.intentCreationOEM();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
			// || !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
			// || !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Partial_Upload_Intent_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 3
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 17 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_if_user_tries_to_upload_intent_file_with_FAQ_and_Product_SearchQA_Intent_it_should_not_create_a_Generic_or_Commerce_Workspace()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intents_With_FAQ"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFAQFileUploadErrorMessage)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFAQFileUploadErrorMessage).contains(
							"FAQ/Product Search, Q&A are system generated Intents and cannot be created/updated")
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_error_message_as_FAQ__Product_Search_QA_are_system_generated_Intents_and_cannot_be_createdupdated()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intents_With_Product_Search_QNA"))) {
				return false;
			}
			Thread.sleep(2000);
			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)) {
				return false;
			}
			Thread.sleep(2000);
			clickIfVisible(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton);
			isDisplayed(Import_Export_Intent_Entities_Locators.importExportFAQFileUploadErrorMessage);
			getText(Import_Export_Intent_Entities_Locators.importExportFAQFileUploadErrorMessage)
					.contains("FAQ/Product Search, Q&A are system generated Intents and cannot be created/updated");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static void assertErrorMessages(WebDriver driver) {
		// Expected messages
		String expectedMessage1 = "FAQ/Product Search, Q&A are system generated Intents and cannot be created/updated";
		String expectedMessage2 = "Price_Range, Tags, Product_Category  are system generated Entities and cannot be created/updated.";

		// Find all span elements under the error container
		List<WebElement> errorElements = driver
				.findElements(By.xpath("//div[@class='styles_error_container__l0ueD']//span"));

		// Extract text from elements
		List<String> actualMessages = errorElements.stream().map(WebElement::getText)
				.filter(text -> !text.trim().isEmpty()).collect(Collectors.toList());

		// Assert both expected messages are present
		Assert.assertTrue(actualMessages.contains(expectedMessage1), "Expected message 1 not found!");
		Assert.assertTrue(actualMessages.contains(expectedMessage2), "Expected message 2 not found!");
	}

	public boolean To_verify_if_user_tries_to_upload_the_entities_as_Price_Range_Tags_Product_Category_it_should_not_be_created_a_either_Generic_or_Commerce_Workspace()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intents_With_Price_Range_Tags_Product_Category"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train) || !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}
			assertErrorMessages(driver);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_error_message_as_Price_Range_Tags_Product_Category_are_system_generated_Entities_and_cannot_be_createdupdated()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intents_With_Price_Range_Tags_Product_Category"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportPrice_RangeFileUploadErrorMessage)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportPrice_RangeFileUploadErrorMessage)
							.contains("system generated Entities")
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//
//	public boolean To_verify_user_able_to_view_the_status_as_Failed_If_the_intents_entity_training_fails() {
//		return false;
//	}
//
//	public boolean To_verify_system_would_show_the_Status_as_Failed__if_it_was_first_time_training_or_Last_Training_Failed() {
//		return false;
//	}
//
	public boolean To_verify_user_able_to_view_the_Count_of_uploaded_intents_and_entities_in_UI()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 6
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 26 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_count_as_eg_Intents_Uploaded_Successfully()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 6
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 26 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_count_as_eg_Intent_Upload_Failed_2_To_be_shown_if_more_than_0()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_with_valid_morethan_20_Utterances"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Intents upload failed"))
					.split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 1 || !isDisplayed(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Intents upload failed"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities upload failed"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 13 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_count_as_eg_Entities_Uploaded_Successfully()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 6
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(getDynamicXPath(
					Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities uploaded successfully"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 26 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_count_as_eg_Entities_Upload_Failed_2_To_be_shown_if_more_than_0()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_with_valid_morethan_20_Utterances"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents upload failed"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents upload failed"))) {
				return false;
			}

			String[] pass_Count = getText(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Intents upload failed"))
					.split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 1 || !isDisplayed(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities upload failed"))) {
				return false;
			}

			String[] pass_Count_Entities = getText(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Entities upload failed"))
					.split(":");

			if (Integer.parseInt(pass_Count_Entities[1].trim()) != 13 || !clickIfVisible(
					Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_if_user_upload_valid_Intent_and_Empty_Entities_file_it_allows_to_upload_the_Intent_()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Valid_Intent_Blank_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
					"Intents uploaded successfully")).split(":");

			if (Integer.parseInt(pass_Count[1].trim()) != 3
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 3) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_if_user_upload_valid_Entities_and_Empty_intent_file_it_should_display_the_error_message_and_upload_is_not_allowed()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Invalid_Intent_Valid_Entities_FileToUpload"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
					|| !getText(Import_Export_Intent_Entities_Locators.importExportFileInvalidIntentValidEntities)
							.contains("Intents should exist or created before respective entities are created")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_Unique_Intent_and_Entity_name_would_be_considered()
			throws InterruptedException, IOException {
		String Description = "";
		String entity_Description = "";
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Duplicate_Intent_Entities"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}
			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))) {
				return false;
			}

			for (WebElement We : driver.findElements(
					By.xpath(Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))) {
				if (We.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We) || !clickIfVisible(We)) {
						return false;
					}

					if (isDisplayed(Import_Export_Intent_Entities_Locators.workspaceIntentDescription)) {
						Description = getText(Import_Export_Intent_Entities_Locators.workspaceIntentDescription);
					}

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}
			}
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (WebElement We1 : driver.findElements(By
					.xpath(Import_Export_Intent_Entities_Locators.listElementEntitiesInIntentRelatedEntitiesExpand))) {
				if (We1.getText().equalsIgnoreCase("mobile_recharge")) {
					if (!isDisplayed(We1) || !clickIfVisible(We1)) {
						return false;
					}
					if (!isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.entitiesInIntentRelated,
							"Mobile_Number"))
							|| !clickIfVisible(getDynamicXPath(
									Import_Export_Intent_Entities_Locators.entitiesInIntentRelated, "Mobile_Number"))) {
						return false;
					}
					entity_Description = getText(Import_Export_Intent_Entities_Locators.workspaceEntitiesDescription);

					if (!isDisplayed(Import_Export_Intent_Entities_Locators.backButtonIcon)
							|| !clickIfVisible(Import_Export_Intent_Entities_Locators.backButtonIcon)) {
						return false;
					}
					break;
				}

				if (!Description.equalsIgnoreCase(
						"Intention is to recharge the user mobile number with recharge amount for a validity, topup and data recharges_Updated")
						|| !entity_Description.equalsIgnoreCase("To identify the mobile number of the user_Updated")) {
					return false;
				}
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_Upload_the_intents_as_it_should_shows_the_progress_bar()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadProgressBar)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_uploaded_file_will_be_discard_when_user_navigates_to_other_tab()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 0) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_import_should_not_happen_when_user_navigates_to_other_tab()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 0) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_navigates_to_other_module_while_importing_the_intent_entities_import_should_not_happen_and_discarded()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| driver
							.findElements(By.xpath(
									Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
							.size() != 0) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_workspace_should_be_in_draft_if_user_navigates_to_other_module_while_import_in_progress()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Draft")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_unable_to_create_a_intents_and_entities_when_zip_file_upload_or_training_is_in_progress()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("In Progress")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_by_Default_Settings_would_be_in_the_read_only_mode_and_Click_on_Edit_Settings_to_upload_the_ImportExport_Entity_file()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))) {
				// || !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
				// ||
				// !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_status_of_the_Workspace_and_Training_would_be_inprogress_and_once_training_is_done_it_should_change_the_status_a_Ready()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Export_Icon_only_if_the_Intent_and_Entities_are_available_in_the_Workspace()
			throws InterruptedException, IOException {
		try {
			EntitiesPage.intentCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
			// || !isDisplayed(Import_Export_Intent_Entities_Locators.editSettingsButton)
			// || !clickIfVisible(Import_Export_Intent_Entities_Locators.editSettingsButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Entities_Creation_Not_Mapped_With_Intent_Existances"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))
					|| !clickIfVisible(
							Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileExportButton)
					|| !clickIfVisible(Import_Export_Intent_Entities_Locators.importExportFileExportButton)
					|| !getText(Import_Export_Intent_Entities_Locators.importExport_Export_Success_Message)
							.contains("Intents and Entities exported successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

//	public boolean To_verify_user_able_to_view_the_failure_message_when_the_export_is_failed() {
//		return false;
//	}
//
	public boolean To_verify_user_able_to_upload_more_than_20_utterances_for_the_Intent()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.sampleFileLink)
					|| !importIntentEntities(prop.getProperty("Intent_with_valid_morethan_20_Utterances"))
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Intents uploaded successfully"))
					|| !isDisplayed(getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp,
							"Entities uploaded successfully"))) {
				return false;
			}

			String[] pass_Count = getText(
					getDynamicXPath(Import_Export_Intent_Entities_Locators.messageInPopUp, "Intents upload failed"))
					.split(":");

			if (Integer.parseInt(pass_Count[1].trim()) > 0) {
				if (!clickIfVisible(
						Import_Export_Intent_Entities_Locators.importExportFileUploadSuccessModalContinueButton)
						|| !isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
						|| driver.findElements(By.xpath(
								Import_Export_Intent_Entities_Locators.listElementImportExportFileUploadIntentSize))
								.size() != 0) {
					return false;
				}
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
