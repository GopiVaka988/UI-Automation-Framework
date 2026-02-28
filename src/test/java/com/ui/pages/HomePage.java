package com.ui.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constants.Browser;
import static com.constants.Env.*;

import java.io.FileNotFoundException;

import com.utility.BrowserUtility;
import com.utility.JSONUtility;
import com.utility.LoggerUtlity;
import com.utility.propertiesUtil;

public final class HomePage extends BrowserUtility {
	
	Logger logger = LoggerUtlity.getLogger(this.getClass());
	//This value will Not change, so we have to indicate final
	private static final By Sign_In_LinkLocator = By.xpath("//a[contains(text(),'Sign in')]");
	
//	public HomePage(WebDriver driver) {
//		//call the parent class constructor from the child class constructor
//		super(driver);	
//		goToWebsite("https://automationpractice.techwithjatin.com/");
//	}
	
	public HomePage(Browser browser, boolean isHeadless) {
		//call the parent class constructor from the child class constructor
		super(browser,isHeadless);	
		//goToWebsite(propertiesUtil.readProperty(QA, "URL"));
		goToWebsite(JSONUtility.readJSON(QA).getUrl());
		
	}
	
	
	public LoginPage goToLoginpage() {
		logger.info("trying to perform click to go to sign in page");
		clickOn(Sign_In_LinkLocator);
		// one page object class session given to another page 
		LoginPage loginpage = new LoginPage(getDriver()); 
		return loginpage;
		
		
	}
}
