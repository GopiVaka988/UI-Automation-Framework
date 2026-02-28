package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import com.constants.Browser;
import com.utility.BrowserUtility;

public class MyAccountPage extends BrowserUtility {

	private static final By USER_NAME_LOCATOR = By.xpath("//a[@title='View my customer account']//span");
	private static final By SEARCH_TEXT_BOX_LOCATOR = By.xpath("//input[@id='search_query_top']");
	private static final By ADD_NEW_ADDRESS_LINK_LOCATOR = By.xpath("//a[@title='Add my first address']");

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	// Page methods returns something, NOT a void
	public String getUserName() {
		return getVisibleText(USER_NAME_LOCATOR);
	}

	public SearchResultPage searchAForProduct(String productName) {
		enterText(SEARCH_TEXT_BOX_LOCATOR, productName);
		enterspecialKey(SEARCH_TEXT_BOX_LOCATOR, Keys.ENTER);

		SearchResultPage searchResultPage = new SearchResultPage(getDriver());
		return searchResultPage;

	}

	public AddAddressPage goToAddAddressPage() {
		clickOn(ADD_NEW_ADDRESS_LINK_LOCATOR);
		AddAddressPage addressPage = new AddAddressPage(getDriver());
		return addressPage;
	}
}
