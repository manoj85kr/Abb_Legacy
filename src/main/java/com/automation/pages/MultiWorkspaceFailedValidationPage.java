package com.automation.pages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.automation.locators.Generic_Workspace_Locators;
import com.automation.utils.Console_8_0_Config;
import com.automation.utils.PropertyManager;
import com.aventstack.extentreports.ExtentTest;

public class MultiWorkspaceFailedValidationPage extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public MultiWorkspaceFailedValidationPage(WebDriver driver) {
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

	public boolean To_verify_user_able_to_identify_specific_errors_occurring_in_the_Multiple_Workspace()
			throws InterruptedException, IOException, IOException {
		try {
			String[] header = { "Error", "Content tag", "Additional Details" };
			List<String> headerList = new ArrayList<String>(Arrays.asList(header));
			List<String> ActheaderList = new ArrayList<String>();
			String WorkspaceName = "";
			WorkspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag" + 01);
			workspaceLinks("https://www.guptub.io");
			if (!workspaceStatusFailedMethod().contains("Failed")
					|| !isDisplayed(
							getDynamicXPath(Generic_Workspace_Locators.failedWorkspaceErrorMessage, WorkspaceName))
					|| !clickIfVisible(Generic_Workspace_Locators.workspace_Failed_Warning_Icon)
					|| driver.findElements(By.xpath(Generic_Workspace_Locators.list_Element_workspace_Failed_Message))
							.size() != 1) {
				return false;
			}

			for (WebElement we : driver.findElements(
					By.xpath(Generic_Workspace_Locators.list_Element_Workspace_Failed_Popup_Header_Text))) {
				ActheaderList.add(we.getText());
			}
			if (!headerList.equals(ActheaderList)
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Failed_Message_Popup_Okay_button)
					|| !clickIfVisible(Generic_Workspace_Locators.workspace_Failed_Message_Popup_Okay_button)) {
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

	public boolean To_verify_user_should_be_able_to_view_the_Maximum_errors_on_single_screen_to_be_shown_is_5()
			throws InterruptedException, IOException, IOException {
		try {
			String[] header = { "Error", "Content tag", "Additional Details" };
			List<String> headerList = new ArrayList<String>(Arrays.asList(header));
			List<String> ActheaderList = new ArrayList<String>();
			String WorkspaceName = "";
			WorkspaceName = workspaceCreation();
			ContentTabNavigation("ContentTag1");
			if (!workspaceLinks("https://www.guptub.io") || !workspaceStatusFailedMethod().contains("Failed")) {
				return false;
			}
			for (int i = 2; i <= 9; i++) {
				if (!isDisplayed(Generic_Workspace_Locators.btn_Edit_Content)
						|| !clickIfVisible(Generic_Workspace_Locators.btn_Edit_Content)
						|| !isDisplayed(Generic_Workspace_Locators.workspaceSelectContentTag)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceSelectContentTag)
						|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTag)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTag)
						|| !isDisplayed(Generic_Workspace_Locators.workspaceNewContentTagField)
						|| !enterText(Generic_Workspace_Locators.workspaceNewContentTagField, "ContentTag" + i)
						|| !isDisplayed(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
						|| !clickIfVisible(Generic_Workspace_Locators.workspaceCreateNewContentTagPrompt_Create_Btn)
						|| !isDisplayed(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
						|| !getText(Generic_Workspace_Locators.contentTagSuccessValidationMessage)
								.contains("Content tag created successfully")
						|| !workspaceLinks("https://www.guptub.io")
						|| !workspaceStatusFailedMethod().contains("Failed")) {
					return false;
				}
			}

			if (!isDisplayed(getDynamicXPath(Generic_Workspace_Locators.failedWorkspaceErrorMessage, WorkspaceName))
					|| !clickIfVisible(Generic_Workspace_Locators.workspace_Failed_Warning_Icon)
					|| driver.findElements(By.xpath(Generic_Workspace_Locators.list_Element_workspace_Failed_Message))
							.size() != 9
					|| !isDisplayed(Generic_Workspace_Locators.workspace_Failed_Message_Popup_Okay_button)
					|| !clickIfVisible(Generic_Workspace_Locators.workspace_Failed_Message_Popup_Okay_button)) {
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
