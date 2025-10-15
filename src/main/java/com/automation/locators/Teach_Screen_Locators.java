package com.automation.locators;

public class Teach_Screen_Locators {

	public static final String teachFileUploadFile = "//*[@type='file']";

	public static final String fileUploadSucessMessage = "//*[contains(text(),'utterances uploaded successfully')]";

	public static final String fileUploadSucessPromptContinueButton = "//*[contains(text(),'Continue')]";

	public static final String addYourOwnUtterances = "//input[@name='utteranceValue']";

	public static final String addYourOwnUtterancesAddBtn = "//*[@name='plus']";

	public static final String successMessageOnAddYourOwnUtterances = "//*[contains(text(),'Utterance has been added successfully')]";

	public static final String searchFieldTextField = "//input[@name='searchValue']";

	public static final String ListElementSearchUtterances = "//*[starts-with(@class, 'styles_accordion_title')]";

	public static final String searchUtterancesCrossButton = "//*[@name='x']";

	public static final String editSettings = "//button[@type='button' and span[contains(text(), 'Edit Settings')]]";

}
