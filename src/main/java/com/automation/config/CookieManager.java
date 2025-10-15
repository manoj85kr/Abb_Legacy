//package com.automation.config;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.Cookie;
//
//import java.io.*;
//import java.util.Set;
//
//public class CookieManager {
//	WebDriver driver = new ChromeDriver();
//
//	// Step 1: Open the website and log in manually
//	driver.get("https://example.com/login");try
//	{
//		Thread.sleep(10000);
//	}catch(
//	InterruptedException e)
//	{
//
//	} // Wait for manual login
//
//	// Step 2: Save cookies
//	File file = new File("cookies.data");
//	FileWriter fileWriter = new FileWriter(file);
//	BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);for(
//	Cookie cookie:driver.manage().getCookies())
//	{
//		bufferedWriter.write(cookie.getName() + ";" + cookie.getValue() + ";" + cookie.getDomain() + ";"
//				+ cookie.getPath() + ";" + cookie.getExpiry() + ";" + cookie.isSecure());
//		bufferedWriter.newLine();
//	}bufferedWriter.close();driver.quit();
//
//	// Step 3: Restore session in a new browser instance
//	driver=new ChromeDriver();driver.get("https://example.com");
//
//	// Step 4: Load saved cookies
//	BufferedReader bufferedReader = new BufferedReader(new FileReader("cookies.data"));
//	String line;while((line=bufferedReader.readLine())!=null)
//	{
//		String[] cookieParts = line.split(";");
//		Cookie restoredCookie = new Cookie(cookieParts[0], cookieParts[1], cookieParts[2], cookieParts[3], null,
//				Boolean.parseBoolean(cookieParts[5]));
//		driver.manage().addCookie(restoredCookie);
//	}bufferedReader.close();
//
//	// Step 5: Refresh to apply cookies
//	driver.navigate().refresh();
//}