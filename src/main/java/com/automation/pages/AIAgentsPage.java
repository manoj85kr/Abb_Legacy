package com.automation.pages;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.config.ConfigManager;
import com.automation.locators.AIAgentic_Locators;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Training_Audit_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.GlobalValues;
import com.automation.utils.PropertyManager;
import com.aventstack.extentreports.ExtentTest;

public class AIAgentsPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();
	String globalWorkspaceName = "";

	public AIAgentsPage(WebDriver driver) {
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

	public String generic_Workspace_Creation_Name_Return() throws InterruptedException, IOException {
		String WorkspaceName = "";
		try {
			loggerInfo("Starting category creation and content addition test...");

			WorkspaceName = workspaceCreation();
			ContentTabNavigation("GupShup");
			workspaceLinks(Console_8_0_Config.url);
			loggerInfo("Workspace links added successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
			}

			ContentTabNavigationEditContent("Files");
			workspaceFiles(Console_8_0_Config.allFormatFiles);
			loggerInfo("Files uploaded successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
			}

			ContentTabNavigationEditContent("TextInput");
			workspaceTextInput(Console_8_0_Config.text);
			loggerInfo("Text input added successfully.");

			if (!workspaceStatusMethod().contains("Ready")) {
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return WorkspaceName;
	}

	public boolean generic_Workspace_Creation() throws InterruptedException, IOException {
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
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean commerce_Workspace_Creation() throws InterruptedException, IOException {
		try {
			loggerInfo("Starting category creation and content addition test...");

			workspaceCommerceCreation();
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
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean Verify_New_Tab_AI_Agent_in_Newly_Created_Workspaces() throws InterruptedException, IOException {
		globalWorkspaceName = generic_Workspace_Creation_Name_Return();
		try {
			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
							.contains("Build your first AI Agent")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
							"Easily build and deploy no-code conversational AI agents using natural language.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field, "Au")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Minimum_Character_Limit_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field, "Aut")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Minimum_Character_Limit_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Automotive Services Automotive Services Automotive Services ")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Limit_Exceed_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Automotive Services Automotive Services Automotive")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Limit_Exceed_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Automotive Services Automotive Services Autom&(*&")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Special_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Automotive Services Automotive Services Autom    ")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Special_Character_Error_Message)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Required_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Clara")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Field_Character_Required_Error_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Empathetic and supportive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Support use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Respectful and Persuasive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Sales use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Marketing use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Generic use case"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point."))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined."))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Technical"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Generally used for Developer tools, technical documentation, or IT support. Tone: Precise, Factual, and Objective"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, "S")
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample Text")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field, " ")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
							"Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Samples Text of multiple Time Sample")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
							"Hello, this is a test. こんにちは")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field_250_Character_Error_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
					|| !actionMoveToElement(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
									"AI Agent will refer the user provided greetings message while generating the final response.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field, " ")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Empty_Error_Message)
					|| !clearTextBoxInActions(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Required_Error_Message)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
							"This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varaiantions This is to test the 1024 characters varai")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
							"🤖 Hello, Human! 🌟 Welcome! I’m your friendly bot, here to assist you with whatever you need. 🚀💡 Ask me anything, and I’ll do my best to help! ✨ Need info? I’ve got it! 🔍 Looking for answers? Let’s find them! 🎉 Just here to chat? Let’s have some fun! Type your question, and let’s get started! ⌨️😊")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Character_Limit_Exceed_Error_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
					|| !getText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
							.contains("Emoticon: Never")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
					|| !getText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
							.contains("Emoticon: Occasionally")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
					|| !getText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
							.contains("Emoticon: Frequently")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Cancel)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Cancel)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Cancel_Button)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
							.contains("Build your first AI Agent")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
							"Easily build and deploy no-code conversational AI agents using natural language.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Clara")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
							"Hello, this is a test. こんにちは")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
							"🤖 Hello, Human! 🌟 Welcome! I’m your friendly bot, here to assist you with whatever you need. 🚀💡 Ask me anything, and I’ll do my best to help! ✨ Need info? I’ve got it! 🔍 Looking for answers? Let’s find them! 🎉 Just here to chat? Let’s have some fun! Type your question, and let’s get started! ⌨️😊")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
					|| !getText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
							.contains("Emoticon: Frequently")
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
									"Sophisticated"))
					|| !getText(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
									"Sophisticated"))
							.contains("Sophisticated")
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
									"Clever And Playful"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
							"Clever And Playful")).contains("Clever And Playful")
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name, "Clara"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name,
							"Clara")).contains("Clara")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"ClaraEdited")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
							.contains("Clever and Playful")
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
							.contains("Sophisticated")
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
							.contains("Frequently")
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally")) || !escButton()

					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
					|| !getText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field)
							.contains("Hello, this is a test. こんにちは")
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Additional_Remarks_Field,
							"Hello, this is a test in Hindi")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name, "ClaraEdited"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Agent_Name,
							"ClaraEdited")).contains("ClaraEdited")
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
									"Professional And Positive"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Behaviour,
							"Professional And Positive")).contains("Professional And Positive")
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
									"Straightforward"))
					|| !getText(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Language_Style,
									"Straightforward"))
							.contains("Straightforward")
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
					|| !getText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Read_Only_Response_Style, "Emoticon"))
							.contains("Emoticon: Occasionally")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Edit_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Edit_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Clara")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Agent personality successfully updated."))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean Verify_New_Tab_AI_Agent_Skills_in_Newly_Created_Workspaces() {
		// searchWorkspace("AutoL1GPUbuCls");
		try {
			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "C")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Minimum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field,
							"cakbmanfxblanlbfnalfnblanfblanlfjnblafnblanlbnaljbnal")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Maximum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field,
							"cakbmanfxblanlbfnalfnblanf(*&^%anlbnaljbnal")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Invalid_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "       ")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Invalid_Error_Message)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !waitForElementInvisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field_Invalid_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field, "c")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Minimum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"aadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljnaadblasljn")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Maximum_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"                                         ")
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Invalid_Character_Error_Message)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field_Invalid_Character_Error_Message)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Label)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Note: The description should clearly define the task and specify the actions the agent is required to perform."))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)) {
				return false;
			}

			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Travel Assistant Agent"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Travel Assistant Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Label)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.toast_Close_Button)) {
				return false;
			}

			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down_Close_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Base_Template_Drop_Down_Close_Button)
					|| !escButton() || !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Description and base template both cannot be empty"))
					|| !clickIfVisible(AIAgentic_Locators.toast_Close_Button)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Field_Sub_text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Popup_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !clearTextBoxInActions(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)) {
				return false;
			}
			enterLargeText(driver, AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field, "   ")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Popup_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Modal_Text_Field,
							"*&(^*%$&#$^%&^*^(")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !waitForElementInvisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)) {
				return false;
			}

			if (!waitForElementInvisible(getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles, "Travel Assistant"))) {
				return false;
			}

			if (!isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !clickIfVisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant")).contains("FAQ")
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !clickIfVisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Intent_DropDown_Values, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)) {
				return false;
			}

			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant2")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isEnabled(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page_Back_Button)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes)
					|| !isDisplayed(AIAgentic_Locators.unSaved_Changes_Confirm)
					|| !clickIfVisible(AIAgentic_Locators.unSaved_Changes_Confirm)) {
				return false;
			}

			if (!isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !clickIfVisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !escButton() || !waitForElementInvisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Travel Assistant"))
					|| !waitForElementInvisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles, "Travel Assistant"))) {
				return false;
			}

			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Travel Assistant2")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"book flights and hotels, create itineraries, check weather forecasts, and explore local attractions — all in one place. Whether planning a quick weekend getaway or a long vacation, the Travel Assistant intelligently understands preferences, suggests tailored recommendations, provides real-time travel updates, and ensures a hassle-free journey from start to finish.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isEnabled(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "FAQ"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant2"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Travel Assistant2")).contains("FAQ")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean skillvalidatonWithoutIntent() {
		try {

			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			if (!isDisplayed(
					AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Add_Skill_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, "Restaurant Reservation")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
							"Planning a meal at Restaurant has never been easier. Reserve your table online in just a few clicks and guarantee a seamless dining experience. Choose the date and time that suits you best, and let us take care of the rest. We'll send you a confirmation so you can relax and anticipate a wonderful meal with us.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !waitForElementInvisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
									"Restaurant Reservation"))) {
				return false;
			}

			if (!isDisplayed(tabSelection("Settings")) || !clickIfVisible(tabSelection("Settings"))) {
				return false;
			}

			driver.findElement(By.xpath(Generic_Workspace_Locators.importExportFileUpload))
					.sendKeys(ConfigManager.getInstance().getProperty("Intent_Entities_FileToUpload_Valid"));

			if (!isDisplayed(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !clickIfVisible(Generic_Workspace_Locators.create_New_WorkSpace_Save_Train)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModal)
					|| !isDisplayed(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)
					|| !clickIfVisible(Generic_Workspace_Locators.importExportFileUploadSuccessModalContinueButton)) {
				return false;
			}

			Thread.sleep(1000);

			if (!isDisplayed(Generic_Workspace_Locators.workspace_Status)
					|| !getText(Generic_Workspace_Locators.workspace_Status).contains("Ready")) {
				return false;
			}

			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)) {
				return false;
			}
			if (!isDisplayed(
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Restaurant Reservation"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Restaurant Reservation")).contains("Order_Food")
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down_Close_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !waitForElementInvisible(
							getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
									"Restaurant Reservation"))) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean skillvalidatonWithEngagementRules() {
		try {
			if (!isDisplayed(
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Restaurant Reservation"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Select_Intent_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food"))
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Order_Food")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.containsText, "Minimum 25 characters are required"))
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"THE")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							getDynamicXPath(AIAgentic_Locators.containsText, "Minimum 25 characters are required"))
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"THEajbvkabevkhjbaksebvknm&*(^*%&$&^*(")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"), "")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"THEajbvkabevkhjbaksebvknm&*(^*%&$&^*(")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !waitForElementInvisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Restaurant Reservation")).contains("Order_Food")) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean skillvalidatonWithEngagementRulesGuardRailsWithMaximumCharacterLimit() {
		try {
			if (!isDisplayed(
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, "Restaurant Reservation"))
					|| !getText(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles,
							"Restaurant Reservation")).contains("Order_Food")
					|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page,
							"Restaurant Reservation"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"),
							"")) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "0"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"1"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "1"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"2"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "2"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"3"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "3"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field,
							"4"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Engagement_Rules_Text_Field_Modal_Text_Field, "4"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"), "")) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "0"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "1"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "1"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "2"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "2"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "3"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "3"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "4"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Guard_Rails_Text_Field_Modal_Text_Field, "4"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "0"), "")) {
				return false;
			}
			enterLargeTextwithIteration(driver,
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "0"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "1"))) {
				return false;
			}
			enterLargeTextwithIteration(driver,
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "1"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "2"))) {
				return false;
			}
			enterLargeTextwithIteration(driver,
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "2"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "3"))) {
				return false;
			}
			enterLargeTextwithIteration(driver,
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "3"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "4"))) {
				return false;
			}
			enterLargeTextwithIteration(driver,
					getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_Tab_Tools_Text_Field_Modal_Text_Field, "4"), 50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Field_Label)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Field_Sub_Text)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Header)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Clear_Prompts_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"0"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"0"))
					|| !waitForAndEnterText(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"0"), "")) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "0"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"1"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"1"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "1"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"2"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"2"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "2"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"3"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"3"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "3"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_List_Text_Box_Add_Button)
					|| !isDisplayed(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"4"))
					|| !clickIfVisible(getDynamicXPath(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field,
							"4"))) {
				return false;
			}
			enterLargeTextwithIteration(driver, getDynamicXPath(
					AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Completion_Criteria_Text_Field_Modal_Text_Field, "4"),
					50);
			if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Skill_Tab_Skill_Objective_Text_Field_Character_Limit_Exceeded_Error)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Popup_Close_Button)) {
				return false;
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

	public boolean Verify_Skill_Limits_Validations() {
		String skills = "";
		try {
			globalWorkspaceName = generic_Workspace_Creation_Name_Return();
			if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message)
							.contains("Build your first AI Agent")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text)
					|| !getText(AIAgentic_Locators.ai_Agents_Workspace_Home_Page_Message_Sub_Text).contains(
							"Easily build and deploy no-code conversational AI agents using natural language.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Workspace_Get_Started_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field)
					|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Name_Field,
							"Clara")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Behaviour_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Empathetic and supportive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Support use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Respectful and Persuasive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Sales use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Clever and Playful"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Marketing use case"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Professional and Positive"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Ideal for Generic use case"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Language_Style_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Straightforward"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Ideal for E-commerce, quick customer support, or productivity tools. Tone: Clear, concise, and to the point."))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Sophisticated"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Generally for Luxury brands, high-end services, or intellectual contexts. Tone: Elegant, articulate, and refined."))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Technical"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText,
							"Generally used for Developer tools, technical documentation, or IT support. Tone: Precise, Factual, and Objective"))
					|| !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Use_Emoticons_Drop_Down)
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Occasionally"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Frequently"))
					|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Never")) || !escButton()
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greetings)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text)
					|| !actionMoveToElement(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Helper_Text).contains(
									"AI Agent will refer the user provided greetings message while generating the final response.")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field)
					|| !waitForAndEnterText(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Greeting_Message_Field,
							"🤖 Hello, Human! 🌟 Welcome! I’m your friendly bot, here to assist you with whatever you need. 🚀💡 Ask me anything, and I’ll do my best to help! ✨ Need info? I’ve got it! 🔍 Looking for answers? Let’s find them! 🎉 Just here to chat? Let’s have some fun! Type your question, and let’s get started! ⌨️😊")
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Preview_Button)
					|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Save_Button)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Message_Sub_Text)
					|| !isDisplayed(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)
					|| !clickIfVisible(
							AIAgentic_Locators.ai_Agents_Agent_Personality_Tab_Agent_Created_SuccessFully_Prompt_Skip_Button)) {
				return false;
			}

			for (int i = 1; i <= 25; i++) {
				skills = "Auto" + textGenerator();
				if (!isDisplayed(tabSelection("AI Agent")) || !clickIfVisible(tabSelection("AI Agent"))
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Agent_Skills_Tab)
						|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.containsText, "Add Skill"))
						|| !clickIfVisible(getDynamicXPath(AIAgentic_Locators.containsText, "Add Skill"))) {
					return false;
				}
				if (!isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Preview_Page)
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
						|| !clearTextBoxInActions(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field)
						|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Name_Field, skills)
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field)
						|| !waitForAndEnterText(AIAgentic_Locators.ai_Agents_Skill_Tab_Description_Field,
								"Planning a meal at Restaurant has never been easier. Reserve your table online in just a few clicks and guarantee a seamless dining experience. Choose the date and time that suits you best, and let us take care of the rest. We'll send you a confirmation so you can relax and anticipate a wonderful meal with us.")
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Generate_Instructions_Button)
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_Tab_Save_Button)
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message)
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_Created_SuccessFully_Prompt_Message_Sub_Text)
						|| !isDisplayed(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
						|| !clickIfVisible(AIAgentic_Locators.ai_Agents_Skill_SuccessFully_Prompt_Skip_Button)
						|| !isDisplayed(getDynamicXPath(AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page, skills))
						|| !waitForElementInvisible(getDynamicXPath(
								AIAgentic_Locators.ai_Agents_Skill_In_Listing_Page_Intent_In_Tiles, skills))) {
					return false;
				}
			}
			return true;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}

//	public boolean Verify_user_able_to_add_Agent_Personality_System_Prompt_Defined_at_Workspace_Level_for_a_single_agent() {
//		// TODO Auto-generated method stub
//		return false;
//	}

}
