package com.ui.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pages.MyAccountPage;

@Listeners(com.ui.listeners.TestListener.class)
public class searchProductTest extends TestBase {

	private MyAccountPage myAccountPage;
	private static final String SEARCH_TERM="printed summer dress";

	@BeforeMethod(description = "Valid User logs into the application")
	public void setUp() {
		myAccountPage = homepage.goToLoginpage().doLoginWith("kobajoc483@gxuzi.com", "Admin@123");

	}

	@Test(description = "Verify search products are correct products displayed", groups = { "e2e", "smoke", "sanity" })
	public void verifyproductserachTest() {
//		String data=myAccountPage.searchAForProduct("printed summer dress").setSearchproductTitle();
//		System.out.println(data);
		boolean actualResult=myAccountPage.searchAForProduct(SEARCH_TERM).isSearchTermPresentInProductList(SEARCH_TERM);
		Assert.assertEquals(actualResult, true);

	}

}
