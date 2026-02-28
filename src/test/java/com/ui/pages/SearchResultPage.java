package com.ui.pages;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constants.Browser;
import com.utility.BrowserUtility;

public class SearchResultPage extends BrowserUtility {
	private static final By PRODUCT_LISTING_TITLE_LOCATOR = By.xpath("//span[@class='lighter']");
	private static final By ALL_PRODUCT_LIST_NAME = By
			.xpath("//h5[@itemprop='name']/a[contains(text(),'Printed Summer Dres')]");

	public SearchResultPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public String setSearchproductTitle() {
		return getVisibleText(PRODUCT_LISTING_TITLE_LOCATOR);
	}

	public boolean isSearchTermPresentInProductList(String serachTerm) {
//		List<String> keywords = Arrays.asList(serachTerm.toLowerCase().split(" "));
//		List<String> productNamesList = getAllVisibleText(ALL_PRODUCT_LIST_NAME);
////		boolean result = productNamesList.stream()
////				.anyMatch(name -> keywords.stream().anyMatch(name.toLowerCase()::contains));
////		return result;
//		
//		for (String name : productNamesList) {
//		    for (String keyword : keywords) {
//		        if (name.toLowerCase().contains(keyword)) {
//		            return true;
//		        }
//		    }
//		}
//
//		return false;

		List<String> keywords = Arrays.asList(serachTerm.toLowerCase().split(" "));
		List<String> productNamesList = getAllVisibleText(ALL_PRODUCT_LIST_NAME);

		for (String product : productNamesList) {

			String lowerProduct = product.toLowerCase();

			for (String keyword : keywords) {

				if (!lowerProduct.contains(keyword)) {
					return false; // If any keyword missing → fail immediately
				}
			}
		}

		return true;

	}

	public ProductDetailsPage getProductListIndex(int index) {
		clickOn(getAllElements(ALL_PRODUCT_LIST_NAME).get(index));

		ProductDetailsPage productdetailsPage = new ProductDetailsPage(getDriver());
		return productdetailsPage;

	}

}
