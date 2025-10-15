package com.automation.pages;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.automation.config.ConfigManager;
import com.automation.locators.Commerce_Workspace_Locators;
import com.automation.locators.Create_Intent_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.automation.values.Console_Intent_Entities_Config_Values;
import com.aventstack.extentreports.ExtentTest;
import com.opencsv.exceptions.CsvException;

public class CommerceWorkspacePage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();
	String globalWorkspaceName = "";

	public CommerceWorkspacePage(WebDriver driver) {
		super(driver);
	}

	CreateEntitiesPage entitiesPage = new CreateEntitiesPage(driver);

	public String chooseProject(String projectName) {
		return "//div[contains(text(),'" + projectName + "')]";
	}

	public WebElement entitiesName(int i) {
		WebElement we = driver.findElement(By.xpath("(//*[@data-testid='entity-global-entities-testid'])[" + i + "]"));
		return we;
	}

	public static boolean isCategoriesOrdered(List<String> categories) {
		boolean status = false;
		for (int i = 0; i < categories.size() - 1; i++) {
			// Check if the current element is greater than the next element
			if (categories.get(i).compareTo(categories.get(i + 1)) > 0) {
				status = true;
			} else {
				status = false;
			}
		}
		return status;
	}

	public String tabSelection(String text) {
		return "//nav/div/div/div[contains(text(),'" + text + "')]";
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

//	public boolean To_verify_post_creation_of_the_first_category_user_would_be_able_to_add_the_content_and_create_a_new_category_from_the_dropdown()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		try {
//			loggerInfo("Starting category creation and content addition test...");
//
//			workspaceCommerceCreation();
//			ContentTabNavigation("GupShup");
//			workspaceLinks(Console_8_0_Config.url);
//			loggerInfo("Workspace links added successfully.");
//
//			if (!workspaceStatusMethod().contains("Ready")) {
//				return false;
//			}
//
//			ContentTabNavigationEditContent("Files");
//			workspaceFiles(Console_8_0_Config.allFormatFiles);
//			loggerInfo("Files uploaded successfully.");
//
//			if (!workspaceStatusMethod().contains("Ready")) {
//				return false;
//			}
//
//			ContentTabNavigationEditContent("TextInput");
//			workspaceTextInput(Console_8_0_Config.text);
//			loggerInfo("Text input added successfully.");
//
//			if (!workspaceStatusMethod().contains("Ready")) {
//				return false;
//			}
//
//			status = true;
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			loggerInfo("Test execution completed.");
//		}
//		return status;
//	}

	public boolean To_verify_user_able_to_View_Click_AI_Menu_in_the_left_side_of_the_pane()
			throws InterruptedException, IOException {
		if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
				|| !getText(Commerce_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page)
						.contains("Workspace")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_Create_your_own_AI_powered_workflows_and_take_full_control_of_your_chatbot_responses_by_easily_integrating_with_your_data_sources_message_in_the_header()
			throws InterruptedException, IOException {
		if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
				|| !isDisplayed(Commerce_Workspace_Locators.unified_Project_Create_Own_Message)
				|| !getText(Commerce_Workspace_Locators.unified_Project_Create_Own_Message)
						.contentEquals(Console_8_0_Config.Workspace_Welcome_Message)) {
			return false;
		}
		return true;
	}

//	public boolean To_verify_user_able_to_view_the_Create_your_personalized_AI_workspace_enabling_content_creation_refining_intents_entities_and_instructing_AI_models_for_optimal_performance_message_with_No_Data_Workspace_Created_if_there_is_no_workspace_is_available()
//			throws InterruptedException, IOException {
//		boolean status = false;
//		changingProject("ai_project5");
//		loggerInfo("Project Selected !!!!!");
//		!isDisplayed(unified_Project_No_Data_Workspace_Message);
//		String text = getText(unified_Project_No_Data_Workspace_Message);
//		loggerInfo("Navigated to the Home Page " + text + " !!!!!!!");
//		if (text.contentEquals("No Data Workspace Created")) {
//			status = true;
//		}
//		loggerInfo("End of test scripts!!!!!!!");
//		return status;
//	}

	public boolean To_verify_user_able_to_view_click_Create_Workspace_button()
			throws InterruptedException, IOException {
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Commerce_Workspace_Locators.modal_Title)
					|| !getText(Commerce_Workspace_Locators.modal_Title)
							.contentEquals("Select a template or start from scratch")
					|| !isDisplayed(Commerce_Workspace_Locators.templateCloseButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.templateCloseButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Select_a_template_or_start_from_scratch_prompt_with_Start_from_Scratch_Commerce_option()
			throws InterruptedException, IOException {
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.templateCloseButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.templateCloseButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_select_the_commerce_option() throws InterruptedException, IOException {
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_create_a_workspace_with_default_workspace_Name()
			throws InterruptedException, IOException {
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !getText(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)
							.contains("created successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Domain_below_the_Commerce_Workspace_Name()
			throws InterruptedException, IOException {
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !isDisplayed(Commerce_Workspace_Locators.intentSuccessMessageToastCloseButton)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceDomainText)
					|| !getText(Commerce_Workspace_Locators.createWorkspaceDomainText).contains("Commerce")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Duplicate_Workspace_name_please_add_another_name_if_he_tries_a_duplicate_name()
			throws InterruptedException, IOException, IOException {
		String homeDir = System.getProperty("user.home");
		String Path = homeDir + "/Documents/Unified_Console_AI_Admin/src/test/resources/files/Import_Export_Files/";
		String WorkspaceName = "";
		try {
			WorkspaceName = workspaceCommerceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))
					|| !importIntentEntities(prop.getProperty("Intent_Entities_FileToUpload_Valid"))) {
				return false;
			}

			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.createDuplicateWorkspaceSuccessMessage)
					|| !getText(Generic_Workspace_Locators.createDuplicateWorkspaceSuccessMessage)
							.contains("Duplicate Workspace name, please add another name")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Workspace_name_changed_from_Previous_to_New_when_user_edits_the_workspace_Name()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "Auto" + textGenerator();
		String BeforeEdittext;
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)) {
				return false;
			}

			BeforeEdittext = getText(Generic_Workspace_Locators.workspaceNameBeforeEdit);

			if (!clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !getText(Generic_Workspace_Locators.createWorkspaceSuccessMessage).contains(BeforeEdittext)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_workspace_saved_message_as_Workspace_WSXXX_created_successfully()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "Auto" + textGenerator();
		boolean stat = false;
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField, WorkspaceName)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !getText(Generic_Workspace_Locators.createWorkspaceSuccessMessage).contains("Success")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();

			stat = false;
		}
		return stat;
	}

	public boolean To_verify_user_able_to_enter_the_maximum_character_count_for_the_workspace_will_be_30_characters_limit()
			throws InterruptedException, IOException {
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Commerce_Workspace_Locators.workspaceEditField)
					|| !enterText(Commerce_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_MoreThan30Count)
					|| !isDisplayed(Commerce_Workspace_Locators.moreThan30CharacterErrorMessage)
					|| !getText(Commerce_Workspace_Locators.moreThan30CharacterErrorMessage)
							.contains("Please ensure the Name is within 30 characters")
					|| !clearSelectAllTextBoxInActions(Commerce_Workspace_Locators.workspaceEditField)
					|| !enterText(Commerce_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_With_Not_Valid_SpecialSymbol)
					|| !isDisplayed(Commerce_Workspace_Locators.specialCharacterErrorMessage)
					|| !getText(Commerce_Workspace_Locators.specialCharacterErrorMessage).contains(
							"Please enter valid characters. Only alphanumeric, underscore, hyphen and brackets are allowed.")
					|| !clearSelectAllTextBoxInActions(Commerce_Workspace_Locators.workspaceEditField)
					|| !enterText(Commerce_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_WithSpecialSymbol)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_view_and_click_on_Content_tab() throws InterruptedException, IOException {
		String WorkspaceName = "Auto" + textGenerator();
		try {
			if (!clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Commerce_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.commerceTemplate)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Commerce_Workspace_Locators.workspaceEditField)
					|| !enterText(Commerce_Workspace_Locators.workspaceEditField, WorkspaceName)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Commerce_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(tabSelection("Content"))
					|| !getText(Commerce_Workspace_Locators.contentPage).contains("Content Folder")
					|| !isDisplayed(Commerce_Workspace_Locators.contentibutton)
					|| !actionMoveToElement(Commerce_Workspace_Locators.contentibutton).contains(
							"Select/Create a mandatory Content tag to organize content. Your custom-created content-tag link directly to uploaded content, enabling efficient filtering and mapping of FAQs.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_and_click_on_the_Content_Category_dropdown()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		try {
			if (!ContentTabNavigation() || !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !getText(Commerce_Workspace_Locators.workspaceContentTagPrompt).contains("New Content tag")
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Cancel_Button)
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Cancel_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_error_message_as_Please_create_a_content_tag_if_user_tries_to_create_a_content_without_the_Content_Category()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		try {
			if (!ContentTabNavigation() || !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !getText(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train_Content_tag_Error_Message)
							.contains("Please create a content tag")) {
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
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_click_on_the_Content_Category_dropdown()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		try {
			if (!ContentTabNavigation() || !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !getText(Commerce_Workspace_Locators.workspaceContentTagPrompt).contains("New Content tag")
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Cancel_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;

		}
	}

	public boolean To_verify_user_able_to_view_the_New_Category_popup_with_Enter_Content_tag_Name_field_with_Cancel_and_Create_button()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		try {
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "This is test")
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "   ")
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagEmptyValidationMessage)
					|| !getText(Commerce_Workspace_Locators.contentTagEmptyValidationMessage)
							.contains("Please ensure the content tag name has a minimum of 5 characters.")
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField,
							Console_8_0_Config.ContentTag50charcaterValidation)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTag50CharacterValidationMessage)
					|| !getText(Commerce_Workspace_Locators.contentTag50CharacterValidationMessage)
							.contains("Please ensure the content tag name has a maximum of 50 characters.")
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "Test")
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagEmptyValidationMessage)
					|| !getText(Commerce_Workspace_Locators.contentTagEmptyValidationMessage)
							.contains("Please ensure the content tag name has a minimum of 5 characters.")
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "&^*&^*&^&*")
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSpecialCharacterValidationMessage)
					|| !getText(Commerce_Workspace_Locators.contentTagSpecialCharacterValidationMessage)
							.contains("Invalid category name, only alphanumeric and -_. allowed")
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_add_maximum_20_category_for_a_workspace()
			throws InterruptedException, IOException {
		List<String> categories = new ArrayList<>();
		workspaceCommerceCreation();
		ContentTabNavigation("Catalog");
		try {
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready") || !ContentTabNavigation()
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)) {
				return false;
			}
			for (int i = 1; i <= 19; i++) {
				if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
					return false;
				}
				if (!isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
						|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
						|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)) {
					return false;
				}
			}

			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver.findElements(By.xpath(Generic_Workspace_Locators.listElementContentTag))) {
				categories.add(We.getText());
			}

			if (!clickIfVisible("//body") || !isCategoriesOrdered(categories)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "Exceeded")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}

	}

	public boolean To_verify_Create_button_should_be_in_disabled_mode_until_user_enters_the_Category_Name_Field()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		try {
			if (!ContentTabNavigation() || !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| isEnabled(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn) != false
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag21")
					|| !isEnabled(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_message_as_Category_name_already_exits_if_user_enters_the_duplicate_Category_Name_field()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		ContentTabNavigation("ContentTag21");
		try {
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready") || !ContentTabNavigation()
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)) {
				return false;
			}
			if (!isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "ContentTag21")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagDuplicateMessage)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagDuplicateMessage)
					|| !getText(Commerce_Workspace_Locators.contentTagDuplicateMessage)
							.contains("ContentTag21 already exists.")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Category_Tag_created_successfully_success_message_once_user_created_a_category()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			if (!ContentTabNavigation() || !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "ContentTag21")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !clickIfVisible("//body")) {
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
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_By_Default_no_category_would_be_created_available_on_the_Content_Category_dropdown()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			if (!ContentTabNavigation() || !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| driver.findElements(By.xpath(Commerce_Workspace_Locators.listElementDefaultWorkspaceContentTag))
							.size() != 1
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible("//body")) {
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
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_post_creation_of_the_first_category_user_would_be_able_to_add_the_content_and_create_a_new_category_from_the_dropdown()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)) {
				return false;
			}
			if (!isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "Gupshup")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text) || !workspaceStatusMethod().contains("Ready")) {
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
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_Categories_would_display_in_the_order_of_the_creation_in_the_dropdown()
			throws InterruptedException, IOException {
		List<String> categories = new ArrayList<>();
		workspaceCommerceCreation();
		ContentTabNavigation("Catalog");
		try {
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready") || !ContentTabNavigation()
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)) {
				return false;
			}
			for (int i = 1; i <= 19; i++) {
				if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
						|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
						|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
						|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)) {
					return false;
				}
			}

			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver.findElements(By.xpath(Generic_Workspace_Locators.listElementContentTag))) {
				categories.add(We.getText());
			}

			if (!clickIfVisible("//body") || !isCategoriesOrdered(categories)) {
				return false;
			}

			if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
				return false;
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "Exceeded")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}

			return true;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_choose_the_category_from_the_dropdown()
			throws InterruptedException, IOException {
		String val = "";
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)) {
				return false;
			}

			for (int i = 1; i <= 19; i++) {
				if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
						|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
						|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
						|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)) {
					return false;
				}
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver
					.findElements(By.xpath(Commerce_Workspace_Locators.ListElementcontentTagListElement))) {
				if (We.getText().equalsIgnoreCase("ContentTag3")) {
					We.click();
					val = "ContentTag3";
					break;
				}
			}

			if (!val.contains("ContentTag3")) {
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

	public boolean To_verify_user_able_to_define_and_create_the_categories_of_the_content()
			throws InterruptedException, IOException {
		try {
			globalWorkspaceName = workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)) {
				return false;
			}
			if (!isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "Gupshup")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text) || !workspaceStatusMethod().contains("Ready")) {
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

	public boolean To_verify_uploaded_data_or_content_once_mapped_to_the_category_will_be_applied_to_selected_category_only()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
					|| !getText(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
							.contentEquals("Catalogue.zip")) {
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

	public boolean To_verify_one_category_training_is_inprogress_user_not_able_to_create_a_another_category()
			throws InterruptedException, IOException {
		try {
			String statusWorkspace = "";
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)) {
				return false;
			}
			statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				isDisplayed(Commerce_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
				isDisplayed(tabSelection("Content"));
				clickIfVisible(tabSelection("Content"));
				isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag);
				clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag);
				if (!waitForElementInvisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)) {
					return false;
				}
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_create_a_new_category_in_case_the_training_failed_on_content()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurlfail)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionFailed().contains("Failed")
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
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

	public boolean To_verify_failed_category_can_be_added_edited_and_later_can_be_saved_and_trained()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag01");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurlfail)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionFailed().contains("Failed")
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)) {
				return false;
			}

			if (!clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver
					.findElements(By.xpath(Commerce_Workspace_Locators.ListElementcontentTagListElement))) {
				if (We.getText().equalsIgnoreCase("ContentTag01")) {
					We.click();
					break;
				}
			}
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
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

	public boolean To_verify_status_of_the_category_is_maintained_in_four_stages()
			throws InterruptedException, IOException {
		String statusWorkspace = "";
		workspaceCommerceCreation();
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		if (statusWorkspace.contentEquals("Draft")) {
			isDisplayed(tabSelection("Content"));
		}
		ContentTabNavigation("Catalog");
		if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
				|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !workspaceFiles(Console_8_0_Config.allFormatFiles)
				|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_in_JB_only_the_Ready_state_workspace_will_be_displayed()
			throws InterruptedException, IOException {
		String homeDir = System.getProperty("user.home");
		String Path = homeDir + "/Documents/Unified_Console_AI_Admin/src/test/resources/files/JB_Journey/";
		String WorkspaceName = "";

		WorkspaceName = workspaceCommerceCreation();
		ContentTabNavigation("Catalog");
		if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
				|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
				|| !workspaceFiles(Console_8_0_Config.allFormatFiles) || !workspaceTextInput(Console_8_0_Config.text)
				|| !workspaceStatusMethodWithProceedOption().contains("Ready")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Import_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Import_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Import_Button_Popup_Message)
				|| !getText(Generic_Workspace_Locators.journeyBuilder_Import_Button_Popup_Message)
						.equalsIgnoreCase("Import")) {
			return false;
		}

		driver.findElement(By.xpath(Generic_Workspace_Locators.journeyBuilder_File_Import_Field))
				.sendKeys(Path + ConfigManager.getInstance().getProperty("JB_Journey_Import_Commerce"));
		try {
			if (!isDisplayed(Generic_Workspace_Locators.journeyBuilder_File_Import_Button)
					|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_File_Import_Button)
					|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_File_Import_Button)
					|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_File_Import_Success_Message_Commerce)
					|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Popup_Close_Button)) {
				return false;
			}
		} catch (Exception e) {
			if (!clickIfVisible(Generic_Workspace_Locators.journeyBuilder_File_Import_Button) ||

					!isDisplayed(Generic_Workspace_Locators.journeyBuilder_File_Import_Success_Message)
					|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_File_Import_Success_Message_Close_Button)
					|| !clickIfVisible(
							Generic_Workspace_Locators.journeyBuilder_File_Import_Success_Message_Close_Button)) {
				return false;
			}
		}
		if (!isDisplayed(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Search_Field)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Search_Field)
				|| !waitForAndEnterText(Generic_Workspace_Locators.journeyBuilder_Search_Field,
						"Automation_Commerce_Journeys")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Commerce)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Commerce)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Workspace_Select)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Workspace_Select)
				|| !isDisplayed(workspaceSelector(WorkspaceName)) || !isDisplayed(workspaceSelector(WorkspaceName))
				|| !clickIfVisible(workspaceSelector(WorkspaceName))
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Content_Tag_Selection)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Content_Tag_Selection)
				|| !isDisplayed(contentTagSelector("Catalog")) || !clickIfVisible(contentTagSelector("Catalog"))
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Popup_Close)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Popup_Close)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_In_Preview)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_In_Preview)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_User_Input)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_User_Input)
				|| !isDisplayed(
						Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_User_Input_Enter_Value_Field)
				|| !clickIfVisible(
						Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_User_Input_Enter_Value_Field)
				|| !waitForAndEnterText(
						Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Select_User_Input_Enter_Value_Field,
						"Automation_Commerce")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Close_Icon)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Save_Deploy_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Save_Deploy_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Search_Field)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Search_Field)
				|| !waitForAndEnterText(Generic_Workspace_Locators.journeyBuilder_Search_Field,
						"Automation_Commerce_Journeys")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Commerce)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Commerce)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Message_Success)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Inprgress_when_the_training_is_in_progress()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		ContentTabNavigation("GupShup");
		if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
				|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
				|| !workspaceFiles(Console_8_0_Config.allFormatFiles) || !workspaceTextInput(Console_8_0_Config.text)
				|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(
						Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
				|| !clickIfVisible(
						Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
				|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)
				|| !getText(Commerce_Workspace_Locators.workspace_Status).contains("In Progress")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Failed_when_the_training_is_in_Failed_state()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		ContentTabNavigation("GupShup");
		if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
				|| !workspaceLinks(Console_8_0_Config.Commerceurlfail) || !maxDepthOfScraping("Unlimited depth")
				|| !workspaceFiles(Console_8_0_Config.allFormatFiles) || !workspaceTextInput(Console_8_0_Config.text)
				|| !workspaceStatusMethodWithProceedOptionFailed().contains("Failed")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Draft_If_there_is_a_category_created_but_no_content_is_uploaded_in_it_It_will_be_in_the_draft_status()
			throws InterruptedException, IOException {
		workspaceCommerceCreation();
		if (!ContentTabNavigation() || !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
				|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
				|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + "01")
				|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
				|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
				|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)
				|| !getText(Commerce_Workspace_Locators.workspace_Status).contains("Draft")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_uploaded_data_in_the_content_tab_in_read_only_mode()
			throws InterruptedException, IOException {
		Set<String> stringSet = new HashSet<>();
		Set<String> addedSet = new HashSet<>();
		addedSet.add("IPC.pdf");
		addedSet.add("Valid.txt");
		addedSet.add("faq_sample_csv.csv");

		if (!To_verify_user_able_to_define_and_create_the_categories_of_the_content()
				|| !clickIfVisible(Commerce_Workspace_Locators.unified_Project_AI_Admin)
				|| !isDisplayed(Commerce_Workspace_Locators.workspaceSearch)
				|| !enterText(Commerce_Workspace_Locators.workspaceSearch, globalWorkspaceName)
				|| !clickIfVisible(Commerce_Workspace_Locators.searchedWorkspace) || !ContentTabNavigation()
				|| !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)) {
			return false;
		}

		waitConditionImplicit();
		for (WebElement We : driver
				.findElements(By.xpath(Commerce_Workspace_Locators.ListElementcontentTagListElement))) {
			if (We.getText().equalsIgnoreCase("Gupshup")) {
				We.click();
				break;
			}
		}
		if (!getText(Commerce_Workspace_Locators.savedURLlink).contentEquals(Console_8_0_Config.url)) {
			for (WebElement WE : driver.findElements(By.xpath(Commerce_Workspace_Locators.ListElementsavedFile))) {
				if (WE.getText() != "" || !WE.getText().isEmpty()) {
					stringSet.add(WE.getText());
				}
			}
		}

		if (!stringSet.equals(addedSet)) {
			return false;
		}

		return true;
	}

	// To_verify_Save_Train_button_will_be_visible_once_Edit_Content_button_is_clicked
	public boolean To_verify_user_able_to_view_the_Edit_Content_button() throws InterruptedException {
		String val = "";
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)) {
				return false;
			}

			for (int i = 1; i <= 19; i++) {
				if (!clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)) {
					return false;
				}
				if (!isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
						|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
						|| isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)) {
					return false;
				}
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver
					.findElements(By.xpath(Commerce_Workspace_Locators.ListElementcontentTagListElement))) {
				if (We.getText().equalsIgnoreCase("ContentTag03")) {
					We.click();
					val = "ContentTag03";
					break;
				}
			}

			if (!workspaceLinks(Console_8_0_Config.url) || !workspaceFiles(Console_8_0_Config.allFormatFilesUpdated)
					|| !workspaceTextInput(Console_8_0_Config.text) || !workspaceStatusMethod().contains("Ready")) {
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

	public boolean To_verify_Cancel_button_will_be_visible_once_Edit_Content_button_is_clicked()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.CancelButton)) {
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

	public boolean To_verify_if_user_clicks_on_the_Cancel_the_entered_data_in_the_content_will_be_discarded_and_moves_back_to_the_read_only_screen()
			throws InterruptedException {
		boolean status = true;
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.CancelButton)
					|| !workspaceLinks("https://www.dewa.gov.ae/en/")
					|| !isDisplayed(Commerce_Workspace_Locators.CancelButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.CancelButton)
					|| !isDisplayed(Commerce_Workspace_Locators.saved_change_Message)
					|| !clickIfVisible(Commerce_Workspace_Locators.saved_change_Message_Yes_Button)) {
				return false;
			}

			for (WebElement We : driver.findElements(By.xpath(Commerce_Workspace_Locators.ListElementLinks_Add))) {
				if (We.getText().equalsIgnoreCase("https://www.dewa.gov.ae/en/")) {
					status = false;
				}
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

	public boolean To_verify_if_any_changes_is_done_in_edit_page_Save_Train_button_is_enabled()
			throws InterruptedException {
		boolean status = true;
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.CancelButton)
					|| !workspaceLinks("https://www.dewa.gov.ae/en/")
					|| !isDisplayed(Commerce_Workspace_Locators.edit_Save_Train)) {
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

	public boolean To_verify_if_user_click_on_Save_Train_button_it_shows_the_success_message()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.CancelButton)
					|| !workspaceLinks("https://www.dewa.gov.ae/en/") || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethod().contains("Ready")) {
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

	public boolean To_verify_user_able_to_view_error_message_if_the_training_is_not_successful()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.CancelButton)
					|| !workspaceLinks("https://www.gups7968hup.io") || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status_Last_Training_Failed)
					|| !getText(Commerce_Workspace_Locators.workspace_Status_Last_Training_Failed)
							.contains("Last training failed")) {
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

//	public void To_verify_error_message_is_displayed_if_workspace_name_creation_is_failed() {
//	}
//
	public boolean To_verify_user_able_to_view_the_Content_Folder_Website_links_user_can_provide_the_website_links_in_the_section()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !isDisplayed(Commerce_Workspace_Locators.listElementAddedLink)
					|| !getText(Commerce_Workspace_Locators.listElementAddedLink)
							.contains(Console_8_0_Config.Commerceurl)) {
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

	public boolean To_verify_that_the_website_link_input_field_validates_the_entered_website_link_to_ensure_that_it_is_a_valid_URL_and_displays_an_error_message_as_The_entered_URL_is_invalid_Please_enter_a_valid_URL_if_the_input_is_invalid()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks("jbhvaks")
					|| !isDisplayed(Commerce_Workspace_Locators.invalid_Links_Error_Message)
					|| !getText(Commerce_Workspace_Locators.invalid_Links_Error_Message)
							.contains("The entered URL is invalid. Please enter a valid URL.")) {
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

	public boolean To_verify_that_the_website_link_input_field_allows_users_to_remove_the_link_once_entered()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !isDisplayed(Commerce_Workspace_Locators.Links_Remove_Icon)
					|| !clickIfVisible(Commerce_Workspace_Locators.Links_Remove_Icon)
					|| !waitForElementInvisible(Commerce_Workspace_Locators.Links_Remove_Icon)) {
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

	public boolean To_verify_that_the_website_link_input_field_is_optional_and_can_be_left_blank_if_the_user_does_not_want_to_add_a_website_link()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !review_Intent_Skip_Navigation()) {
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

	public boolean To_verify_that_the_website_link_input_field_does_not_allow_the_user_to_submit_the_form_or_save_the_data_until_a_valid_website_link_is_entered()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks("mnblsfnlbsfbnsl")
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Links_Add_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.invalid_Links_Error_Message)
					|| !clearSelectAllTextBoxInActions(Commerce_Workspace_Locators.create_New_WorkSpace_Links)
					|| !workspaceLinks("httP://hasdkhbkasbhkash.com")
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Links_Add_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.incorrect_URL_Error_Message)
					|| !clearSelectAllTextBoxInActions(Commerce_Workspace_Locators.create_New_WorkSpace_Links)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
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

	public boolean To_verify_that_the_website_link_input_field_correctly_saves_and_displays_the_entered_data_on_the_appropriate_page_once_it_is_added()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !getText(Commerce_Workspace_Locators.savedURLlink).contains(Console_8_0_Config.Commerceurl)) {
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

	public boolean To_verify_user_able_to_upload_20_links_and_exceeding_after_that_it_will_gives_the_error_message_as_Exceeded_maximum_URLs_allowed_Please_ensure_upto_20_URLs_are_provided()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Multiplelinks)
					|| !isDisplayed(Commerce_Workspace_Locators.linksExceeds20Urls)
					|| !getText(Commerce_Workspace_Locators.linksExceeds20Urls)
							.contains("Exceeded maximum URLs allowed. Please ensure upto 20 URLs are provided")) {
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

	public boolean To_verify_user_able_to_upload_unlimited_links_and_Product_restriction_only_20_URLs_at_one_time()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue);
			String[] Links = Console_8_0_Config.Multiplelinks.split(";");
			for (String link : Links) {
				workspaceLinks(link);
			}
			if (driver.findElements(By.xpath(Commerce_Workspace_Locators.ListElementAdded_Links_Count)).size() != 20) {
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

	public boolean To_verify_user_able_to_upload_multiple_links_with_semi_colon_seprate() throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.CorrectedMultiplelinks)
					|| driver.findElements(By.xpath(Commerce_Workspace_Locators.ListElementAdded_Links_Count))
							.size() != 20) {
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

	public boolean To_verify_error_message_is_displayed_if_there_are_any_other_special_characters_apart_from_semicolon_provided_for_link_separation()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.MultiplelinksWithOtherSpecialCharacter)
					|| !maxDepthOfScraping("Unlimited depth") || !workspaceStatusFailedMethod().contains("Failed")
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status_Last_Training_Failed)
					|| !getText(Commerce_Workspace_Locators.workspace_Status_Last_Training_Failed)
							.contains("Last training failed")
					|| !isDisplayed(Commerce_Workspace_Locators.special_Character_Instead_Of_SemiColon)
					|| !getText(Commerce_Workspace_Locators.special_Character_Instead_Of_SemiColon).contains(
							"Invalid content exists in the request. Validate the added content before training.")) {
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

	public boolean To_verify_system_scrape_the_data_from_the_website_URLs()
			throws InterruptedException, FileNotFoundException, IOException, CsvException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.url)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)) {
				return false;
			}
			String statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				isDisplayed(Commerce_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
			}
			if (getTheFileFromPath("scraped_urls.csv") == true) {
				removeTheFileFromPath("scraped_urls.csv");
			}
			if (!statusWorkspace.contentEquals("Ready")
					|| !clickIfVisible(Commerce_Workspace_Locators.donwloadUrlsLink)) {
				getTheFileFromPath("scraped_urls.csv");
				for (String column : csvReader("scraped_urls.csv")) {
					if (column != null && !column.isEmpty()) {
						if (column.equalsIgnoreCase("www.gupshup.io")) {
							return false;
						}
					}
				}
				removeTheFileFromPath("scraped_urls.csv");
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

	public void To_verify_user_able_to_view_the_success_message_after_adding_the_urls() {
	}

	public boolean To_verify_If_the_same_link_is_being_entered_by_the_user_System_will_accept_a_single_entry_of_the_respective_URL()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.url)
					|| driver.findElements(By.xpath(Commerce_Workspace_Locators.ListElementAdded_Links_Count))
							.size() != 1) {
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

	public boolean To_verify_user_not_able_to_navigate_to_other_tabs_while_website_url_training_is_inprogress()
			throws InterruptedException {
		try {
			String statusWorkspace = "";
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl)
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)) {
				return false;
			}
			statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				isDisplayed(Commerce_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
				ContentTabNavigation();
				isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag);
				clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag);
				if (!waitForElementInvisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)) {
					return false;
				}
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_click_on_Show_More_and_Show_Less_to_expand_and_collapse_to_see_the_uploaded_links()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.CorrectedMultiplelinks)
					|| !maxDepthOfScraping("Unlimited depth")
					|| !isDisplayed(Commerce_Workspace_Locators.add_Links_Show_More_Less)
					|| !getText(Commerce_Workspace_Locators.add_Links_Show_More_Less_Text).equalsIgnoreCase("Show less")
					|| !clickIfVisible(Commerce_Workspace_Locators.add_Links_Show_More_Less)) {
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

	public boolean To_verify_user_able_to_download_the_csv_file_on_clicking_the_Download_URLs_links_in_the_page()
			throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.url) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
				return false;
			}
			if (getTheFileFromPath("scraped_urls.csv") == true) {
				removeTheFileFromPath("scraped_urls.csv");
			}
			if (!clickIfVisible(Commerce_Workspace_Locators.donwloadUrlsLink) || !getTheFileFromPath("scraped_urls.csv")
					|| !removeTheFileFromPath("scraped_urls.csv")) {
				return false;
			}
			return true;
		} catch (

		InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	// To_verify_downloaded_File_is_in_CSV_file_format both are merged

	public boolean To_verify_to_confirm_that_a_download_dialog_or_notification_appears() throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.url) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
				return false;
			}
			if (getTheFileFromPath("scraped_urls.csv") == true) {
				removeTheFileFromPath("scraped_urls.csv");
			}
			if (!clickIfVisible(Commerce_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Commerce_Workspace_Locators.downloadUrlNotification)) {
				return false;
			}

			String[] success = getText(Commerce_Workspace_Locators.downloadUrlNotification).split("\n");

			if (!success[1].contains("Scrapped URL's file has been downloaded successfully")
					|| !getTheFileFromPath("scraped_urls.csv") || !removeTheFileFromPath("scraped_urls.csv")) {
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

	public String[] csvHeaderRead(String fileName) throws IOException {
		String[] columns = null;
		try {
			int count = 0;
			BufferedReader br = new BufferedReader(
					new FileReader(System.getProperty("user.dir") + "/Downloads/" + fileName));
			String header = br.readLine();
			if (header != null) {
				columns = header.split(",");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return columns;
	}

	public boolean To_verify_that_the_CSV_file_contains_columns_with_relevant_headers() throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.url) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
				return false;
			}
			if (getTheFileFromPath("scraped_urls.csv") == true) {
				removeTheFileFromPath("scraped_urls.csv");
			}
			if (!clickIfVisible(Commerce_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Commerce_Workspace_Locators.downloadUrlNotification)) {
				return false;
			}

			String[] success = getText(Commerce_Workspace_Locators.downloadUrlNotification).split("\n");

			if (!success[1].contains("Scrapped URL's file has been downloaded successfully")) {
				return false;
			}

			String[] columnHeader = { "Data id", "Content Tag", "File Name", "Urls" };
			String[] columnName = null;
			try {
				columnName = csvHeaderRead("scraped_urls.csv");
			} catch (Exception e) {
				e.printStackTrace();
			}
			Arrays.sort(columnName);
			Arrays.sort(columnHeader);

			if (!Arrays.equals(columnName, columnHeader) || !getTheFileFromPath("scraped_urls.csv")
					|| !removeTheFileFromPath("scraped_urls.csv")) {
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

	public boolean To_verify_and_compare_the_URLs_in_the_downloaded_CSV_file_with_the_WebSite_URLs()
			throws InterruptedException, FileNotFoundException, IOException, CsvException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.url) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
				return false;
			}
			if (getTheFileFromPath("scraped_urls.csv") == true) {
				removeTheFileFromPath("scraped_urls.csv");
			}
			if (!clickIfVisible(Commerce_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Commerce_Workspace_Locators.downloadUrlNotification)) {
				return false;
			}

			for (String column : csvReader("scraped_urls.csv")) {
				if (column != null && !column.isEmpty() || !column.equalsIgnoreCase("www.gupshup.io")) {
					return false;
				}
			}

			if (!getTheFileFromPath("scraped_urls.csv") || !removeTheFileFromPath("scraped_urls.csv")) {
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

	public boolean To_verify_if_scarping_is_failed_it_should_not_show_the_download_urls() throws InterruptedException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.MultiplelinksWithOtherSpecialCharacter)
					|| !maxDepthOfScraping("Unlimited depth") || !workspaceStatusFailedMethod().contains("Failed")) {
				return false;
			}
			if (getTheFileFromPath("scraped_urls.csv") == true) {
				removeTheFileFromPath("scraped_urls.csv");
			}
			if (!clickIfVisible(Commerce_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Commerce_Workspace_Locators.failedScrappedDownloadLink)) {
				return false;
			}

			String[] success = getText(Commerce_Workspace_Locators.downloadUrlNotification).split("\n");

			if (!success[1].contains("Trained links not available")) {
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

	public boolean To_verify_Product_search_and_QA_intent_will_be_created_by_default_when_user_upload_the_file_and_completes_the_training_in_the_content_section()
			throws InterruptedException, IOException {
		boolean status = false;
		try {
			loggerInfo("Starting category creation and content addition test...");
			GlobalValues.setCommerce_Workspace_Name(workspaceCommerceCreation("Com_" + getTodayDate()));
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

			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			loggerInfo("Test execution completed.");
		}
		return status;
	}

	public boolean To_verify_user_able_to_view_the_uploaded_catalogue_file_and_uploaded_data_in_read_only_page()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title)
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title)
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
					|| !getText(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
							.contains("Catalogue.zip")) {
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

	public boolean To_verify_Catalog_field_display_by_default_in_the_first_category_created_in_the_Content_Tab_for_the_Commerce_Workspace()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)) {
				return false;
			}
			if (!isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "Gupshup")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueLabel)) {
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

	public boolean To_verify_user_click_on_Save__Train_button_and_system_would_display_a_modal()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train) || !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)) {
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

	public boolean To_verify_user_able_to_view_the_modal_message_Catalog_upload_is_only_associated_to_one_category_Subsequent_catalog_uploads_for_the_same_category_are_only_permitted_with_Proceed_and_Cancel_button()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue_Updated)
					|| !workspaceLinks(Console_8_0_Config.url) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceStatusMethod().contains("Ready")) {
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

	public boolean To_verify_on_clicking_on_Proceed_button_the_content_category_with_the_catalog_would_be_trained()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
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

	public boolean To_verify_on_clicking_on_Cancel_user_will_be_taken_back_to_the_same_content_page_with_all_the_content_added()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Cancel_Button)
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Cancel_Button)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)
					|| !getText(Commerce_Workspace_Locators.workspace_Status).contentEquals("Draft")) {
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

	public boolean To_verify_while_catalog_associated_content_categorys_training_is_in_progress_user_unable_to_create_a_new_category()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)
					|| !getText(Commerce_Workspace_Locators.workspace_Status).contentEquals("In Progress")
					|| !isEnabled(Commerce_Workspace_Locators.btn_Edit_Content)) {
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

	public boolean To_verify_new_category_can_be_created_only_if_status_should_be_in_ready()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "ContentTag02")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !workspaceLinks(Console_8_0_Config.url)
					|| !workspaceFiles(Console_8_0_Config.allFormatFilesUpdated)
					|| !workspaceTextInput(Console_8_0_Config.text) || !workspaceStatusMethod().contains("Ready")) {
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

	public boolean To_verify_Edit_content_button_should_be_in_diabled_until_workspace_status_is_ready_state_Until_it_will_be_read_only_mode()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)
					|| !getText(Commerce_Workspace_Locators.workspace_Status).contentEquals("In Progress")
					|| !isEnabled(Commerce_Workspace_Locators.btn_Edit_Content)) {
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

	public boolean To_verify_user_can_switch_to_other_tabs_Intent_Entity_Teach_and_perform_the_respective_action_while_in_ready_state()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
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

	public boolean To_verify_user_will_not_be_able_to_create_a_new_category_with_catalog_when_already_a_category_with_catalog_is_in_failed_state()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurlfail) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text) || !workspaceStatusFailedMethod().contains("Failed")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Commerce_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Commerce_Workspace_Locators.workspaceNewContentTagField, "ContentTag01")
					|| !clickIfVisible(Commerce_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Commerce_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !waitForElementInvisible(Commerce_Workspace_Locators.commerceProductCatalogueLabel)) {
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

	public boolean To_verify_user_can_able_to_edit_and_update_the_failed_state_category_with_catalog_to_retrain_again()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurlfail) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text) || !workspaceStatusFailedMethod().contains("Failed")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue_Updated)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFilesUpdated)
					|| !workspaceStatusMethod().contains("Ready")) {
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

	public boolean To_verify_inference_call_can_happen_if_the_training_of_the_catalog_was_at_least_successful_once_with_the_category_and_was_in_the_ready_state() {
		return false;
	}

	public boolean To_verify_inference_call_will_not_happen_for_other_categories_can_be_in_the_failed_status() {
		return false;
	}

	/*
	 * public boolean
	 * To_Verify_user_can_upload_Catalog_ZIP_file_with_the_products_upto_50k()
	 * throws InterruptedException, IOException { String statusWorkspace = "";
	 * boolean status = false; String Workspace = "Auto" + textGenerator();
	 * TestUtils.pro.setProperty("Workspace", Workspace);
	 * changingProject(TestUtils.pro.getProperty("TeachScreenEmptyProject"));
	 * loggerInfo("Project Selected !!!!!");
	 * waitForElementVisible(createWorkspaceButton);
	 * loggerInfo("create Workspace Button is displayed!!!!!");
	 * clickWhenReady(createWorkspaceButton);
	 * waitForElementVisible(commerceTemplate);
	 * loggerInfo("commerce template is displayed!!!!!");
	 * clickWhenReady(commerceTemplate);
	 * waitForElementVisible(createWorkspaceSuccessMessage);
	 * clickWhenReady(workspaceEditIcon);
	 * loggerInfo("workspace Edit Icon is displayed!!!!!");
	 * clearSelectAllTextBoxInActions(workspaceEditField);
	 * sendKeys(workspaceEditField, Workspace);
	 * clickWhenReady(workspaceEditIconCheckIcon);
	 * loggerInfo("Content tab is displayed!!!!!");
	 * clickWhenReady(tabSelection("Content"));
	 * waitForElementVisible(workspaceSelectContentTag);
	 * loggerInfo("workspace Select ContentTag is displayed!!!!!");
	 * clickWhenReady(workspaceSelectContentTag);
	 * waitForElementVisible(workspaceCreateNewContentTag);
	 * loggerInfo("workspace CreateNew ContentTag is displayed!!!!!");
	 * clickWhenReady(workspaceCreateNewContentTag);
	 * waitForElementVisible(workspaceNewContentTagField);
	 * loggerInfo("workspace New ContentTag Field is displayed!!!!!");
	 * workspaceNewContentTagField.sendKeys("GupShup");
	 * waitForElementVisible(workspaceCreateNewContentTagPrompt_Create_Btn);
	 * loggerInfo("workspace Create New ContentTag Prompt_Create_Btn is displayed!!!!!"
	 * ); waitForElementVisible(workspaceCreateNewContentTagPrompt_Create_Btn);
	 * clickWhenReady(workspaceCreateNewContentTagPrompt_Create_Btn);
	 * waitForElementVisible(contentTagSuccessValidationMessage);
	 * waitConditionImplicit();
	 * productCatalogueFileUpload.sendKeys(Console_8_0_Config.
	 * Workspace_Commerce_Product_Catalogue);
	 * loggerInfo("workspace product catalogue is added!!!!!");
	 * waitConditionImplicit(); clickWhenReady(create_New_WorkSpace_Links);
	 * create_New_WorkSpace_Links.sendKeys(Console_8_0_Config.Commerceurl);
	 * loggerInfo("workspace commerce url is added!!!!!"); waitConditionImplicit();
	 * waitForElementVisible(create_New_WorkSpace_Links_Add_Btn);
	 * clickWhenReady(create_New_WorkSpace_Links_Add_Btn);
	 * scrollingToElement(fileuploadAccordionText);
	 * clickWhenReady(fileuploadAccordionText); waitConditionImplicit();
	 * List<String> pathList = new ArrayList<>(); String[] paths =
	 * Console_8_0_Config.allFormatFiles.split(","); for (String path : paths) {
	 * pathList.add(path.trim()); } for (String file : pathList) {
	 * fileupload.sendKeys(System.getProperty("user.dir") + file);
	 * clickWhenReady(fileuploadedcountMessagePopUpClose); }
	 * waitConditionImplicit();
	 * loggerInfo("workspace commerce Files is added!!!!!");
	 * scrollingToElement(inputTextAccordionClick);
	 * clickWhenReady(inputTextAccordionClick); clickWhenReady(inputTextfield);
	 * inputTextfield.sendKeys(Console_8_0_Config.text);
	 * loggerInfo("workspace commerce input Text is added!!!!!");
	 * waitForElementVisible(create_New_WorkSpace_Save_Train);
	 * scrollingToElement(create_New_WorkSpace_Save_Train);
	 * clickWhenReady(create_New_WorkSpace_Save_Train); waitConditionImplicit();
	 * waitForElementVisible(create_New_WorkSpace_Catalog_upload_Confirmation_popup)
	 * ;
	 * loggerInfo("create_New_WorkSpace_Catalog_upload_Confirmation_popup is displayed!!!!!"
	 * ); clickWhenReady(
	 * create_New_WorkSpace_Catalog_upload_Confirmation_popup_Proceed_Button);
	 * waitConditionImplicit(); waitForElementVisible(workspace_Status);
	 * statusWorkspace = getText(workspace_Status); while
	 * (statusWorkspace.contentEquals("In Progress")) {
	 * waitForElementVisible(workspace_Status); statusWorkspace =
	 * getText(workspace_Status); waitConditionImplicit(); } if
	 * (statusWorkspace.contentEquals("Ready")) { statusWorkspace = "Ready"; }
	 * waitForElementVisible(create_New_WorkSpace_Review_Intent_popup);
	 * loggerInfo("create_New_WorkSpace_Review_Intent_popup is displayed!!!!!");
	 * clickWhenReady(create_New_WorkSpace_Review_Intent_Button);
	 * waitForElementVisible(
	 * create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title);
	 * loggerInfo("create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title is displayed!!!!!"
	 * ); if
	 * (create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title.isDisplayed()) {
	 * status = true; } loggerInfo("End of test scripts"); return status; }
	 */

	public boolean To_verify_Product_catalogue_is_mandatory_message_should_be_displayed_on_click_save_and_train_button_if_there_is_no_catalog_file_is_uploaded_in_the_Commerce_Workspace_for_the_first_time()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.productCatalogueFileCrossButton)
					|| !clickIfVisible(Commerce_Workspace_Locators.productCatalogueFileCrossButton)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !getText(Commerce_Workspace_Locators.productCatalogueMandatoryMessage)
							.contains("Product catalogue is mandatory")) {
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

	public boolean To_verify_user_able_to_view_the_success_message_as_Content_data_trained_successfully_Created_and_trained_a_Product_Search_QA_Intent_Please_review_it_or_skip_to_go_back_to_the_Content_section_with_Review_Intent_and_Skip_button()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("ContentTag" + 01);
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")) {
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

	public boolean To_verify_if_user_clicks_on_Review_Intent_it_navigatest_to_the_Intent_Screen()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Skip_Navigation() || !isDisplayed(
							Commerce_Workspace_Locators.create_New_WorkSpace_Commerce_Product_Search_Q_n_A_Title)) {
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

	public boolean To_verify_user_clicks_on_the_skip_button_it_navigates_to_Content_screen()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueLabel)) {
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

	public boolean To_verify_user_able_to_Edit_the_commerce_of_Category() throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueLabel)
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue_Updated)
					|| !workspaceLinks("https://www.gupshup.io/") || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFilesUpdated)
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
					|| !getText(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
							.contains("Catalogue_Updated.zip")) {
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

	public boolean To_verify_user_able_to_update_the_commerce_catalogue_file()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue_Updated)
					|| !workspaceLinks(Console_8_0_Config.url)
					|| !workspaceFiles(Console_8_0_Config.allFormatFilesUpdated)
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
					|| !getText(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
							.contains("Catalogue_Updated.zip")) {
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

//	public boolean To_verify_updates_on_one_category_will_not_affect_the_other_category() {
//		return false;
//	}
//

	public boolean To_verify_user_able_to_click_on_Cancel_button() throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOption().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Commerce_Workspace_Locators.btn_Edit_Content)
					|| !catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue_Updated)
					|| !workspaceLinks(Console_8_0_Config.url)
					|| !workspaceFiles(Console_8_0_Config.allFormatFilesUpdated)
					|| !workspaceStatusMethod().contains("Ready")
					|| !isDisplayed(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
					|| !getText(Commerce_Workspace_Locators.commerceProductCatalogueFileName)
							.contains("Catalogue.zip")) {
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

	public boolean To_verify_once_user_update_category_training_is_in_progress_other_edit_and_update_of_category_will_not_happen()
			throws InterruptedException, IOException {
		try {
			workspaceCommerceCreation();
			ContentTabNavigation("Catalog");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Commerce_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !clickIfVisible(
							Commerce_Workspace_Locators.create_New_WorkSpace_Catalog_upload_Confirmation_popup)
					|| !isDisplayed(Commerce_Workspace_Locators.workspace_Status)) {
				return false;
			}

			String statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
			while (statusWorkspace.contentEquals("In Progress")) {
				isDisplayed(Commerce_Workspace_Locators.workspace_Status);
				statusWorkspace = getText(Commerce_Workspace_Locators.workspace_Status);
				waitConditionImplicit();
				if (isEnabled(Commerce_Workspace_Locators.btn_Edit_Content) != false) {
					return false;
				}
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

	public boolean To_verify_user_able_to_upload_the_catalogue_file_and_trains_the_workspace_successfully()
			throws InterruptedException, IOException {
		try {
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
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

	public boolean To_verify_user_able_to_view_the_Intent_and_Entity_associated_to_Product_Search_QnA_on_successfully_training_of_catalog_data()
			throws InterruptedException, IOException {
		try {
			List<String> entities = new ArrayList<String>();
			List<String> Expectedentities = new ArrayList<String>();
			Expectedentities.add("price_range");
			Expectedentities.add("product_category");
			Expectedentities.add("tags");
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
				return false;
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (int i = 1; i <= 3; i++) {
				if (entitiesName(i + 1).getText().isEmpty()) {
					entities.add(entitiesName(i + 1).getText());
				}
			}
			if (!Expectedentities.equals(entities)) {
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

	public boolean To_verify_user_unable_to_create_a_Duplicate_Intent_name_wont_be_allowed_with_pre_created_Intent()
			throws InterruptedException, IOException {
		try {
			List<String> entities = new ArrayList<String>();
			List<String> Expectedentities = new ArrayList<String>();
			Expectedentities.add("price_range");
			Expectedentities.add("product_category");
			Expectedentities.add("tags");
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
				return false;
			}

			if (!isDisplayed(tabSelection("Intents")) || !clickIfVisible(tabSelection("Intents"))
					|| !isDisplayed(Create_Intent_Locators.intentCreateButton)
					|| !clickIfVisible(Create_Intent_Locators.intentCreateButton)
					|| !isDisplayed(Create_Intent_Locators.intentNameField)
					|| !clickIfVisible(Create_Intent_Locators.intentNameField)
					|| !waitForAndEnterText(Create_Intent_Locators.intentNameField, "Product Search, Q&A")
					|| !isDisplayed(Create_Intent_Locators.intentDescriptionField)
					|| !clickIfVisible(Create_Intent_Locators.intentDescriptionField)
					|| !waitForAndEnterText(Create_Intent_Locators.intentDescriptionField,
							"user is searching for products, trying to discover products. any questions which the user has")
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.productsearchQNAErrorMessage)
					|| !getText(Commerce_Workspace_Locators.productsearchQNAErrorMessage).contains(
							"Product Search, Q&A is a system-generated intent post successfully training of content in the Content Tab")) {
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

	public boolean To_verify_user_able_to_view_the_price_range_tags_and_product_category_will_be_by_default_created_if_the_user_adds_any_catalog_and_trains()
			throws InterruptedException, IOException {
		try {
			List<String> entities = new ArrayList<String>();
			List<String> Expectedentities = new ArrayList<String>();
			Expectedentities.add("price_range");
			Expectedentities.add("product_category");
			Expectedentities.add("tags");
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
				return false;
			}

			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))) {
				return false;
			}

			for (int i = 1; i <= 3; i++) {
				if (entitiesName(i + 1).getText().isEmpty()) {
					entities.add(entitiesName(i + 1).getText());
				}
			}
			if (!Expectedentities.equals(entities)) {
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

	public boolean VerifyUserAbleToCreateIntentWithManualUtterances() throws InterruptedException, IOException {
		boolean status = false;
		try {
			waitForElementVisible(tabSelection("Intents"));
			clickWhenReady(tabSelection("Intents"));

			clickWhenReady(Create_Intent_Locators.intentCreateButton);
			enterText(Create_Intent_Locators.intentNameField,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentName);
			enterText(Create_Intent_Locators.intentDescriptionField,
					Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription);

			if (utterancesGenerationMethod()) {
				handleGeneratedUtterances(Console_Intent_Entities_Config_Values.OrderFood_Utterances);
			}

			if (workspaceStatusMethodWithSkipButton().contains("Ready")) {
				loggerInfo("Save & Train button is enabled!");
				status = true;
			}

		} catch (Exception e) {
			loggerInfo("Exception occurred: " + e.getMessage());
		}
		return status;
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

	public boolean createEntity(String entityName, String entityDescription, String intentName)
			throws InterruptedException, IOException {
		enterEntityDetails(entityName, entityDescription, intentName);
		if (!selectEntityType(intentName) || !entitiesPage.configureEntityParameters()
				|| !entitiesPage.validateEntityFields()) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_unable_to_create_a_entities_with_price_range_and_product_categorytags_named_entities()
			throws InterruptedException, IOException {
		try {
			List<String> entities = new ArrayList<String>();
			List<String> Expectedentities = new ArrayList<String>();
			Expectedentities.add("price_range");
			Expectedentities.add("product_category");
			Expectedentities.add("tags");
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
				return false;
			}

			if (!VerifyUserAbleToCreateIntentWithManualUtterances()
					|| !createEntity("Price_Range",
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription, "Order_Food")
					|| isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.priceRangeEntitiesErrorMessage)) {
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

	public boolean To_Verify_duplicate_Entity_name_wont_be_allowed_along_with_the_Entity_that_got_created_along_with_the_global_entities_created_with_Product_search_QA_Intent()
			throws InterruptedException, IOException {
		try {
			List<String> entities = new ArrayList<String>();
			List<String> Expectedentities = new ArrayList<String>();
			Expectedentities.add("price_range");
			Expectedentities.add("product_category");
			Expectedentities.add("tags");
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
				return false;
			}

			if (!VerifyUserAbleToCreateIntentWithManualUtterances()
					|| !createEntity("Product_Category",
							Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription, "Order_Food")
					|| isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.priceRangeEntitiesErrorMessage)) {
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

	public boolean To_verify_user_wont_be_allowed_to_associate_the_product_category_and_price_range_entity_with_any_other_Intent()
			throws InterruptedException, IOException {
		try {
			List<String> entities = new ArrayList<String>();
			List<String> Expectedentities = new ArrayList<String>();
			Expectedentities.add("price_range");
			Expectedentities.add("product_category");
			Expectedentities.add("tags");
			workspaceCreation();
			ContentTabNavigation("GupShup");
			if (!catalogFileUpload(Console_8_0_Config.Workspace_Commerce_Product_Catalogue)
					|| !workspaceLinks(Console_8_0_Config.Commerceurl) || !maxDepthOfScraping("Unlimited depth")
					|| !workspaceFiles(Console_8_0_Config.allFormatFiles)
					|| !workspaceTextInput(Console_8_0_Config.text)
					|| !workspaceStatusMethodWithProceedOptionWithoutReviewSkip().contains("Ready")
					|| !review_Intent_Navigation()) {
				return false;
			}

			if (!VerifyUserAbleToCreateIntentWithManualUtterances()
					|| !createEntity("Tags", Console_Intent_Entities_Config_Values.ValidOrderFoodIntentDescription,
							"Order_Food")
					|| isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Commerce_Workspace_Locators.priceRangeEntitiesErrorMessage)) {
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

}
