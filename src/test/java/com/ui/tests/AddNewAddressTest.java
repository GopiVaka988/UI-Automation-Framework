package com.ui.tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pages.AddAddressPage;
import com.ui.pages.MyAccountPage;
import com.ui.pojo.AddressPOJO;
import com.utility.FakeAddressUtility;
import com.utility.LoggerUtlity;

@Listeners(com.ui.listeners.TestListener.class)
public class AddNewAddressTest extends TestBase {
	Logger logger = LoggerUtlity.getLogger(this.getClass());
	private MyAccountPage myAccountPage;
	private AddAddressPage addAddressPage;
	private AddressPOJO address;

	@BeforeMethod(description = "Valid User first time logs into the application")
	public void setUp() {
		myAccountPage = homepage.goToLoginpage().doLoginWith("kobajoc483@gxuzi.com", "Admin@123");
		address = FakeAddressUtility.getFakeAddress();

	}

	@Test
	public void AddNewAddress() {
		String newAddress = myAccountPage.goToAddAddressPage().saveAddress(address);
		Assert.assertEquals(newAddress, address.getAddressAlias().toUpperCase());
		logger.info("Assertion validated for AddNewAddress Test Case");

	}

}
