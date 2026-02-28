package com.ui.tests;

import static com.constants.Browser.CHROME;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.constants.Browser;
import com.ui.pages.HomePage;
import com.utility.BrowserUtility;
import com.utility.LoggerUtlity;

public class TestBase {

	protected HomePage homepage;
	Logger logger = LoggerUtlity.getLogger(this.getClass());

	@BeforeMethod(description = "Load the home page of website")
	@Parameters({ "browser", "isHeadless" })
	// public void setUp(String browser,boolean isHeadless ) {

	public void setUp(@Optional("chrome") String browser, @Optional("false") boolean isHeadless) {

		logger.info("Load the home page of website");
		homepage = new HomePage(Browser.valueOf(browser.toUpperCase()), isHeadless);

	}

	public BrowserUtility getInstance() {
		return homepage;
	}

	//@AfterMethod(description = "Tear Down the browser")
	public void tearDown() {
		logger.info("Close the browser");
		homepage.quitBroser();

	}

}
