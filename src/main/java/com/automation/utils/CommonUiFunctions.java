package com.automation.utils;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import com.automation.pages.BasePage;

public class CommonUiFunctions extends BasePage {

	public CommonUiFunctions(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	static boolean flag = false;
	public static String elementTxt = null;
	private static Set<String> windows;
	private static Iterator<String> it;
	public static String parentWindow = null;
	public static String childWindow = null;
	public static String Currurl = null;
	// public static String CampaignName = CommonCampaignFunctions.CampaignName;
	private Actions actions = new Actions(driver);

	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

	/**
	 * Generate Random String
	 * 
	 * @param length
	 * @return
	 */
	public static String getInputString(int length) {
		SecureRandom random = new SecureRandom();
		random.setSeed(Instant.now().toEpochMilli()); // Seed with current time in milliseconds
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			int randomIndex = random.nextInt(CHARACTERS.length());
			sb.append(CHARACTERS.charAt(randomIndex));
		}
		return sb.toString();
	}
}
