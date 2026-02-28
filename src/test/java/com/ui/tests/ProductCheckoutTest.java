package com.ui.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.constants.Size.*;
import com.ui.pages.SearchResultPage;

public class ProductCheckoutTest extends TestBase {
	private static final String SEARCH_TERM = "printed summer dress";

	SearchResultPage searchResultPage;

	@BeforeMethod(description = "User logs into application and search a product")
	public void setUp() {
		searchResultPage = homepage.goToLoginpage().doLoginWith("kobajoc483@gxuzi.com", "Admin@123")
				.searchAForProduct(SEARCH_TERM);

	}

	@Test(description = "Verify if the logged in User able to buy a dress", groups = { "e2e", "smoke", "sanity",
			"Regression" })
	public void checkoutTest() {
		searchResultPage.getProductListIndex(0).changeSize(L);

	}

}
