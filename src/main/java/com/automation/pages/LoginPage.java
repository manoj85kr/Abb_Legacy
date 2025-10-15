package com.automation.pages;

import java.io.IOException;

import org.apache.batik.transcoder.TranscoderException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aspose.ocr.AsposeOCRException;
import com.automation.locators.Generic_Workspace_Locators;
import com.automation.locators.Login_Page_Locators;
import com.automation.utils.CaptchaReader;
import com.automation.utils.PropertyManager;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//button/span[contains(text(),'Sign In with Google')]")
	public WebElement sign_In_With_Google;

	@FindBy(xpath = "//input[@id='identifierId']")
	public WebElement email_Input;

	@FindBy(xpath = "//button/span[contains(text(),'Next')]")
	public WebElement next_Button;

	@FindBy(xpath = "//input[@name='Passwd']")
	public WebElement password_Input;

	@FindBy(xpath = "//*[contains(text(),'Welcome, Manoj')]")
	public WebElement welcome_Message;

	@FindBy(xpath = "//*[@data-testid='appbar-user-profile-icon']")
	public WebElement logout_Avatar;

	@FindBy(xpath = "//*[@data-testid='appbar-user-profile-menu-item-signout']")
	public WebElement logout_Menu;

	@FindBy(xpath = "//h1[contains(text(),'Log in to your Account')]")
	public WebElement unified_Home_Page_Welcome_Screen;

	@FindBy(xpath = "//input[@name='username']")
	public WebElement unified_Email_Field;

	@FindBy(xpath = "//input[@name='password']")
	public WebElement unified_Password_Field;

	// @FindBy(xpath = "//button[@name='action']")
	@FindBy(xpath = "//button[contains(text(),'Login')]")
	public WebElement unified_Login_Button;

	@FindBy(xpath = "//*[contains(text(),'Welcome, TestAccountsQA')]")
	public WebElement unified_Login_Screen_Success_Message;

	@FindBy(xpath = "//img[@alt='captcha']")
	public WebElement capcha_Src_Xpath;

	@FindBy(xpath = "//*[@data-testid='sidebar-org-project-dropdown']")
	public WebElement unified_Project_Drop_Down;

	@FindBy(xpath = "//li/div[contains(text(),'ProjectAIandGAI')]")
	public WebElement unified_Project_Drop_Down_ProjectAIandGAI;

	public String chooseProject(String projectName) {
		// return "//li/following::div[contains(text(),'" + projectName + "')]";
		return "//div[text()='" + projectName + "']";
	}

	@FindBy(xpath = "//*[contains(text(),'Bot Studio')]")
	public WebElement unified_Project_Bot_Studio;

	@FindBy(xpath = "//*[contains(text(),'AI Admin')]")
	public WebElement unified_Project_AI_Admin;

	@FindBy(xpath = "//*[contains(text(),'Workspace')]")
	public WebElement unified_Project_Create_New_WorkSpace_Home_Page;

	@FindBy(xpath = "//div[text()='Prod Sanity']")
	public WebElement prod_Sanity;

	@FindBy(xpath = "//input[@type='text' and @name='captcha' and @id='captcha']")
	public WebElement unified_Login_Captcha_Text_Box;

	public void loginActivate(String email, String password)
			throws InterruptedException, TranscoderException, IOException, AsposeOCRException {
		waitForElementVisible(unified_Home_Page_Welcome_Screen);
		waitForElementClickable(unified_Email_Field);
		clearTextBoxInActions(unified_Email_Field);
		unified_Email_Field.sendKeys(email);
		waitForElementClickable(unified_Password_Field);
		clearTextBoxInActions(unified_Password_Field);
		unified_Password_Field.sendKeys(password);
		WebElement captchaImage = driver.findElement(By.xpath("//img[@alt='captcha']"));
		String srcValue = captchaImage.getAttribute("src");
		waitForElementClickable(unified_Login_Captcha_Text_Box);
		clearTextBoxInActions(unified_Login_Captcha_Text_Box);
		unified_Login_Captcha_Text_Box.sendKeys(CaptchaReader.getImageText(srcValue));
		waitForElementClickable(unified_Login_Button);
		unified_Login_Button.click();
	}

	public void loginFunction(String username, String password) {
		waitForPageLoad();
		clickWhenReady(Login_Page_Locators.sign_In_With_Google);
//		clickWhenReady(Login_Page_Locators.email_Input);
//		sendKeys(Login_Page_Locators.email_Input, username);
//		clickWhenReady(Login_Page_Locators.next_Button);
//		clickWhenReady(Login_Page_Locators.password_Input);
//		sendKeys(Login_Page_Locators.password_Input, password);
//		clickWhenReady(Login_Page_Locators.next_Button);
//		waitForPageLoad();
	}

	public void logoutFunction() {
		clickWhenReady("//*[@data-testid='appbar-user-profile-icon']");
		clickWhenReady("//*[@data-testid='appbar-user-profile-menu-item-signout']");
	}

	public String navigateToBotStudioAiAdmin() throws InterruptedException {
		String returnMessage = "";
		waitForPageLoad();
		clickWhenReady(Generic_Workspace_Locators.unified_Project_Bot_Studio);
		try {
			driver.findElement(By.xpath(Generic_Workspace_Locators.unified_Project_AI_Admin)).isDisplayed();
		} catch (Exception e) {
			clickWhenReady(Generic_Workspace_Locators.unified_Project_Bot_Studio);
		}
		waitForPageLoad();
		clickWhenReady(Generic_Workspace_Locators.unified_Project_AI_Admin);
		return returnMessage;
	}

	public String switchToProject(String prj) {
		String returnMessage = "";
		if (isDisplayed(Generic_Workspace_Locators.unified_Project_Drop_Down)
				&& clickIfVisible(Generic_Workspace_Locators.unified_Project_Drop_Down)) {
			scrollingElement(chooseProject(prj));
			clickIfVisible(chooseProject(prj));
			returnMessage = prj;
		}
		return returnMessage;
	}

	public void changingProject(String projectName) throws InterruptedException {
		waitForPageLoad();
		switchToProject(projectName);
		navigateToBotStudioAiAdmin();
	}

	public void selectOrganisation() {
		if (isDisplayed(prod_Sanity) && clickIfVisible(prod_Sanity)) {
			System.out.println("Success !!!!! choosed : Production Sanity");
		}
	}
}