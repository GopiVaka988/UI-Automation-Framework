package com.ui.tests;

import static com.constants.Browser.*; // changed to static import

import static org.testng.Assert.*;

import java.io.FileNotFoundException;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pages.HomePage;
import com.ui.pojo.User;
import com.utility.LoggerUtlity;

@Listeners(com.ui.listeners.TestListener.class)
public class LoginTest extends TestBase {

	Logger logger = LoggerUtlity.getLogger(this.getClass());

	@Test(description = "Verify with the valid user is able to login into the application", groups = { "e2e",
			"sanity" }, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestProvider")
	public void loginJSONTest(User user) {

		assertEquals(homepage.goToLoginpage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
				"Gopi Vaka");

	}

	@Test(description = "Verify with the valid user is able to login into the application", groups = { "e2e",
			"sanity" }, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestExcelProvider", retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
	public void loginExcelTest(User user) {

		assertEquals(homepage.goToLoginpage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
				"Gopi Vaka");

	}

}
