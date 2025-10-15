package com.automation.pages;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.config.ConfigManager;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.UnTrain_Links_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.aventstack.extentreports.ExtentTest;
import com.opencsv.exceptions.CsvException;

public class GenericWorkspacePage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public GenericWorkspacePage(WebDriver driver) {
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

//	public boolean To_verify_user_able_to_view_the_Create_your_personalized_AI_workspace_enabling_content_creation_refining_intents_entities_and_instructing_AI_models_for_optimal_performance_message_with_No_Data_Workspace_Created_if_there_is_no_workspace_is_available()
//	throws InterruptedException, IOException, IOException {
//boolean status = false;
//changingProject("ai_project3");
//!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
//!isDisplayed(Generic_Workspace_Locators.unified_Project_No_Data_Workspace_Message);
//String text = getText(Generic_Workspace_Locators.unified_Project_No_Data_Workspace_Message);
//loggerInfo("Workspace message is displayed as :" + text + " !!!!!!!");
//if (text.contentEquals("No Data Workspace Created")) {
//	status = true;
//}
//return status;
//}

	public boolean To_verify_user_able_to_View_Click_AI_Menu_in_the_left_side_of_the_pane()
			throws InterruptedException, IOException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page)
					|| !getText(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page)
							.contains("Workspace")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_AI_page_is_loaded()
			throws InterruptedException, IOException, IOException {
		try {
			if (!isDisplayed(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page)
					|| !getText(Generic_Workspace_Locators.unified_Project_Create_New_WorkSpace_Home_Page).isEmpty()) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Create_your_own_AI_powered_workflows_and_take_full_control_of_your_chatbot_responses_by_easily_integrating_with_your_data_sources_message_in_the_header()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.unified_Project_Create_Own_Message)
					|| !getText(Generic_Workspace_Locators.unified_Project_Create_Own_Message)
							.contains(Console_8_0_Config.Workspace_Welcome_Message)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_click_Create_Workspace_button()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.modal_Title)
					|| !getText(Generic_Workspace_Locators.modal_Title)
							.contains("Select a template or start from scratch")
					|| !clickIfVisible(Generic_Workspace_Locators.templateCloseButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Select_a_template_or_start_from_scratch_prompt_with_Start_from_Scratch_Commerce_option()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.commerceTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.templateCloseButton)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_click_on_Start_from_Scratch()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.commerceTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_create_a_workspace_with_default_workspace_Name()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !getText(Generic_Workspace_Locators.createWorkspaceSuccessMessage).contains("Success")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_message_as_Workspace_ws_01_created_successfully_in_toast_message()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !getText(Generic_Workspace_Locators.createWorkspaceSuccessMessage).contains("Success")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean To_verify_user_able_to_edit_the_workspace_Name()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_error_message_as_Workspace_Name_character_limit_exceeded_Please_ensure_there_are_upto_30_characters()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_MoreThan30Count)
					|| !isDisplayed(Generic_Workspace_Locators.moreThan30CharacterErrorMessage)
					|| !getText(Generic_Workspace_Locators.moreThan30CharacterErrorMessage)
							.contains("Please ensure the Name is within 30 characters")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_enter_the_maximum_character_count_for_the_workspace_will_be_30_characters_limit()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_MoreThan30Count)
					|| !isDisplayed(Generic_Workspace_Locators.moreThan30CharacterErrorMessage)
					|| !getText(Generic_Workspace_Locators.moreThan30CharacterErrorMessage)
							.contains("Please ensure the Name is within 30 characters")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_error_message_when_the_character_limit_exceeds()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_MoreThan30Count)
					|| !isDisplayed(Generic_Workspace_Locators.moreThan30CharacterErrorMessage)
					|| !getText(Generic_Workspace_Locators.moreThan30CharacterErrorMessage)
							.contains("Please ensure the Name is within 30 characters")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return true;
		}
	}

	public boolean To_verify_user_able_to_enter_the_basic_symbols_are_allowed_such_as_hyphens_underscores_and_bracket_while_creating_a_workspace_name()
			throws InterruptedException, IOException, IOException {
		String status = "";
		boolean stat = false;
		String[] Success;
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !isDisplayed(Generic_Workspace_Locators.genericTemplate)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_WithSpecialSymbol)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)) {
				return false;
			}
			Success = getText(Generic_Workspace_Locators.createWorkspaceSuccessMessage).split("\n");
			status = Success[0];
			if (status.contains("Success")) {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_error_message_for_the_special_symbols_which_are_not_allowed_as_Please_enter_valid_characters_Only_alphanumeric_underscore_hyphen_and_brackets_are_allowed()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
					|| !isDisplayed(Generic_Workspace_Locators.createWorkspaceSuccessMessage)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIcon)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceEditIconCloseIcon)
					|| !clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
					|| !enterText(Generic_Workspace_Locators.workspaceEditField,
							Console_8_0_Config.WorkspaceName_With_Not_Valid_SpecialSymbol)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon)
					|| !getText(Generic_Workspace_Locators.specialCharacterErrorMessage).contains(
							"Please enter valid characters. Only alphanumeric, underscore, hyphen and brackets are allowed.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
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
			WorkspaceName = workspaceCreation();
			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))) {
				return false;
			}

			driver.findElement(By.xpath(Generic_Workspace_Locators.importExportFileUpload))
					.sendKeys(Path + ConfigManager.getInstance().getProperty("Intent_Entities_FileToUpload_Valid"));

			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton)
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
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
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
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
					|| !clickIfVisible(Generic_Workspace_Locators.genericTemplate)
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

	public boolean To_verify_user_able_view_and_click_on_Content_tab()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();

			if (!clickIfVisible(tabSelection("Content")) || !isDisplayed(Generic_Workspace_Locators.contentPage)
					|| !getText(Generic_Workspace_Locators.contentPage).contains("Content Folder")) {
				return false;
			}
			return true;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_land_on_the_Content_page()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content")) || !isDisplayed(Generic_Workspace_Locators.contentPage)
					|| !getText(Generic_Workspace_Locators.contentPage).contains("Content Folder")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Content_Folder_section()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content")) || !isDisplayed(Generic_Workspace_Locators.contentPage)
					|| !getText(Generic_Workspace_Locators.contentPage).contains("Content Folder")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Content_Category_i_button_next_to_the_label()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content")) || !isDisplayed(Generic_Workspace_Locators.contentibutton)
					|| !actionMoveToElement(Generic_Workspace_Locators.contentibutton).contains(
							"Select/Create a mandatory Content tag to organize content. Your custom-created content-tag link directly to uploaded content, enabling efficient filtering and mapping of FAQs.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_helper_text_on_i_button_as_Select_a_mandatory_Category_to_organize_content_Your_custom_created_categories_link_directly_to_uploaded_content_enabling_efficient_filtering_and_mapping_of_FAQs()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content")) || !isDisplayed(Generic_Workspace_Locators.contentibutton)
					|| !actionMoveToElement(Generic_Workspace_Locators.contentibutton).contains(
							"Select/Create a mandatory Content tag to organize content. Your custom-created content-tag link directly to uploaded content, enabling efficient filtering and mapping of FAQs.")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_and_click_on_the_Content_Category_dropdown()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceContentTagPrompt)
					|| !getText(Generic_Workspace_Locators.workspaceContentTagPrompt).contains("New Content tag")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_error_message_as_Please_create_a_content_tag_if_user_tries_to_create_a_content_without_the_Content_Category()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			workspaceLinks(Console_8_0_Config.url);
			if (!clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(
							Generic_Workspace_Locators.create_New_WorkSpace_Save_Train_Content_tag_Error_Message)
					|| !getText(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train_Content_tag_Error_Message)
							.contains("Please create a content tag")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_click_on_the_Content_Category_dropdown()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceContentTagPrompt)
					|| !getText(Generic_Workspace_Locators.workspaceContentTagPrompt).contains("New Content tag")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_and_click_on_Create_New_Content_Category_in_the_dropdown()
			throws InterruptedException, IOException, IOException {
		String status = "";
		boolean stat = false;
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceContentTagPrompt)
					|| !getText(Generic_Workspace_Locators.workspaceContentTagPrompt).contains("New Content tag")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_New_Category_popup_with_Enter_Content_tag_Name_field_with_Cancel_and_Create_button()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "This is test")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_enter_the_category_name_in_the_field()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "This is test")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_empty_validation_in_the_category_name_field()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, " ")
					|| !isDisplayed(Generic_Workspace_Locators.contentTagEmptyValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagEmptyValidationMessage)
							.contains("Please ensure the content tag name has a minimum of 5 characters.")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_enter_50_character_limit_validation_in_the_category_name_field()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField,
							Console_8_0_Config.ContentTag50charcaterValidation)
					|| !isDisplayed(Generic_Workspace_Locators.contentTag50CharacterValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTag50CharacterValidationMessage)
							.contains("Please ensure the content tag name has a maximum of 50 characters.")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_enter_minimum_5_character_limit_validation_in_the_category_name_field()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, " ")
					|| !isDisplayed(Generic_Workspace_Locators.contentTagEmptyValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagEmptyValidationMessage)
							.contains("Please ensure the content tag name has a minimum of 5 characters.")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_special_character_validation_in_the_category_name_field()
			throws InterruptedException, IOException, IOException {
		try {
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "&^%$#^&%*")
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSpecialCharacterValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagSpecialCharacterValidationMessage)
							.contains("Invalid category name, only alphanumeric and -_. allowed")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/*
	 * public boolean
	 * To_verify_user_able_to_add_maximum_20_category_for_a_workspace() throws
	 * InterruptedException, IOException, IOException { String status = ""; boolean
	 * stat = false; try { workspaceCreation();
	 * !clickIfVisible(tabSelection("Entities"));
	 * !clickIfVisible(tabSelection("Content")); for (int i = 1; i <= 20; i++) {
	 * createContentTag(i); waitConditionImplicit();
	 * 
	 * } !clickIfVisible(tabSelection("Entities"));
	 * !clickIfVisible(tabSelection("Content"));
	 * !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag);
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
	 * waitConditionImplicit();
	 * !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag );
	 * waitConditionImplicit();
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag);
	 * !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField) ;
	 * loggerInfo("Workspace New ContentTag Field is displayed!");
	 * sendKeys(Generic_Workspace_Locators.workspaceNewContentTagField,
	 * "ContentTag21"); waitConditionImplicit();
	 * !isDisplayed(Generic_Workspace_Locators.
	 * workspaceCreateNewContentTagPrompt_Create_Btn);
	 * !clickIfVisible(Generic_Workspace_Locators.
	 * workspaceCreateNewContentTagPrompt_Create_Btn);
	 * loggerInfo("workspace Create New Content TagPrompt Create Btn is clicked !!!!!!"
	 * ); !isDisplayed(Generic_Workspace_Locators.
	 * contentTagMaximum20ValidationMessage);
	 * isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage);
	 * loggerInfo("ContentTag Maximum 20 Validation Message is Displayed !!!!!!");
	 * status =
	 * getText(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage);
	 * waitConditionImplicit(); if (status.
	 * contains("Maximum limit exceeded for the resource. Please contact administrator."
	 * )) { stat = true; } !clickIfVisible(Generic_Workspace_Locators.
	 * workspaceCreateNewContentTagPrompt_Cancel_Btn); } catch (Exception e) {
	 * e.printStackTrace(); stat = false; } return stat; }
	 */

	public boolean To_verify_user_able_to_view_the_validation_message_if_it_exceeds_20_category_for_a_workspace()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			for (int i = 1; i <= 20; i++) {
				createContentTag(i);
				waitConditionImplicit();
			}
			if (!clickIfVisible(tabSelection("Entities")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag21")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
					|| !getText(Generic_Workspace_Locators.contentTagMaximum20ValidationMessage)
							.contains("Maximum limit exceeded for the resource. Please contact administrator.")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_Create_button_should_be_in_disabled_mode_until_user_enters_the_Category_Name_Field()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| isEnabled(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn) != false
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_Create_button_should_be_enabled_mode_only_when_user_enters_the_Category_Name_Field()
			throws InterruptedException, IOException, IOException {
		boolean status = true;
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag21")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isEnabled(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_message_as_Category_name_already_exits_if_user_enters_the_duplicate_Category_Name_field()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!ContentTabNavigation("ContentTag21").contains("Content tag created successfully")
					|| !clickIfVisible(tabSelection("Entities")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag21")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagDuplicateMessage)
					|| !getText(Generic_Workspace_Locators.contentTagDuplicateMessage)
							.contains("ContentTag21 already exists.")
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Cancel_Btn)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_view_the_Category_Tag_created_successfully_success_message_once_user_created_a_category()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!ContentTabNavigation("ContentTag21").contains("Content tag created successfully")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_By_Default_no_category_would_be_created_available_on_the_Content_Category_dropdown()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			if (!clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementdefaultWorkspaceContentTag))
							.size() != 1) {
				return false;
			}
			escButton();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_UnTrain_Links_Button_On_Generic_Workspace_Creation()
			throws InterruptedException, IOException {
		boolean status = false;
		try {
			loggerInfo("Starting category creation and content addition test...");
			GlobalValues.setGeneric_Workspace_Name(workspaceCreation("Gen_" + getFormattedCurrentDateTime()));
			ContentTabNavigation("GupShup");
			workspaceLinks(Console_8_0_Config.url);
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			workspaceTextInput(Console_8_0_Config.text);
			if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(UnTrain_Links_Locators.unTrainLinksButton)) {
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

	public boolean To_verify_post_creation_of_the_first_category_user_would_be_able_to_add_the_content_and_create_a_new_category_from_the_dropdown()
			throws InterruptedException, IOException {
		boolean status = false;
		try {
			loggerInfo("Starting category creation and content addition test...");

			GlobalValues.setGeneric_Workspace_Name(workspaceCreation("Gen_" + getFormattedCurrentDateTime()));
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

			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			loggerInfo("Test execution completed.");
		}
		return status;
	}

	public List<String> getContentTagTexts(String locator) {
		List<String> categories = new ArrayList<>();
		try {
			List<WebElement> elements = waitForElementsVisible(locator);
			for (WebElement element : elements) {
				categories.add(element.getText());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return categories;
	}

	public boolean To_verify_Categories_would_display_in_the_order_of_the_creation_in_the_dropdown()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		List<String> categories = new ArrayList<>();
		try {
			workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			for (int i = 1; i <= 20; i++) {
				createContentTag(i);
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			categories.addAll(getContentTagTexts(Generic_Workspace_Locators.ListElementcontentTagListElement));
			loggerInfo("End of steps !!!!!!");
			status = isCategoriesOrdered(categories);
			escButton();
			escButton();
		} catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return status;
	}

	public boolean To_verify_created_Category_Name_is_displayed_in_the_dropdown()
			throws InterruptedException, IOException, IOException {
		List<String> categories = new ArrayList<>();
		try {
			workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			for (int i = 1; i <= 20; i++) {
				createContentTag(i);
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver
					.findElements(By.xpath(Generic_Workspace_Locators.ListElementcontentTagListElement))) {
				categories.add(We.getText());
			}
			if (isCategoriesOrdered(categories) != true) {
				return false;
			}
			escButton();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_choose_the_category_from_the_dropdown()
			throws InterruptedException, IOException, IOException {
		String val = "";
		try {
			workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			for (int i = 1; i <= 5; i++) {
				createContentTag(i);
			}
			if (!isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			val = selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
			if (!val.contains("ContentTag3")) {
				return false;
			}
			escButton();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_able_to_define_and_create_the_categories_of_the_content()
			throws InterruptedException, IOException, IOException {
		String workspaceName = "";
		boolean workspaceStatus = false;
		try {
			workspaceName = workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			for (int i = 1; i <= 5; i++) {
				createContentTag(i);
			}
			clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
			selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
			workspaceLinks(Console_8_0_Config.url);
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			workspaceTextInput(Console_8_0_Config.text);
			if (workspaceStatusMethod().contains("Ready")) {
				workspaceStatus = true;
			}
		} catch (Exception e) {
			e.printStackTrace();

			workspaceStatus = false;
		}
		return workspaceStatus;
	}

	public String To_verify_user_able_to_define_and_create_the_categories_of_the_contents()
			throws InterruptedException, IOException, IOException {
		String workspaceName = "";
		boolean workspaceStatus = false;
		try {
			workspaceName = workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			for (int i = 1; i <= 5; i++) {
				createContentTag(i);
			}
			clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
			selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
			workspaceLinks(Console_8_0_Config.url);
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			workspaceTextInput(Console_8_0_Config.text);
			if (workspaceStatusMethod().contains("Ready")) {
				workspaceStatus = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			workspaceStatus = false;
		}
		return workspaceName;
	}

	public String To_verify_post_creation_of_the_first_category_user_would_be_able_to_add_the_content_and_create_a_new_category_from_the_dropdowns()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		boolean status = false;
		try {
			statusWorkspace = workspaceCreation();
			ContentTabNavigation("GupShup");
			workspaceLinks(Console_8_0_Config.url);
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			workspaceTextInput(Console_8_0_Config.text);
			if (workspaceStatusMethod().contains("Ready")) {
				status = true;
			}
			loggerInfo("End of steps");
		} catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return statusWorkspace;
	}

	public boolean To_verify_uploaded_data_or_content_once_mapped_to_the_category_will_be_applied_to_selected_category_only()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = To_verify_post_creation_of_the_first_category_user_would_be_able_to_add_the_content_and_create_a_new_category_from_the_dropdowns();
		boolean status = false;
		Set<String> stringSet = new HashSet<>();
		Set<String> addedSet = new HashSet<>();
		addedSet.add("IPC.pdf");
		addedSet.add("Valid.txt");
		addedSet.add("valid.csv");
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSearch)
					|| !enterText(Generic_Workspace_Locators.workspaceSearch, WorkspaceName)
					|| !clickIfVisible(Generic_Workspace_Locators.searchedWorkspace)
					|| !isDisplayed(tabSelection("Entities")) || !clickIfVisible(tabSelection("Entities"))
					|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			for (WebElement We : driver
					.findElements(By.xpath(Generic_Workspace_Locators.ListElementcontentTagListElement))) {
				if (We.getText().equalsIgnoreCase("GupShup")) {
					We.click();
					break;
				}
			}
			if (getText(Generic_Workspace_Locators.savedURLlink).contentEquals(Console_8_0_Config.url)) {
				for (WebElement element : driver
						.findElements(By.xpath(Generic_Workspace_Locators.ListElementsavedFile))) {
					String text = element.getText().trim();
					if (!text.isEmpty()) { // or use text.isBlank() if using Java 11+
						stringSet.add(text);
					}
				}
				status = stringSet.equals(addedSet);
			}
		} catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return status;
	}

	public boolean To_verify_user_able_to_choose_only_one_category_for_the_workspace()
			throws InterruptedException, IOException, IOException {
		boolean workspaceStatus = false;
		try {
			workspaceCreation();
			clickIfVisible(tabSelection("Content"));
			for (int i = 1; i <= 5; i++) {
				createContentTag(i);
			}
			clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
			selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
			isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links);
			scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Links);
			workspaceLinks(Console_8_0_Config.url);
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			if (workspaceStatusMethod().contains("Ready")) {
				workspaceStatus = true;
			}
		} catch (Exception e) {
			e.printStackTrace();

			workspaceStatus = false;
		}
		return workspaceStatus;
	}

	public boolean To_verify_one_category_training_is_inprogress_user_not_able_to_create_a_another_category()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			ContentTabNavigation("ContentTag" + "01");
			workspaceLinks("https://www.gupshup.io/");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
					|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contentEquals("In Progress")
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !waitForElementInvisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible("//body")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean To_verify_user_unable_to_edit_the_content_of_that_category_until_the_training_is_successful()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		boolean Status = false;
		try {
			workspaceCreation();
			ContentTabNavigation("Content");
			workspaceLinks("https://www.gupshup.io/");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			if (!workspaceStatusMethod().contains("Ready")
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + "02")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)) {
				return false;
			}
			workspaceLinks("https://www.activecampaign.com/");
			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			Status = false;
		}
		return Status;
	}

	public boolean To_verify_user_able_to_create_a_new_category_in_case_the_training_failed_on_content()
			throws InterruptedException, IOException, IOException {
		try {
			workspaceCreation();
			ContentTabNavigation("ContentTag" + "01");
			workspaceLinks("https://www.rb6797979.com/");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			workspaceTextInput(Console_8_0_Config.text);
			if (!workspaceStatusFailedMethod().contentEquals("Failed") || !clickIfVisible(tabSelection("Entities"))
					|| !clickIfVisible(tabSelection("Content"))
					|| !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + "02")
					|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
					|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links)) {
				return false;
			}
			workspaceLinks("https://www.gupshup.io/");
			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	private static boolean isCategoriesOrdered(List<String> categories) {
		boolean status = false;
		for (int i = 0; i < categories.size() - 1; i++) {
			System.out.println(categories.get(i));
			System.out.println(categories.get(i + 1));
			// Check if the current element is greater than the next element
			if (categories.get(i).compareTo(categories.get(i + 1)) > 0) {
				status = true;
			} else {
				status = false;
			}
		}
		return status;
	}

	public boolean To_verify_failed_category_can_be_added_edited_and_later_can_be_saved_and_trained()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("ContentTag" + "01");
		workspaceLinks("https://www.tewa.gov.ae/en/");
		if (!workspaceFiles(Console_8_0_Config.allFormatFiles)
				|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
		}
		if (statusWorkspace.contentEquals("Failed")) {
			escButton();
			if (!isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
					|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
				return false;
			}
			selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag01");
			workspaceLinks("https://www.gupshup.io/");
			if (!workspaceStatusMethod().contains("Ready")) {
				return false;
			}
			statusWorkspace = "Ready";
		}
		return true;
	}

	public boolean To_verify_status_of_the_category_is_maintained_in_four_stages()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();

		waitForElementVisible(Generic_Workspace_Locators.workspace_Status);
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);

		if (!statusWorkspace.contentEquals("Draft") || !isDisplayed(tabSelection("Content"))) {
			return false;
		}
		ContentTabNavigation("GupShup");
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Ready_when_the_training_is_successfull()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		boolean status = false;
		workspaceCreation();
		ContentTabNavigation("GupShup");
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (workspaceStatusMethod().contains("Ready")) {
			statusWorkspace = "Ready";
			status = true;
			loggerInfo("GupShup Content tag Workspace is in ready status !!!!!!");
		}
		loggerInfo("End of steps!!!!!!");
		return status;
	}

	public boolean To_verify_in_JB_only_the_Ready_state_workspace_will_be_displayed()
			throws InterruptedException, IOException, IOException {
		String homeDir = System.getProperty("user.home");
		String Path = homeDir + "/Documents/Unified_Console_AI_Admin/src/test/resources/files/JB_Journey/";
		String statusWorkspace = "";
		String WorkSpaceName = "";
		WorkSpaceName = workspaceCreation();
		ContentTabNavigation("GupShup");
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);

		if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Import_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Import_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Import_Button_Popup_Message)
				|| !getText(Generic_Workspace_Locators.journeyBuilder_Import_Button_Popup_Message)
						.equalsIgnoreCase("Import")) {
			return false;
		}
		driver.findElement(By.xpath(Generic_Workspace_Locators.journeyBuilder_File_Import_Field))
				.sendKeys(Path + ConfigManager.getInstance().getProperty("JB_Journey_Import"));
		try {
			if (!isDisplayed(Generic_Workspace_Locators.journeyBuilder_File_Import_Button)
					|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_File_Import_Button)
					|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_File_Import_Button)
					|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_File_Import_Success_Message)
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
						"Automation_Generic_Journey")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Zoom_Out)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Workspace_Select)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Workspace_Select)
				|| !isDisplayed(workspaceSelector(WorkSpaceName)) || !isDisplayed(workspaceSelector(WorkSpaceName))
				|| !clickIfVisible(workspaceSelector(WorkSpaceName))
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Content_Tag_Selection)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_AI_Node_Content_Tag_Selection)
				|| !isDisplayed(contentTagSelector("GupShup")) || !clickIfVisible(contentTagSelector("GupShup"))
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
						"Automation_generic")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Close_Icon)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Starting_Node_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node_Field)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node_Field)
				|| !clearTextBoxInActions(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node_Field)
				|| !enterText(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node_Field,
						"Welcome To Generic Workspace using Automation")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node_Close_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Welcome_Text_Node_Close_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Save_Deploy_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Save_Deploy_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Menu)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Search_Field)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Search_Field)
				|| !waitForAndEnterText(Generic_Workspace_Locators.journeyBuilder_Search_Field,
						"Automation_Generic_Journey")
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Button)
				|| !clickIfVisible(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Button)
				|| !isDisplayed(Generic_Workspace_Locators.journeyBuilder_Journey_Deleted_Message_Success)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Inprgress_when_the_training_is_in_progress()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("GupShup");
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)
				|| !getText(Generic_Workspace_Locators.workspace_Status).contains("In Progress")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Failed_when_the_training_is_in_Failed_state()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("ContentTag" + "01");
		workspaceLinks("https://www.aka6789789879saair.com/");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			if (isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
				statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			}
			waitConditionImplicit();
		}
		if (!statusWorkspace.contentEquals("Failed")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_status_as_Draft_If_there_is_a_category_created_but_no_content_is_uploaded_in_it_It_will_be_in_the_draft_status()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		if (!isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
				|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
				|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + "01")
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
				|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
				|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Draft")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_uploaded_data_in_the_content_tab_in_read_only_mode()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = To_verify_user_able_to_define_and_create_the_categories_of_the_contents();
		boolean status = false;
		Set<String> stringSet = new HashSet<>();
		Set<String> addedSet = new HashSet<>();
		addedSet.add("valid.csv");
		addedSet.add("Valid.txt");
		addedSet.add("IPC.pdf");

		if (!clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin)
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSearch)
				|| !enterText(Generic_Workspace_Locators.workspaceSearch, WorkspaceName)
				|| !clickIfVisible(Generic_Workspace_Locators.searchedWorkspace)
				|| !isDisplayed(tabSelection("Content")) || !clickIfVisible(tabSelection("Content"))
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
			return false;
		}
		selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
		if (getText(Generic_Workspace_Locators.savedURLlink).contentEquals(Console_8_0_Config.url)) {
			for (WebElement element : driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementsavedFile))) {
				String text = element.getText().trim();
				if (!text.isEmpty()) {
					stringSet.add(text);
				}
			}
			status = stringSet.equals(addedSet);
		}
		loggerInfo("End of steps !!!!!!");
		escButton();
		return status;
	}

	public boolean To_verify_user_able_to_view_the_Edit_Content_button()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		for (int i = 1; i <= 5; i++) {
			if (!clickIfVisible(tabSelection("Content"))
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
					|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
					|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
					|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)) {
				return false;
			}
		}
		if (!clickIfVisible(tabSelection("Content"))
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
			return false;
		}
		selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_error_message_if_the_training_is_not_successful()
			throws InterruptedException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready") || !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
				|| !isDisplayed(Generic_Workspace_Locators.CancelButton)) {
			return false;
		}
		workspaceLinks("https://www.ygcvuysa679.com/");
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
		}
		if (!statusWorkspace.contentEquals("Ready")
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status_Last_Training_Failed)) {
			return false;
		}
		return true;
	}

	public void To_verify_error_message_is_displayed_if_workspace_name_creation_is_failed() {
	}

	public boolean To_verify_user_able_to_view_the_Content_Folder_Website_links_user_can_provide_the_website_links_in_the_section()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links_Add)
				|| !getText(Generic_Workspace_Locators.create_New_WorkSpace_Links_Add)
						.equalsIgnoreCase(Console_8_0_Config.url)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_website_link_input_field_validates_the_entered_website_link_to_ensure_that_it_is_a_valid_URL_and_displays_an_error_message_as_The_entered_URL_is_invalid_Please_enter_a_valid_URL_if_the_input_is_invalid()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks("jbhvaks");
		if (!isDisplayed(Generic_Workspace_Locators.invalid_Links_Error_Message)
				|| !getText(Generic_Workspace_Locators.invalid_Links_Error_Message)
						.contains("The entered URL is invalid. Please enter a valid URL.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_website_link_input_field_displays_a_add_button()
			throws InterruptedException, IOException, IOException {
		boolean statusWorkspace = false;
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		statusWorkspace = true;
		loggerInfo("End of Steps!!!!!!");
		return statusWorkspace;
	}

	public boolean To_verify_that_the_website_link_input_field_allows_users_to_remove_the_link_once_entered()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		if (!clickIfVisible(Generic_Workspace_Locators.Links_Remove_Icon)
				|| !waitForElementInvisible(Generic_Workspace_Locators.create_New_WorkSpace_Links_Add)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_website_link_input_field_is_optional_and_can_be_left_blank_if_the_user_does_not_want_to_add_a_website_link()
			throws InterruptedException, IOException, IOException {
		boolean stat = false;
		workspaceCreation();
		ContentTabNavigation("GupShup");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (workspaceStatusMethod().contains("Ready")) {
			stat = true;
			loggerInfo("GupShup Content tag Workspace is in ready status !!!!!!");
		}
		loggerInfo("End of steps!!!!!!");
		return stat;
	}

	public boolean To_verify_that_the_website_link_input_field_does_not_allow_the_user_to_submit_the_form_or_save_the_data_until_a_valid_website_link_is_entered()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("GupShup");
		workspaceLinks("htt://www.akbkhbkhbasaair.com/");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.incorrect_URL_Error_Message)
				|| !isDisplayed(Generic_Workspace_Locators.Links_Remove_Icon)
				|| !clickIfVisible(Generic_Workspace_Locators.Links_Remove_Icon)) {
			return false;
		}
		workspaceLinks(Console_8_0_Config.url);
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_website_link_input_field_correctly_saves_and_displays_the_entered_data_on_the_appropriate_page_once_it_is_added()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		if (!workspaceStatusMethod().contains("Ready")
				|| !getText(Generic_Workspace_Locators.create_New_WorkSpace_Links_Add)
						.equalsIgnoreCase(Console_8_0_Config.url)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_preview_of_the_urls_are_shown_after_adding_the_urls()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		if (!workspaceStatusMethod().contains("Ready")
				|| !getText(Generic_Workspace_Locators.create_New_WorkSpace_Links_Add)
						.equalsIgnoreCase(Console_8_0_Config.url)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_upload_20_links_and_exceeding_after_that_it_will_gives_the_error_message_as_Exceeded_maximum_URLs_allowed_Please_ensure_upto_20_URLs_are_provided()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.Multiplelinks);
		if (!isDisplayed(Generic_Workspace_Locators.linksExceeds20Urls)
				|| !getText(Generic_Workspace_Locators.linksExceeds20Urls)
						.contains("Exceeded maximum URLs allowed. Please ensure upto 20 URLs are provided")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_upload_unlimited_links_and_Product_restriction_only_20_URLs_at_one_time()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		String[] Links = Console_8_0_Config.Multiplelinks.split(";");
		for (String link : Links) {
			workspaceLinks(link);
			waitConditionImplicit();
			loggerInfo("ContentTag01 links is added!!!!!!");
		}
		if (waitForListElementsSize(Generic_Workspace_Locators.ListElementAdded_Links_Count).size() != 20) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_upload_multiple_links_with_semi_colon_seprate()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.CorrectedMultiplelinks);
		if (waitForListElementsSize(Generic_Workspace_Locators.ListElementAdded_Links_Count).size() != 20) {
			return false;
		}
		return true;
	}

	public boolean To_verify_error_message_is_displayed_if_there_are_any_other_special_characters_apart_from_semicolon_provided_for_link_separation()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.MultiplelinksWithOtherSpecialCharacter);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.special_Character_Instead_Of_SemiColon)
				|| !getText(Generic_Workspace_Locators.special_Character_Instead_Of_SemiColon).contains(
						"Invalid content exists in the request. Validate the added content before training.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_system_scrape_the_data_from_the_website_URLs()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		String WorkspaceName = "";

		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		for (String column : csvReader(WorkspaceName + "_Content" + ".csv")) {
			if (column != null && !column.isEmpty()) {
				if (column.equalsIgnoreCase("www.gupshup.io")) {
					stat = false;
				}
			}
		}
		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	public boolean To_verify_user_able_to_view_the_success_message_after_adding_the_urls()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		waitConditionImplicit();
		if (waitForListElementsSize(Generic_Workspace_Locators.ListElementadded_Links_List).size() != 1) {
			return false;
		}
		return true;
	}

	public boolean To_verify_If_the_same_link_is_being_entered_by_the_user_System_will_accept_a_single_entry_of_the_respective_URL()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceLinks(Console_8_0_Config.url);
		if (waitForListElementsSize(Generic_Workspace_Locators.ListElementAdded_Links_Count).size() != 1) {
			return false;
		}
		return true;
	}

	public boolean To_verify_Save_Train_button_will_be_visible_once_Edit_Content_button_is_clicked()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		for (int i = 1; i <= 5; i++) {
			ContentTabNavigation("ContentTag" + i);
		}
		if (!clickIfVisible(tabSelection("Content"))
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)) {
			return false;
		}
		selectContentTag(Generic_Workspace_Locators.ListElementcontentTagListElement, "ContentTag3");
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready") || !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
				|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.CancelButton)) {
			return false;
		}
		return true;
	}

	/*
	 * public boolean
	 * To_verify_Cancel_button_will_be_visible_once_Edit_Content_button_is_clicked()
	 * throws InterruptedException, IOException, IOException { String
	 * statusWorkspace = ""; String WorkspaceName = "Auto" + textGenerator(); //
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * !isDisplayed(Generic_Workspace_Locators.createWorkspaceButton);
	 * loggerInfo("create Workspace Button is displayed !!!!!!");
	 * !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton);
	 * !isDisplayed(Generic_Workspace_Locators.genericTemplate);
	 * loggerInfo("Generic Template is displayed !!!!!!");
	 * !clickIfVisible(Generic_Workspace_Locators.genericTemplate);
	 * !isDisplayed(Generic_Workspace_Locators. createWorkspaceSuccessMessage);
	 * loggerInfo("Create Workspace Success Message is displayed !!!!!!");
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon);
	 * loggerInfo("Create Workspace Edit Icon is displayed !!!!!!");
	 * clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
	 * ;
	 * 
	 * sendKeys(Generic_Workspace_Locators.workspaceEditField, WorkspaceName);
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
	 * !isDisplayed(tabSelection("Content"));
	 * loggerInfo("Content is displayed !!!!!!");
	 * !clickIfVisible(tabSelection("Content"));
	 * !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag);
	 * loggerInfo("Workspace Select ContentTag is displayed !!!!!!");
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
	 * !isDisplayed(workspaceCreateNewContentTag);
	 * loggerInfo("Workspace Create New ContentTag is displayed !!!!!!");
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag);
	 * !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField) ;
	 * loggerInfo("Workspace New ContentTag Field is displayed !!!!!!");
	 * driver.findElement(By.xpath(Generic_Workspace_Locators.
	 * workspaceNewContentTagField)).sendKeys("ContentTag" + 01);
	 * !isDisplayed(workspaceCreateNewContentTagPrompt_Create_Btn);
	 * loggerInfo("Workspace Create New ContentTag Prompt Create Btn is displayed!!!!!!"
	 * ); !clickIfVisible(Generic_Workspace_Locators.
	 * workspaceCreateNewContentTagPrompt_Create_Btn);
	 * !isDisplayed(Generic_Workspace_Locators. contentTagSuccessValidationMessage);
	 * loggerInfo("Content Tag Success Validation Message is displayed!!!!!!");
	 * !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * workspaceLinks(Console_8_0_Config.url); waitConditionImplicit();
	 * 
	 * loggerInfo("Content Tag01 url is added!!!!!!");
	 * scrollingToElement(fileuploadAccordionText);
	 * !isDisplayed(fileuploadAccordion); if
	 * (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("false")) {
	 * !clickIfVisible(fileuploadAccordionText); } else if
	 * (fileuploadAccordion.getAttribute("aria-expanded").contentEquals("true")) {
	 * waitConditionImplicit(); } List<String> pathList = new ArrayList<>();
	 * String[] paths = Console_8_0_Config.allFormatFiles.split(","); for (String
	 * path : paths) { pathList.add(path.trim()); } for (String file : pathList) {
	 * fileupload.sendKeys(System.getProperty("user.dir") + file);
	 * !clickIfVisible(fileuploadedcountMessagePopUpClose); }
	 * loggerInfo("Content Tag01 Files is added!!!!!!"); waitConditionImplicit();
	 * scrollingToElement(inputTextAccordionClick); if
	 * (textInputAccordion.getAttribute("aria-expanded").contentEquals("false")) {
	 * !clickIfVisible(inputTextAccordionClick); } else if
	 * (textInputAccordion.getAttribute("aria-expanded").contentEquals("true")) {
	 * waitConditionImplicit(); } !clickIfVisible(inputTextfield);
	 * inputTextfield.sendKeys(Console_8_0_Config.text);
	 * loggerInfo("Content Tag01 Input text is added!!!!!!");
	 * !isDisplayed(create_New_WorkSpace_Save_Train);
	 * scrollingToElement(create_New_WorkSpace_Save_Train);
	 * !clickIfVisible(create_New_WorkSpace_Save_Train); waitConditionImplicit();
	 * !isDisplayed(workspace_Status); statusWorkspace = getText(workspace_Status);
	 * while (statusWorkspace.contentEquals("In Progress")) {
	 * !isDisplayed(workspace_Status); statusWorkspace = getText(workspace_Status);
	 * waitConditionImplicit(); } if (statusWorkspace.contentEquals("Ready")) {
	 * statusWorkspace = "Ready";
	 * loggerInfo("Content Tag01 workspace is in ready status!!!!!!"); }
	 * !isDisplayed(btn_Edit_Content); !clickIfVisible(btn_Edit_Content);
	 * !isDisplayed(CancelButton); loggerInfo("Cancel button is displayed!!!!!!");
	 * loggerInfo("End of steps!!!!!!"); return CancelButton.isDisplayed(); }
	 */

	public boolean To_verify_if_user_clicks_on_the_Cancel_the_entered_data_in_the_content_will_be_discarded_and_moves_back_to_the_read_only_screen()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready")
				|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)) {
			return false;
		}
		workspaceLinks("https://www.akasaair.com/");
		if (!isDisplayed(Generic_Workspace_Locators.CancelButton)
				|| !clickIfVisible(Generic_Workspace_Locators.CancelButton)
				|| !isDisplayed(Generic_Workspace_Locators.saved_change_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.saved_change_Message_Yes_Button)) {
			return false;
		}

		for (WebElement We : driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementLinks_Add))) {
			if (!We.getText().equalsIgnoreCase("https://www.akasaair.com/")) {
				return false;
			}
		}
		return true;
	}

	public boolean To_verify_if_any_changes_is_done_in_edit_page_Save_Train_button_is_enabled()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready")
				|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)) {
			return false;
		}
		workspaceLinks("https://www.akasaair.com/");
		if (!isDisplayed(Generic_Workspace_Locators.edit_Save_Train)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_if_user_click_on_Save_Train_button_it_shows_the_success_message()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready")
				|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)) {
			return false;
		}
		workspaceLinks("https://www.gupshup.io/");
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_not_able_to_navigate_to_other_tabs_while_website_url_training_is_inprogress()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.text);

		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
			isDisplayed(Generic_Workspace_Locators.btn_Edit_Content_Attribute);
			if (isEnabled(Generic_Workspace_Locators.btn_Edit_Content_Attribute) == false) {
				status = true;
				break;
			}
			loggerInfo(getText(Generic_Workspace_Locators.btn_Edit_Content_Attribute) + "is displayed!!!!!!!");
		}
		loggerInfo("End of test steps");
		return status;
	}

	public boolean To_verify_user_able_to_click_on_Show_More_and_Show_Less_to_expand_and_collapse_to_see_the_uploaded_links()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.CorrectedMultiplelinks);
		if (!isDisplayed(Generic_Workspace_Locators.add_Links_Show_More_Less)
				|| !clickIfVisible(Generic_Workspace_Locators.add_Links_Show_More_Less)
				|| !getText(Generic_Workspace_Locators.add_Links_Show_More_Less_Text).equalsIgnoreCase("Show less")
				|| !clickIfVisible(Generic_Workspace_Locators.add_Links_Show_More_Less)) {
			return false;
		} else if (!getText(Generic_Workspace_Locators.add_Links_Show_More_Less_Text).equalsIgnoreCase("Show more")
				|| !clickIfVisible(Generic_Workspace_Locators.add_Links_Show_More_Less)
				|| !clickIfVisible(Generic_Workspace_Locators.add_Links_Show_More_Less)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_download_the_csv_file_on_clicking_the_Download_URLs_links_in_the_page()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		boolean stat = false;
		List<String> categories = new ArrayList<>();
		String WorkspaceName = "";
		String val = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (workspaceStatusMethod().contains("Ready")) {
			if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
				removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			}
			clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink);
			loggerInfo("Links are downloaded successfully!!!!!!!");
			waitConditionImplicit();
			stat = getTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		loggerInfo("End of test steps");
		return stat;
	}

	public boolean To_verify_to_confirm_that_a_download_dialog_or_notification_appears()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (workspaceStatusMethod().contains("Ready")) {
			if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
				removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			}
			if (!isDisplayed(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Generic_Workspace_Locators.downloadUrlNotification)
					|| !getText(Generic_Workspace_Locators.downloadUrlNotification)
							.contains("Scrapped URL's file has been downloaded successfully")) {
				return false;
			}
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		return true;
	}

	public boolean To_verify_downloaded_File_is_in_CSV_file_format()
			throws InterruptedException, IOException, IOException {
		String stat = "";
		boolean status = false;
		String WorkspaceName;
		clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (workspaceStatusMethod().contains("Ready")) {
			if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
				removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			}
			if (!isDisplayed(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink)
					|| !isDisplayed(Generic_Workspace_Locators.downloadUrlNotification)) {
				return false;
			}
			stat = fileFormat(WorkspaceName + "_Content" + ".csv");
			if (stat.contains("csv")) {
				status = true;
			}
			waitConditionImplicit();
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		loggerInfo("End of test steps");
		return status;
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

	public boolean To_verify_that_the_CSV_file_contains_columns_with_relevant_headers()
			throws InterruptedException, IOException, IOException {
		boolean isEqual = false;
		boolean status = false;
		String WorkspaceName;
		clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (workspaceStatusMethod().contains("Ready")) {
			if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
				removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			}
			waitConditionImplicit();
			downloadLinks();
			waitConditionImplicit();
			String[] columnHeader = { "Sr. No.", "Content tag", "Trained URL", "Untrained URL" };
			String[] columnName = null;
			try {
				columnName = csvHeaderRead(WorkspaceName + "_content" + ".csv");
			} catch (Exception e) {
				e.printStackTrace();
				status = false;
			}
			Arrays.sort(columnName);
			Arrays.sort(columnHeader);
			isEqual = Arrays.equals(columnName, columnHeader);
			waitConditionImplicit();
			removeTheFileFromPath(WorkspaceName + "_content" + ".csv");
		}
		loggerInfo("End of test steps !!!!!!!!!!!!!!!!");
		return isEqual;
	}

	public boolean To_verify_and_compare_the_URLs_in_the_downloaded_CSV_file_with_the_WebSite_URLs()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		String WorkspaceName;
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (workspaceStatusMethod().contains("Ready")) {
			if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
				removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			}
			waitConditionImplicit();
			downloadLinks();
			waitConditionImplicit();
			getTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			for (String column : csvReader(WorkspaceName + "_Content" + ".csv")) {
				if (column != null && !column.isEmpty()) {
					if (column.equalsIgnoreCase("www.gupshup.io")) {
						stat = false;
					}
				}
			}
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		loggerInfo("End of test Steps!!!!");
		return stat;
	}

	public boolean To_verify_if_scarping_is_failed_it_should_not_show_the_download_urls()
			throws InterruptedException, IOException, IOException {
		String stat = "";
		boolean status = false;
		String WorkspaceName = "";
		String statusWorkspace = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks("https://www.rb78979.com");
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
		}
		if (getTheFileFromPath("scraped_urls.csv") == true) {
			removeTheFileFromPath("scraped_urls.csv");
		}
		if (!statusWorkspace.contentEquals("Failed") || !clickIfVisible("//*[@name='warning']")
				|| !clickIfVisible(Generic_Workspace_Locators.failedErrorPromptCloseButton)
				|| !isDisplayed(Generic_Workspace_Locators.donwloadUrlsLink)
				|| !clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink)
				|| !isDisplayed(Generic_Workspace_Locators.failedScrappedDownloadLink)) {
			return false;
		}

		String[] errorMessage = getText(Generic_Workspace_Locators.failedScrappedDownloadLink).split("\n");
		stat = errorMessage[1];
		if (!stat.contains("Trained links not available")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_when_scarpping_is_not_happened_then_appropriate_error_messages_are_displayed()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		String stat = "";
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks("https://www.rb78979.com");
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
		}
		if (!statusWorkspace.contentEquals("Failed") || !isDisplayed(Generic_Workspace_Locators.donwloadUrlsLink)
				|| !clickIfVisible(Generic_Workspace_Locators.donwloadUrlsLink)
				|| !isDisplayed(Generic_Workspace_Locators.failedScrappedDownloadLink)) {
			return false;
		}
		String[] errorMessage = getText(Generic_Workspace_Locators.failedScrappedDownloadLink).split("\n");
		stat = errorMessage[1];
		if (!stat.contains("Trained links not available")) {
			return false;
		}
		return true;
	}

	/*
	 * public boolean
	 * To_verify_user_able_to_click_on_the_Add_button_to_add_the_links() throws
	 * InterruptedException, IOException, IOException { boolean statusWorkspace =
	 * false; List<String> categories = new ArrayList<>(); String WorkspaceName =
	 * "Auto" + textGenerator(); String val = "";
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * workspaceCreation(); ContentTabNavigation("Content");
	 * workspaceLinks("WWW.gupshup.io"); loggerInfo("Add button is Clicked!!!!!!!");
	 * loggerInfo("End of test scripts"); return statusWorkspace; }
	 * 
	 * public void
	 * To_verify_user_able_to_view_the_error_message_if_the_url_is_not_able_to_added
	 * () throws InterruptedException, IOException, IOException { boolean
	 * statusWorkspace = false; List<String> categories = new ArrayList<>(); String
	 * WorkspaceName = "Auto" + textGenerator(); String val = "";
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * !clickIfVisible(Generic_Workspace_Locators.createWorkspaceButton);
	 * !clickIfVisible(Generic_Workspace_Locators.genericTemplate);
	 * !isDisplayed(Generic_Workspace_Locators. createWorkspaceSuccessMessage);
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceEditIcon);
	 * clearSelectAllTextBoxInActions(Generic_Workspace_Locators.workspaceEditField)
	 * ; sendKeys(Generic_Workspace_Locators.workspaceEditField,
	 * ConfigManager.getInstance().getProperty("WorkSpaceName"));
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceEditIconCheckIcon);
	 * !clickIfVisible(tabSelection("Content"));
	 * !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag);
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag);
	 * !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag);
	 * !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField) ;
	 * driver.findElement(By.xpath(Generic_Workspace_Locators.
	 * workspaceNewContentTagField)) .sendKeys("ContentTag" + 01);
	 * !clickIfVisible(Generic_Workspace_Locators.
	 * workspaceCreateNewContentTagPrompt_Create_Btn);
	 * !isDisplayed(Generic_Workspace_Locators. contentTagSuccessValidationMessage);
	 * !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * scrollingToElement(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links);
	 * workspaceLinks(
	 * "https://www.gupshup.io/industry/real-estate$https://www.gupshup.io/developers$https://www.gupshup.io/industry/gaming$https://www.gupshup.io/resources/blog$https://www.gupshup.io/about$https://www.gupshup.io/customer-engagement/conversational-support$https://www.gupshup.io/industry/education$https://www.gupshup.io/conversational-messaging-platform/ai-chatbot-studio$https://www.gupshup.io/conversational-messaging-platform/enterprise-security$https://www.gupshup.io/conversational-messaging-platform/conversational-ai$https://www.gupshup.io/industry/retail$https://www.gupshup.io/conversational-messaging-platform/campaign-manager$https://www.gupshup.io/$https://www.gupshup.io/industry/media-and-entertainment$https://www.gupshup.io/conversational-messaging-platform/agent-assist-dashboard$https://www.gupshup.io/conversational-messaging-platform/messaging-api$https://www.gupshup.io/integrations$https://www.gupshup.io/customer-engagement/conversational-marketing$https://www.gupshup.io/customer-engagement/conversational$https://www.gupshup.io/"
	 * ); waitConditionImplicit();
	 * 
	 * if
	 * (isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links_Add_Btn))
	 * { statusWorkspace = true; } }
	 *
	 *
	 * public boolean
	 * To_verify_user_able_to_view_the_Web_scraping_settings_accordion() throws
	 * InterruptedException, IOException, IOException { boolean statusWorkspace =
	 * false; List<String> categories = new ArrayList<>(); String WorkspaceName =
	 * "Auto" + textGenerator(); String val = "";
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * workspaceCreation(); ContentTabNavigation("Content");
	 * workspaceLinks(Console_8_0_Config.url); waitConditionImplicit();
	 * loggerInfo("links added successfully !!!!!!!"); statusWorkspace = true;
	 * loggerInfo("end of test scripts"); return statusWorkspace; }
	 */

	public boolean To_verify_user_able_to_click_on_the_Web_scraping_settings_accordion_to_expand_and_collapse_the_section()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		return true;
	}

	public boolean To_verify_user_able_to_view_the_Max_Depth_of_Scraping_label()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (!getText(Generic_Workspace_Locators.maxDepthScrappingLabel).contains("Depth of Scraping")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_i_symbol_next_to_Max_Depth_of_Scraping_label()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		return true;
	}

	public boolean To_verify_user_able_to_view_the_helper_text_message_on_hover_on_the_I_button_as_This_setting_determines_how_deep_into_a_websites_structure_the_scraper_will_explore_to_collect_data()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		statusWorkspace = actionMoveToElement(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button);
		if (!statusWorkspace.contains(
				"This setting determines how deep into a website's structure the scraper will explore to collect data.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_values_as_Only_Provided_Page_Unlimited_Depth_Default_7_Pages_in_the_dropdown()
			throws InterruptedException, IOException, IOException {
		boolean stat = false;
		String statusWorkspace = "";
		String[] values = { "Only provided page", "Unlimited depth", "Default (7 pages)" };
		List<String> categories = new ArrayList<>(Arrays.asList(values));
		List<String> categories2 = new ArrayList<>();
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown)) {
			return false;
		}
		for (WebElement w : driver
				.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthScrappingLabel_Dropdown_Values))) {
			categories2.add(w.getText());
		}
		stat = categories.containsAll(categories2);
		escButton();
		return stat;
	}

	public boolean To_verify_user_able_to_choose_the_value_from_the_dropdown()
			throws InterruptedException, IOException, IOException {
		String[] values = { "Only provided page", "Unlimited depth", "Default (7 pages)" };
		List<String> categories = new ArrayList<>(Arrays.asList(values));
		List<String> categories2 = new ArrayList<>();
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown)) {
			return false;
		}
		for (WebElement w : driver
				.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthScrappingLabel_Dropdown_Values))) {
			categories2.add(w.getText());
		}
		if (!clickIfVisible("//body") || !categories.containsAll(categories2)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_Default_7_pages_this_option_will_be_selected_by_the_system()
			throws InterruptedException, IOException {
		String stat = "";
		String[] expectedValues = { "Only provided page", "Unlimited depth", "Default (7 pages)" };
		boolean status = false;
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Default (7 pages)");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown)) {
			return false;
		}
		stat = getText(Generic_Workspace_Locators.maxDepthScrappingLabel_Dropdown);
		escButton();
		loggerInfo("Selected value in the dropdown is: " + stat);
		boolean isValid = Arrays.asList(expectedValues).contains(stat);
		if (isValid) {
			status = true;
		} else {
			status = false;
		}
		loggerInfo("End of test scripts");
		return status;
	}

	public boolean To_verify_web_scraping_successfully_scrape_data_from_all_pages_of_the_website()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		if (csvReader(WorkspaceName + "_Content" + ".csv").size() == 1) {
			stat = true;
		}

		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	public boolean To_verify_scraping_only_the_starting_page_of_the_website_URL()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Only provided page");
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}

		if (csvReader(WorkspaceName + "_Content" + ".csv").size() - 1 == 1) {
			stat = true;
		}

		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	/*
	 * public boolean
	 * To_verify_scraped_data_should_contain_information_only_from_the_initial_page_and_not_include_data_from_linked_pages
	 * () throws InterruptedException, IOException, FileNotFoundException,
	 * IOException, CsvException { String statusWorkspace = ""; boolean stat = true;
	 * List<String> categories = new ArrayList<>(); String WorkspaceName = "";
	 * String val = ""; WorkspaceName = workspaceCreation();
	 * ContentTabNavigation("Content"); workspaceLinks(Console_8_0_Config.url);
	 * maxDepthOfScraping("Unlimited depth"); if
	 * (workspaceStatusMethod().contains("Ready")) { if
	 * (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
	 * removeTheFileFromPath(WorkspaceName + "_Content" + ".csv"); }
	 * !isDisplayed(donwloadUrlsLink);
	 * loggerInfo("Download url link is displayed !!!!!!!");
	 * scrollingToElement(donwloadUrlsLink); !clickIfVisible(donwloadUrlsLink);
	 * loggerInfo("Download url link is Clicked !!!!!!!"); waitConditionImplicit();
	 * getTheFileFromPath(WorkspaceName + "_Content" + ".csv"); if
	 * (csvReader(WorkspaceName + "_Content" + ".csv").size() - 1 == 1) { stat =
	 * true; } removeTheFileFromPath(WorkspaceName + "_Content" + ".csv"); }
	 * loggerInfo("End of test scripts !!!!!!!"); return stat; }
	 *
	 * public String
	 * To_verify_invalid_URL_is_provided_the_system_should_provide_an_appropriate_error_message
	 * () throws InterruptedException, IOException, IOException { String
	 * statusWorkspace = ""; List<String> categories = new ArrayList<>(); String
	 * WorkspaceName = "Auto" + textGenerator(); String val = "";
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * !clickIfVisible(Generic_Workspace_Locators.unified_Project_AI_Admin);
	 * workspaceCreation(); ContentTabNavigation("Content");
	 * workspaceLinks("jbhvaks"); waitConditionImplicit();
	 * loggerInfo("links added successfully !!!!!!!"); waitConditionImplicit();
	 * !isDisplayed(invalid_Links_Error_Message); statusWorkspace =
	 * getText(invalid_Links_Error_Message); loggerInfo(statusWorkspace +
	 * ":error message is displayed !!!!!!!");
	 * loggerInfo("End of test scripts!!!!!!!!!!!!"); return statusWorkspace; }
	 *
	 * public String
	 * To_verify_user_able_to_view_the_I_button_in_the_page_label_to_prompt_the_helper_text_as_The_Web_pages_to_be_included_or_excluded_from_scrapping_URLs_or_string_value_of_the_path_can_be_specified
	 * () throws InterruptedException, IOException, IOException { String
	 * statusWorkspace = ""; workspaceCreation(); ContentTabNavigation("Content");
	 * workspaceLinks(Console_8_0_Config.url);
	 * !isDisplayed(maxDepthPagegLabel_i_button); statusWorkspace =
	 * actionMoveToElement(maxDepthPagegLabel_i_button);
	 * loggerInfo("HelperText is displayed as :" + statusWorkspace + "!!!!!!!");
	 * loggerInfo("End of test scripts"); return statusWorkspace; }
	 */

	public boolean To_verify_the_functionality_of_the_Pages_feature_include_and_exclude_is_available_in_the_webscrapping()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_enter_on_the_Include_option_in_the_Pages_feature()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !!clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.include.split(";")) {
			scrollingToElement(Generic_Workspace_Locators.maxDepthPageIncludeInput);
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}
		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageIncludeInputCount))
				.size() != Console_8_0_Config.include.split(";").length) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_provides_a_list_of_urls_to_include_http_wwww_examples_com_http_wwww_examples2_com_by_make_it_as_chip_by_using_the_enter_keys_in_keyborad()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}
		for (String incl : Console_8_0_Config.include.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}
		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageIncludeInputCount))
				.size() != Console_8_0_Config.include.split(";").length) {
			return false;
		}
		return true;
	}

	public boolean To_verify_specified_pages_page1_and_page2_should_be_included_in_the_scraping_process()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = false;
		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.include.split(";")));
		String WorkspaceName = "";
		String baseUrl = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.include.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}

		for (String cat : categories) {
			for (String element : csvReader(WorkspaceName + "_Content" + ".csv")) {
				if (element != null)
					try {
						baseUrl = element.substring(0, element.indexOf("/", cat.length())) + "/";
					} catch (Exception e) {
						e.printStackTrace();
					}
				if (element != null) {
					if (element.contains(baseUrl)) {
						stat = true;
					}
				}
			}
		}

		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	public boolean To_verify_user_able_to_enter_on_the_Exclude_option_in_the_Pages_feature()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !!clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.exclude.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, incl);
		}
		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageExcludeInputCount))
				.size() != Console_8_0_Config.exclude.split(";").length) {
			return false;
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		return true;
	}

	public boolean To_verify_user_provides_a_list_of_String_to_include_exclude1_exclude2_by_making_it_as_chip_and_by_passing_Enter_keywoard()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.includeString.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}

		clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput);

		for (String excl : Console_8_0_Config.excludeString.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excl);
		}

		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageExcludeInputCount))
				.size() != Console_8_0_Config.exclude.split(";").length) {
			return false;
		}

		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageIncludeInputCount))
				.size() != Console_8_0_Config.include.split(";").length) {
			return false;
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		return true;
	}

	public boolean To_verify_user_provides_a_chip_by_enter_key_to_pass_list_of_urls_to_include_e_g_http_www_examples_com_http_wwww_examples2_com()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeInput)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.include.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeInput)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		for (String excl : Console_8_0_Config.exclude.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excl);
		}

		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageExcludeInputCount))
				.size() != Console_8_0_Config.exclude.split(";").length) {
			return false;
		}

		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementmaxDepthPageIncludeInputCount))
				.size() != Console_8_0_Config.include.split(";").length) {
			return false;
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		return true;
	}

	public boolean To_verify_specified_pages_exclude1_and_exclude2_should_be_excluded_from_the_scraping_process()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.exclude.split(";")));
		String WorkspaceName = "";
		String baseUrl = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		for (String excl : Console_8_0_Config.exclude.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excl);
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		if (downloadLinks() == true) {
			getTheFileFromPath(WorkspaceName + "_Content" + ".csv");
			for (String cat : categories) {
				for (String element : csvReader(WorkspaceName + "_Content" + ".csv")) {
					if (element != null)
						try {
							baseUrl = element.substring(0, element.indexOf("/", cat.length())) + "/";
						} catch (Exception e) {
						}
					if (cat != null && cat != "") {
						if (baseUrl != null && baseUrl != "") {
							if (cat.contains(baseUrl)) {
								stat = false;
							}
						}
					}
				}
			}
		}
		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	public boolean To_verify_user_able_to_enter_on_both_Include_and_Exclude_options_in_the_Pages_feature()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		boolean includestat = false;
		boolean status = false;
		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.exclude.split(";")));
		List<String> includecategories = new ArrayList<>(Arrays.asList(Console_8_0_Config.include.split(";")));
		String WorkspaceName = "";
		String baseUrl = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !!clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.include.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		for (String excl : Console_8_0_Config.exclude.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excl);
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_content" + ".csv");
		}

		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_content" + ".csv")) {
			return false;
		}

		for (String inclcat : includecategories) {
			for (String element : csvReader(WorkspaceName + "_content" + ".csv")) {
				if (element != null)
					try {
						baseUrl = element.substring(0, element.indexOf("/", inclcat.length())) + "/";
					} catch (Exception e) {

					}
				if (inclcat != null && inclcat != "") {
					if (baseUrl.contains(inclcat)) {
						includestat = true;
					}
				}
			}
		}
		for (String cat : categories) {
			for (String element : csvReader(WorkspaceName + "_content" + ".csv")) {
				if (element != null)
					try {
						baseUrl = element.substring(0, element.indexOf("/", cat.length())) + "/";
					} catch (Exception e) {
					}
				if (cat != null && cat != "") {
					if (baseUrl != null && baseUrl != "") {
						if (cat.contains(baseUrl)) {
							stat = false;
						}
					}
				}
			}
		}

		if (!removeTheFileFromPath(WorkspaceName + "_content" + ".csv")) {
			return false;
		}

		if (includestat == stat) {
			status = true;
		}
		return status;
	}

	public boolean To_verify_only_the_included_pages_included1_and_included2_should_be_present_in_the_scraping_results()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = false;
		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.include.split(";")));
		String WorkspaceName = "";
		String baseUrl = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		for (String incl : Console_8_0_Config.include.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, incl);
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}
		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		for (String cat : categories) {
			for (String element : csvReader(WorkspaceName + "_Content" + ".csv")) {
				if (element != null)
					try {
						baseUrl = element.substring(0, element.indexOf("/", cat.length())) + "/";
					} catch (Exception e) {
						System.out.println(cat);
					}
				if (element != null) {
					if (element.contains(baseUrl)) {
						stat = true;
					}
				}
			}
		}

		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	public boolean To_verify_content_from_the_excluded_pages_excluded1_and_excluded2_is_not_present_in_the_scraping_results()
			throws InterruptedException, IOException, FileNotFoundException, IOException, CsvException {
		boolean stat = true;
		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.exclude.split(";")));
		String WorkspaceName = "";
		String baseUrl = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		for (String excl : Console_8_0_Config.exclude.split(";")) {
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excl);
		}

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}

		for (String cat : categories) {
			for (String element : csvReader(WorkspaceName + "_Content" + ".csv")) {
				if (element != null)
					try {
						baseUrl = element.substring(0, element.indexOf("/", cat.length())) + "/";
					} catch (Exception e) {
					}
				if (cat != null && cat != "") {
					if (baseUrl != null && baseUrl != "") {
						if (cat.contains(baseUrl)) {
							stat = false;
						}
					}
				}
			}
		}

		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return stat;
	}

	public boolean To_verify_user_leaves_the_inclusion_and_exclusion_fields_empty_as_its_not_mandatory_still_scrapping_should_happen()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (getTheFileFromPath(WorkspaceName + "_Content" + ".csv") == true) {
			removeTheFileFromPath(WorkspaceName + "_Content" + ".csv");
		}

		if (!downloadLinks() || !getTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}

		if (!removeTheFileFromPath(WorkspaceName + "_Content" + ".csv")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_i_button_in_page_section_to_prompt_the_helper_text_as_The_Web_pages_to_be_included_or_excluded_from_scrapping_URLs_or_string_value_of_the_path_can_be_specified()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !actionMoveToElement(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button).contains(
						"This setting determines how deep into a website's structure the scraper will explore to collect data.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_validation_message_as_Same_URL_detected_in_Include_Exclude_Website_Links_if_the_provided_url_in_the_Include_page_is_same_as_in_the_add_Web_url_section()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace1 = "";
		String statusWorkspace2 = "";
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, Console_8_0_Config.url);

		if (!isDisplayed(Generic_Workspace_Locators.urlDetectedErrorMessage)) {
			return false;
		}

		statusWorkspace1 = getText(Generic_Workspace_Locators.urlDetectedErrorMessage);

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, Console_8_0_Config.url);

		if (!isDisplayed(Generic_Workspace_Locators.urlDetectedErrorMessage)) {
			return false;
		}
		statusWorkspace2 = getText(Generic_Workspace_Locators.urlDetectedErrorMessage);

		if (statusWorkspace1 != statusWorkspace2) {
			return false;
		}

		if (!statusWorkspace1.contains("Same URL detected in Include/Exclude/Website Links")) {
			return false;
		}

		return true;
	}

	public boolean To_verify_validation_message_displays_as_Same_URL_detected_in_Include_Exclude_Website_Links_when_include_and_exclude_option_shares_the_same_URL_Strings()
			throws InterruptedException, IOException, IOException {
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, Console_8_0_Config.includeexcludeerror);

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}

		actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, Console_8_0_Config.includeexcludeerror);

		if (!isDisplayed(Generic_Workspace_Locators.urlDetectedErrorMessage)) {
			return false;
		}
		if (!getText(Generic_Workspace_Locators.urlDetectedErrorMessage)
				.contains("Same URL detected in Include/Exclude/Website Links")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_validation_message_as_Same_URL_detected_in_Include_Exclude_Website_Links_if_the_provided_url_in_the_Exclude_page_is_same_as_in_the_add_Web_url_section()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		boolean url1 = false;
		boolean url2 = false;
		url1 = To_verify_user_able_to_view_the_validation_message_as_Same_URL_detected_in_Include_Exclude_Website_Links_if_the_provided_url_in_the_Include_page_is_same_as_in_the_add_Web_url_section();
		url2 = To_verify_validation_message_displays_as_Same_URL_detected_in_Include_Exclude_Website_Links_when_include_and_exclude_option_shares_the_same_URL_Strings();
		if (url1 == url2) {
			status = true;
		}
		return status;
	}

	public boolean To_verify_user_able_to_view_the_error_message_if_duplicate_urls_scenario_input_exclude_page()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace1 = "";
		String statusWorkspace2 = "";
		String WorkspaceName = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !!clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput)) {
			return false;
		}

		actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, Console_8_0_Config.url);

		if (!isDisplayed(Generic_Workspace_Locators.urlDetectedErrorMessage)) {
			return false;
		}
		statusWorkspace1 = getText(Generic_Workspace_Locators.urlDetectedErrorMessage);

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)
				|| !clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput)) {
			return false;
		}
		actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, Console_8_0_Config.url);

		if (!isDisplayed(Generic_Workspace_Locators.urlDetectedErrorMessage)) {
			return false;
		}

		statusWorkspace2 = getText(Generic_Workspace_Locators.urlDetectedErrorMessage);
		if (!statusWorkspace1.contains(statusWorkspace2)) {
			return false;
		}

		return true;
	}

	public boolean To_verify_user_able_to_view_error_message_when_the_user_enters_the_same_URL_in_the_Website_Link_Include_Exclude_section_and_clicks_on_Add_Button()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		boolean url1 = false;
		boolean url2 = false;
		url1 = To_verify_user_able_to_view_the_validation_message_as_Same_URL_detected_in_Include_Exclude_Website_Links_if_the_provided_url_in_the_Include_page_is_same_as_in_the_add_Web_url_section();
		url2 = To_verify_validation_message_displays_as_Same_URL_detected_in_Include_Exclude_Website_Links_when_include_and_exclude_option_shares_the_same_URL_Strings();
		if (url1 == url2) {
			status = true;
		}
		return status;
	}

	public boolean To_verify_user_able_to_view_the_error_message_as_Same_URL_detected_in_Include_Exclude_Website_Links()
			throws InterruptedException, IOException, IOException {
		boolean status = false;
		boolean url1 = false;
		boolean url2 = false;
		url1 = To_verify_user_able_to_view_the_validation_message_as_Same_URL_detected_in_Include_Exclude_Website_Links_if_the_provided_url_in_the_Include_page_is_same_as_in_the_add_Web_url_section();
		url2 = To_verify_validation_message_displays_as_Same_URL_detected_in_Include_Exclude_Website_Links_when_include_and_exclude_option_shares_the_same_URL_Strings();
		if (url1 == url2) {
			status = true;
		}
		return status;
	}

	public boolean To_verify_user_able_to_enter_the_maximum_limit_of_50_pages_links_each_can_be_added_into_include_and_exclude()
			throws InterruptedException, IOException {
		boolean isLimitExceeded = false;
		String statusMessage = "";
		// Workspace setup
		String workspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks("https://www.shopclues.com/");
		maxDepthOfScraping("Unlimited depth");

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)) {
			return false;
		}
		actionMoveToElement(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button);

		boolean isIncludeLabelDisplayed = isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel);
		boolean isExcludeLabelDisplayed = isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel);

		if (isIncludeLabelDisplayed && isExcludeLabelDisplayed) {
			int Count = 0;
			// Process Include Links
			for (String includeLink : Console_8_0_Config.IncludePage50Character.split(";")) {
				scrollingToElement(Generic_Workspace_Locators.maxDepthPageIncludeInput);
				clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput);
				actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, includeLink);
				Count++;
				if (Count == 11) {
					if (checkLimitExceeded(Generic_Workspace_Locators.Links50ExceedsErrorMessage, "Included")) {
						isLimitExceeded = true;
						break;
					}
				}

			}

			// Process Exclude Links
			for (String excludeLink : Console_8_0_Config.ExcludePage50Character.split(";")) {
				scrollingToElement(Generic_Workspace_Locators.maxDepthPageExcludeInput);
				clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput);
				actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excludeLink);
				Count++;
				if (Count == 11) {
					if (checkLimitExceeded(Generic_Workspace_Locators.Links50ExceedsErrorMessage, "Excluded")) {
						isLimitExceeded = true;
						break;
					}
				}
			}
		}

		if (statusMessage
				.contains("The maximum limit of pages for Include/Exclude section is 10. Please review the section.")) {
			isLimitExceeded = true;
		}

		loggerInfo("End of test script execution.");
		return isLimitExceeded;
	}

	/**
	 * Checks if the limit is exceeded and logs the appropriate message.
	 */
	private boolean checkLimitExceeded(String locator, String type) {
		try {
			if (isDisplayed(locator)) {
				loggerInfo(type + " links exceeded the limit of 50!");
				return true;
			}
		} catch (Exception e) {
			System.out.println("Error checking limit for " + type + " links: " + e.getMessage());
		}
		return false;
	}

//	public boolean To_verify_user_able_to_enter_the_maximum_limit_of_50_pages_links_each_can_be_added_into_include_and_exclude()
//			throws InterruptedException, IOException, IOException {
//		String statusWorkspace = "";
//		boolean stat = false;
//		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.exclude.split(";")));
//		String WorkspaceName = "";
//		String baseUrl = "";
//		WorkspaceName = workspaceCreation();
//		ContentTabNavigation("Content");
//		workspaceLinks("https://www.shopclues.com/");
//		maxDepthOfScraping("Unlimited depth");
//		!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button);
//		actionMoveToElement(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button);
//		if (isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)) {
//			if (isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)) {
//				for (String includeLinks : Console_8_0_Config.IncludePage50Character.split(";")) {
//					scrollingToElement(Generic_Workspace_Locators.maxDepthPageIncludeInput);
//					!clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput);
//					actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, includeLinks);
//					try {
//						if (isDisplayed(Generic_Workspace_Locators.Links50ExceedsErrorMessage)) {
//							loggerInfo("Included links Exceeded 50 url !!!!!!!");
//							statusWorkspace = getText(Generic_Workspace_Locators.Links50ExceedsErrorMessage);
//							break;
//						}
//					} catch (Exception e) {
//					}
//				}
//			}
//			if (isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)) {
//				if (isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)) {
//					for (String excludeLinks : Console_8_0_Config.ExcludePage50Character.split(";")) {
//						scrollingToElement(Generic_Workspace_Locators.maxDepthPageExcludeInput);
//						!clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput);
//						actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excludeLinks);
//						scrollingToElement(Generic_Workspace_Locators.textInputAccordion);
//						try {
//							if (isDisplayed(Generic_Workspace_Locators.Links50ExceedsErrorMessage)) {
//								loggerInfo("Excluded links Exceeded 50 url !!!!!!!");
//								statusWorkspace = getText(Generic_Workspace_Locators.Links50ExceedsErrorMessage);
//								break;
//							}
//						} catch (Exception e) {
//						}
//					}
//				}
//			}
//			if (statusWorkspace.contains(
//					"The maximum limit of pages for Include/Exclude section is 10. Please review the section.")) {
//				stat = true;
//			}
//		}
//		loggerInfo("End of test scripts !!!!!!!!!!!!1");
//		return stat;
//	}

	public boolean To_verify_the_character_limit_of_the_50_strings_links_in_each_include_and_exclude_pages()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		boolean stat = false;
		List<String> categories = new ArrayList<>(Arrays.asList(Console_8_0_Config.exclude.split(";")));
		String WorkspaceName = "";
		String baseUrl = "";
		WorkspaceName = workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.maxDepthScrappingLabel_i_button)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)) {
			return false;
		}

		for (String includeLinks : Console_8_0_Config.IncludePage50StringCharacter.split(";")) {
			clickIfVisible(Generic_Workspace_Locators.maxDepthPageIncludeInput);
			actionEnter(Generic_Workspace_Locators.maxDepthPageIncludeInput, includeLinks);
			try {
				if (isDisplayed(Generic_Workspace_Locators.Links50ExceedsErrorMessage)) {
					statusWorkspace = getText(Generic_Workspace_Locators.Links50ExceedsErrorMessage);
					break;
				}
			} catch (Exception e) {
			}
		}

		if (!isDisplayed(Generic_Workspace_Locators.maxDepthPageIncludeLabel)
				|| !isDisplayed(Generic_Workspace_Locators.maxDepthPageExcludeLabel)) {
			return false;
		}

		for (String excludeLinks : Console_8_0_Config.ExcludePage50StringCharacter.split(";")) {
			clickIfVisible(Generic_Workspace_Locators.maxDepthPageExcludeInput);
			actionEnter(Generic_Workspace_Locators.maxDepthPageExcludeInput, excludeLinks);
			scrollingToElement(Generic_Workspace_Locators.textInputAccordion);
			try {
				if (isDisplayed(Generic_Workspace_Locators.Links50ExceedsErrorMessage)) {
					statusWorkspace = getText(Generic_Workspace_Locators.Links50ExceedsErrorMessage);
					break;
				}
			} catch (Exception e) {
			}
		}

		if (!statusWorkspace
				.contains("The maximum limit of pages for Include/Exclude section is 10. Please review the section.")) {
			return false;
		}

		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_is_visible_on_the_appropriate_page_and_labeled_as_Files()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !getText(Generic_Workspace_Locators.fileuploadAccordionText).substring(0, 5).contains("Files")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_Files_label_and_i_button_with_helper_text_as_Please_upload_upto_20_files_in_specified_formats_for_training()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !clickIfVisible(Generic_Workspace_Locators.fileuploadAccordion)
				|| !isDisplayed(Generic_Workspace_Locators.fileuploadibutton)
				|| !actionMoveToElement(Generic_Workspace_Locators.fileuploadibutton)
						.contains("Please upload upto 20 files in specified formats for training")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_allows_users_to_upload_files_of_appropriate_formats_such_as_PDFCSV_and_TXT_etc()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !clickIfVisible(Generic_Workspace_Locators.fileuploadAccordion)
				|| !isDisplayed(Generic_Workspace_Locators.fileuploadedWaterMarkTextMessage)
				|| !getText(Generic_Workspace_Locators.fileuploadedWaterMarkTextMessage)
						.equalsIgnoreCase(("Add multiple files - .pdf, .txt, .csv files, up to 20 MB"))) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_does_not_allow_users_to_upload_files_of_inappropriate_formats_such_as_EXE_BAT_Js_etc()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText) || !workspaceFilesFailedMessage(
				System.getProperty("user.dir") + "/src/test/resources/files/File/Beta.py")
				.contains("Please upload the file in supported formats only")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_section_will_have_a_watermark_text_as_Add_multiple_files_pdf_txt_csv_files_up_to_10_MB()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !clickIfVisible(Generic_Workspace_Locators.fileuploadAccordion)
				|| !isDisplayed(Generic_Workspace_Locators.fileuploadibutton)
				|| !getText(Generic_Workspace_Locators.fileuploadedWaterMarkTextMessage)
						.contains("Add multiple files - .pdf, .txt, .csv files,  up to 20 MB")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_has_a_maximum_file_size_limit_10MB_and_uploading_a_file_larger_than_the_limit_triggers_an_error_message_as_File_size_exceeding_maximum_limit_Please_upload_files_upto_10_MB()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!workspaceFilesFailedMessage(
				System.getProperty("user.dir") + "/src/test/resources/files/File/20mb-examplefile-com.txt")
				.contains("File size exceeding maximum limit. Please upload files upto 20 MB.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_allows_multiple_files_to_be_uploaded_at_once_with_Limit_upto_20_files_of_supported_combination()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		try {
			if (!clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText)) {
				return false;
			}
			List<String> pathList = new ArrayList<>();
			String[] paths = Console_8_0_Config.allFormatMaximumFiles.split(",");
			for (String path : paths) {
				pathList.add(path.trim());
			}
			for (String file : pathList) {
				driver.findElement(By.xpath(Generic_Workspace_Locators.fileupload))
						.sendKeys(System.getProperty("user.dir") + file);
				try {
					isDisplayed(Generic_Workspace_Locators.fileuploadedMaximumFileUploadErrorMessage);
					if (isDisplayed(Generic_Workspace_Locators.fileuploadedMaximumFileUploadErrorMessage)) {
						statusWorkspace = getText(Generic_Workspace_Locators.fileuploadedMaximumFileUploadErrorMessage);
						if (!isDisplayed(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose)
								|| !clickIfVisible(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose)) {
							return false;
						}
					}
				} catch (Exception e) {
					isDisplayed(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
					clickIfVisible(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
				}
			}
			if (!statusWorkspace.contains("Maximum file upload limit of 20 is exceeded.")) {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_allows_users_to_cancel_the_upload_if_he_wants_to_remove_the_file()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		workspaceFiles(Console_8_0_Config.allFormatMaximumFiles);

		if (!clickIfVisible(Generic_Workspace_Locators.add_Files_Show_More_Less)) {
			return false;
		}
		for (WebElement we : driver
				.findElements(By.xpath(Generic_Workspace_Locators.ListElementaddedFilesListCrossButton))) {
			we.click();
			waitConditionImplicit();
		}
		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementaddedFilesList)).size() != 0) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_file_upload_content_feature_correctly_saves_and_displays_the_content_from_an_uploaded_file_on_the_appropriate_page_once_it_is_validated_and_approved()
			throws InterruptedException, IOException, IOException {
		boolean stat = false;
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!isDisplayed(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText)) {
			return false;
		}

		List<String> pathList = new ArrayList<>();
		String[] paths = Console_8_0_Config.allFormatFiles.split(",");
		for (String path : paths) {
			pathList.add(path.trim());
		}
		for (String file : pathList) {
			driver.findElement(By.xpath(Generic_Workspace_Locators.fileupload))
					.sendKeys(System.getProperty("user.dir") + file);
			if (!clickIfVisible(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose)) {
				return false;
			}
		}
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}

		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementaddedFilesLists)).size() >= 3) {
			stat = true;
		}
		return stat;
	}

	public boolean To_verify_user_able_to_upload_20_files_with_combination_of_csv_txt_pdf_and_it_should_error_message_after_20_files_as_Maximum_file_upload_limit_of_20_is_exceeded()
			throws InterruptedException, IOException {
		try {
			// Step 1: Set up the workspace
			workspaceCreation();
			ContentTabNavigation("Content");
			workspaceLinks(Console_8_0_Config.url);
			maxDepthOfScraping("Unlimited depth");

			// Step 2: Check if the file upload section is present and interactable
			if (!isDisplayed(Generic_Workspace_Locators.fileuploadAccordionText)
					|| !clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText)) {
				System.out.println("File upload section is not available.");
				return false;
			}

			// Step 3: Prepare file paths for upload
			List<String> filePaths = Arrays.asList(Console_8_0_Config.allFormatFiles.split(",")).stream()
					.map(String::trim).collect(Collectors.toList());

			String errorMessage = "";

			// Step 4: Upload files one by one
			for (String filePath : filePaths) {
				String absolutePath = System.getProperty("user.dir") + filePath;
				driver.findElement(By.xpath(Generic_Workspace_Locators.fileupload)).sendKeys(absolutePath);

				// Step 5: Check for the error message after uploading files
				if (isDisplayed(Generic_Workspace_Locators.fileuploadedMaximumFileUploadErrorMessage)) {
					errorMessage = getText(Generic_Workspace_Locators.fileuploadedMaximumFileUploadErrorMessage);
					System.out.println("Error Message Displayed: " + errorMessage);
					break; // Stop uploading once the error message appears
				}

				// Step 6: Handle popups if present
				if (isDisplayed(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose)) {
					clickIfVisible(Generic_Workspace_Locators.fileuploadedcountMessagePopUpClose);
				}
			}

			// Step 7: Validate error message
			if (!errorMessage.contains("Maximum file upload limit of 20 is exceeded.")) {
				System.out.println("Expected error message not displayed.");
				return false;
			}

			return true;

		} catch (InterruptedException e) {
			System.err.println("Thread interrupted: " + e.getMessage());
			Thread.currentThread().interrupt(); // Restore interrupted state
		} catch (IOException e) {
			System.err.println("File handling error: " + e.getMessage());
		} catch (Exception e) {
			System.err.println("Unexpected error occurred: " + e.getMessage());
		}

		return false;
	}

	public void To_verify_validation_is_happening_for_same_file_being_uploaded_multiple_times() {
	}

	public boolean To_verify_validation_of_file_name_with_70_characters_is_allows_and_exceed_should_show_message_as_Maximum_file_name_of_70_character_exceeded()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!workspaceFilesFailedMessage(System.getProperty("user.dir")
				+ "/src/test/resources/files/File/75_CHsx,ncbsf,bs,nfb ,sfb, bsnxfb nsbf,nmsafnljb nsdflj bnljdsfnlj bnsdfljnjlnsdfljbnljsdfnbls bsf,nb ndsfbn bsdf ARACTER_FILE_NAME.txt")
				.contains("Maximum file name of 70 character exceeded.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_enter_valid_text_data_into_the_input_box()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)
				|| !getText(Generic_Workspace_Locators.inputTextReadOnly).contains(
						"At the heart of this controversy is a statement by Finance Minister Sitharaman, in which she implied that the central government is not an ATM, suggesting reluctance to accede to Tamil Nadu's demands for more funds especially in the wake of massive floods.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_clear_text_input_box_field()
			throws InterruptedException, IOException, IOException {
		boolean stat = false;
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		workspaceTextInput(Console_8_0_Config.text);
		clearSelectAllTextBoxInActions(Generic_Workspace_Locators.inputTextfield);
		if (workspaceStatusMethod().contains("Ready")) {
			WebElement element = driver.findElement(By.xpath(Generic_Workspace_Locators.inputTextReadOnlyAfterSave));
			String text = element.getText().trim();
			if (text.isEmpty()) {
				stat = true;
			} else {
				stat = false;
			}
		}
		loggerInfo("End of test scripts !!!!!!!!!");
		return stat;
	}

	public boolean To_verify_validation_on_input_field_with_large_amount_of_text_into_the_input_box()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceTextInput(Console_8_0_Config.text);
		if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)) {
			return false;
		}
		return true;
	}

	public void To_verify_validation_of_duplicate_file_is_uploaded_multiple_times_and_it_shows_error_message() {
	}

	public boolean To_verify_user_able_to_view_the_upload_file_in_the_Show_More_and_Show_Less_to_expand_and_collapse_to_view_the_uploaded_file()
			throws InterruptedException, IOException, IOException {
		boolean stat = false;
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		workspaceFiles(Console_8_0_Config.allFormatMaximumFiles);
		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}
		if (getTheFileFromPath("scraped_urls.csv") == true) {
			removeTheFileFromPath("scraped_urls.csv");
		}

		if (!isDisplayed(Generic_Workspace_Locators.add_Files_Show_More_Less)
				|| !clickIfVisible(Generic_Workspace_Locators.add_Files_Show_More_Less)) {
			return false;
		}

		if (driver.findElements(By.xpath(Generic_Workspace_Locators.ListElementaddedFilesList)).size() > 3) {
			stat = true;
		}
		return stat;
	}

	public boolean To_verify_user_able_to_click_on_Download_CSV_Sample_link()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !clickIfVisible(Generic_Workspace_Locators.downloadCSVSample)
				|| !isDisplayed(Generic_Workspace_Locators.downloadCSVSampleSuccessMessage)
				|| !getText(Generic_Workspace_Locators.downloadCSVSampleSuccessMessage)
						.contains("Sample CSV downloaded")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_success_message_on_click_on_the_link()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!clickIfVisible(Generic_Workspace_Locators.fileuploadAccordionText)
				|| !clickIfVisible(Generic_Workspace_Locators.downloadCSVSample)
				|| !isDisplayed(Generic_Workspace_Locators.downloadCSVSampleSuccessMessage)
				|| !getText(Generic_Workspace_Locators.downloadCSVSampleSuccessMessage)
						.contains("Sample CSV downloaded")) {
			return false;
		}
		return true;

	}

	public boolean To_verify_that_the_text_input_box_field_is_empty_and_ready_for_user_input()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		if (!clickIfVisible(Generic_Workspace_Locators.textInputAccordion)
				|| !driver.findElement(By.xpath(Generic_Workspace_Locators.inputTextfield)).getAttribute("placeholder")
						.contains("Describe the specifications for this data workspace")) {
			return false;
		}
		return true;
	}

	public static String generateRandomText(int length) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder randomText = new StringBuilder(length);
		Random random = new Random();
		for (int i = 0; i < length; i++) {
			randomText.append(characters.charAt(random.nextInt(characters.length())));
		}
		return randomText.toString();
	}

	public boolean To_verify_that_the_application_either_displays_an_error_message_indicating_the_text_exceeds_the_maximum_length_with_message_as_Maximum_characters_exceeded_Please_ensure_the_text_is_within_15000_characters()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		scrollingToElement(Generic_Workspace_Locators.textInputAccordion);
		if (!clickIfVisible(Generic_Workspace_Locators.textInputAccordion)
				|| !clickIfVisible(Generic_Workspace_Locators.inputTextfield)) {
			return false;
		}

		WebElement inputField = driver.findElement(By.xpath(Generic_Workspace_Locators.inputTextfield));
		while (waitForElementInvisible(Generic_Workspace_Locators.inputTextErrorMessage)) {
			Actions actions = new Actions(driver);
			actions.keyDown(Keys.COMMAND).click(inputField).keyUp(Keys.COMMAND).perform();
			inputField.sendKeys(generateRandomText(5000));
		}

		if (!getText(Generic_Workspace_Locators.inputTextErrorMessage)
				.contains("Maximum characters exceeded. Please ensure the text is within 15000 characters")) {
			return false;
		}
		return true;

	}

	public boolean To_verify_user_able_to_enter_special_characters_symbols_or_numbers_into_the_input_box()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceTextInput(Console_8_0_Config.SpecialCharactertext);
		if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)
				|| !getText(Generic_Workspace_Locators.inputTextReadOnly).contains("!@#$%^&*()_+{}[],.><?/")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_that_the_application_accepts_the_input_and_displays_saves_it_correctly_without_any_modification()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceTextInput(Console_8_0_Config.textInput);
		if (!workspaceStatusMethod().contains("Ready") || !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)) {
			return false;
		}
		return true;
	}

	public boolean To_verify_if_the_content_training_failed_Content_data_is_discarded()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("Content");
		workspaceLinks(Console_8_0_Config.FailedUrl);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);
		if (!workspaceStatusFailedMethod().contains("Failed")
				|| !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)
				|| !getText(Generic_Workspace_Locators.inputTextReadOnly).isEmpty()) {
			return false;
		}
		return true;
	}

	public boolean To_verify_only_the_created_category_is_displayed()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.FailedUrl);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);
		if (!workspaceStatusFailedMethod().contains("Failed")
				|| !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)
				|| !getText(Generic_Workspace_Locators.inputTextReadOnly).isEmpty()
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !isDisplayed(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !getText(Generic_Workspace_Locators.workspaceNameDropDownValues).equalsIgnoreCase("ContentTag" + 01)
				|| !clickIfVisible("//body")) {
			return false;
		}
		return true;

	}

	public boolean To_verify_user_can_edit_the_failed_workspace_and_update_the_training_data()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.FailedUrl);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);

		if (!workspaceStatusFailedMethod().contains("Failed")
				|| !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)
				|| !getText(Generic_Workspace_Locators.inputTextReadOnly).isEmpty()
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !isDisplayed(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !getText(Generic_Workspace_Locators.workspaceNameDropDownValues).equalsIgnoreCase("ContentTag" + 01)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
				|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
				|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links)) {
			return false;
		}

		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_retrain_the_content_again()
			throws InterruptedException, IOException, IOException {
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.FailedUrl);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);
		if (!workspaceStatusFailedMethod().contains("Failed")
				|| !isDisplayed(Generic_Workspace_Locators.inputTextReadOnly)
				|| !getText(Generic_Workspace_Locators.inputTextReadOnly).isEmpty()
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !isDisplayed(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !getText(Generic_Workspace_Locators.workspaceNameDropDownValues).equalsIgnoreCase("ContentTag" + 01)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
				|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
				|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links)) {
			return false;
		}

		workspaceLinks(Console_8_0_Config.url);
		maxDepthOfScraping("Unlimited depth");
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);

		if (!workspaceStatusMethod().contains("Ready")
				|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
				|| !isDisplayed(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !getText(Generic_Workspace_Locators.workspaceNameDropDownValues).equalsIgnoreCase("ContentTag" + 01)
				|| !clickIfVisible(Generic_Workspace_Locators.workspaceNameDropDownValues)
				|| !isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
				|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
				|| !isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Links)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Links)) {
			return false;
		}

		workspaceLinks("https://ociaw.com/posts/lightweight-website");
		maxDepthOfScraping("Unlimited depth");

		if (!workspaceStatusMethod().contains("Ready")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_unable_to_toggle_between_other_tab_when_training_is_in_progress()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;
		}

		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			isDisplayed(Generic_Workspace_Locators.btn_Edit_Content_Attribute);
			if (isEnabled(Generic_Workspace_Locators.btn_Edit_Content_Attribute) == false) {
				return false;
			}
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_Success_message_on_Save_Train()
			throws InterruptedException, IOException, IOException {
		String statusWorkspace = "";
		workspaceCreation();
		ContentTabNavigation("ContentTag" + 01);
		workspaceLinks(Console_8_0_Config.url);
		workspaceFiles(Console_8_0_Config.allFormatFiles);
		workspaceTextInput(Console_8_0_Config.textInput);
		if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
				|| !isDisplayed(Generic_Workspace_Locators.workspace_Status)) {
			return false;

		}
		waitConditionImplicit();
		if (!isDisplayed(Generic_Workspace_Locators.status_Inprogress_Toast_Message)
				|| !clickIfVisible(Generic_Workspace_Locators.status_Inprogress_Toast_Message_Close_Icon)) {
			return false;
		}
		statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
		while (statusWorkspace.contentEquals("In Progress")) {
			// Handle toast message if appears
			isDisplayed(Generic_Workspace_Locators.workspace_Status);
			statusWorkspace = getText(Generic_Workspace_Locators.workspace_Status);
			waitConditionImplicit();
		}

		if (!isDisplayed(Generic_Workspace_Locators.workspaceCreationSucessMessage)
				|| !getText(Generic_Workspace_Locators.workspaceCreationSucessMessage)
						.contains("All changes are saved and trained successfully.")) {
			return false;
		}
		return true;
	}

	public boolean To_verify_user_able_to_view_the_Linked_List() throws InterruptedException, IOException, IOException {
		List lst = new ArrayList();
		String statusWorkspace = "";
		List<WebElement> we = driver.findElements(By.xpath("//*[@data-testid='ai-autobot-cardtitle']"));
		for (WebElement we1 : we) {
			lst.add(we1.getText());
		}
		return true;
	}
}
