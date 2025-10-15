package com.automation.pages;

import org.openqa.selenium.WebDriver;

import com.automation.utils.PropertyManager;
import com.aventstack.extentreports.ExtentTest;

public class UnTrain_Links extends BasePage {

	protected ExtentTest test;
	protected PropertyManager prop = PropertyManager.getInstance();

	public UnTrain_Links(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public boolean navigateToTab(String tabName) {
		if (!isDisplayed(tabSelection(tabName)) || !clickIfVisible(tabSelection(tabName))) {
			return false;
		}
		return true;
	}

}
