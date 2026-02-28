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
public class invaliCredsLoginTest extends TestBase {

	Logger logger = LoggerUtlity.getLogger(this.getClass());
	public static final String INVALID_EMAIL_ADDRESS = "vakagopi777@gmail.com";
	public static final String INVALID_EMAIL_PASSWORD = "gopi123";

	@Test(description = "Verify if proper message error message is shown when user entered invalid login credentials", groups = {
			"e2e", "sanity", "sanity" })
	public void inValidCredloginTest() {
		logger.info("Validating the error message with Invalid credentials test started ");
		assertEquals(homepage.goToLoginpage()
				.doLoginWithInvalidCredentials(INVALID_EMAIL_ADDRESS, INVALID_EMAIL_PASSWORD).getErrorMessage(),
				"Authentication failed.");

	}

}
