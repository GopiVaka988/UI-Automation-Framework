package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constants.Size;
import com.utility.BrowserUtility;

public class ProductDetailsPage extends BrowserUtility {

	private static final By SIZE_DROPDOWN_LOCATOR = By.id("group_1");

	public ProductDetailsPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public ProductDetailsPage changeSize(Size size) {
		selectFromDropDown(SIZE_DROPDOWN_LOCATOR, size.toString());

		ProductDetailsPage productDetailsPage = new ProductDetailsPage(getDriver());
		return productDetailsPage;

	}

}
