package com.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.constants.Browser;

import freemarker.template.SimpleDate;

public abstract class BrowserUtility {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	Logger logger = LoggerUtlity.getLogger(this.getClass());

	public WebDriver getDriver() {
		return driver.get();
	}

	public BrowserUtility(WebDriver driver) {
		super();
		this.driver.set(driver);

	}

	public BrowserUtility(String browserName) {
		logger.info("Launching the browswe " + browserName);
		if (browserName.equalsIgnoreCase("chrome")) {
			driver.set(new ChromeDriver());
		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver.set(new EdgeDriver());
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver.set(new FirefoxDriver());
		} else {
			logger.error("Invalid browser name.....please select chrome or edge only");
			System.err.print("Invalid browser name.....please select chrome or edge only");

		}
	}

	public BrowserUtility(Browser browserName) {
		logger.info("Launching the browswe " + browserName);

		if (browserName == Browser.CHROME) {
			driver.set(new ChromeDriver());
		} else if (browserName == Browser.EDGE) {
			driver.set(new EdgeDriver());
		} else if (browserName == Browser.FIREFOX) {
			driver.set(new FirefoxDriver());
		} else {
			logger.error("Invalid browser name.....please select chrome or edge only");
			System.err.print("Invalid browser name.....please select chrome or edge only");

		}

	}

	public BrowserUtility(Browser browserName, boolean isHeadless) {
		logger.info("Launching the browswe " + browserName);

		if (browserName == Browser.CHROME) {
			if (isHeadless) {
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--headless=new");
				options.addArguments("--window-size=1920,1080");
				driver.set(new ChromeDriver(options));
			} else {
				driver.set(new ChromeDriver());
			}
		}

		else if (browserName == Browser.EDGE) {
			if (isHeadless) {
				EdgeOptions options = new EdgeOptions();
				options.addArguments("--headless=new"); // correct for Edge
				options.addArguments("--window-size=1920,1080");
				driver.set(new EdgeDriver(options));
			} else {
				driver.set(new EdgeDriver());
			}
		}

		else if (browserName == Browser.FIREFOX) {
			if (isHeadless) {
				FirefoxOptions options = new FirefoxOptions();
				options.addArguments("-headless"); // correct for new Selenium
				driver.set(new FirefoxDriver(options));
			} else {
				driver.set(new FirefoxDriver());
			}
		}
	}

	public WebDriverWait getWait() {
		return new WebDriverWait(driver.get(), Duration.ofSeconds(10));
	}

	public void goToWebsite(String url) {
		logger.info("visiting the website " + url);
		driver.get().get(url);
	}

	public void maximizeWindow() {
		logger.info("Maximizing the browser window");
		driver.get().manage().window().maximize();
	}

	public void clickOn(WebElement element) {
		logger.info("Finding Element with the locator" + element);
		element.click();
	}
	
	public void clickOn(By locator) {
		logger.info("Finding Element with the locator" + locator);
		// WebElement element = driver.get().findElement(locator);
		WebElement element = getWait().until(ExpectedConditions.elementToBeClickable(locator));
		logger.info("Element found and performing click action");
		element.click();
	}

	public void enterText(By locator, String textToEnter) {
		logger.info("Finding Element with the locator" + locator);
		// WebElement emailTextBoxWebElement = driver.get().findElement(locator);
		WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.clear();
		logger.info("Element found and now performing enter text");
		element.sendKeys(textToEnter);
	}

	public void enterspecialKey(By locator, Keys keyToEnter) {
		logger.info("Finding Element with the locator" + locator);
		WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
		logger.info("Element found and now enter special key " + keyToEnter);
		element.sendKeys(keyToEnter);
	}

	public void selectFromDropDown(By dropDownLocator, String oprtionToSelect) {
		logger.info("Finding Element with the locator" + dropDownLocator);
		WebElement element = getWait().until(ExpectedConditions.presenceOfElementLocated(dropDownLocator));

		Select select = new Select(element);
		logger.info("Element found selecting the option from dropdown " + oprtionToSelect);
		select.selectByVisibleText(oprtionToSelect);
	}

	public void clearText(By textBoxLocator) {
		logger.info("Finding Element with the locator" + textBoxLocator);
		WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(textBoxLocator));
		logger.info("Element found and clearing the text box field"+element);
		element.clear();
	}

	public String getVisibleText(By locator) {
		logger.info("Finding Element with the locator" + locator);
		WebElement element = getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
		logger.info("Element found and returing the element text" + element.getText());
		return element.getText();
	}

	public List<String> getAllVisibleText(By locator) {
		logger.info("Finding Element with the locator" + locator);
		List<WebElement> elementList = getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		logger.info("Element found and now printing the List of Elements");
		List<String> visibleTextList = new ArrayList<String>();
		for (WebElement element : elementList) {
			visibleTextList.add(getVisibleText(element));
			// System.out.println(visibleTextList);
		}
		return visibleTextList;
	}
	
	public List<WebElement> getAllElements(By locator) {
		logger.info("Finding Element with the locator" + locator);
		List<WebElement> elementList = getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		
		return elementList;
	}

	public String getVisibleText(WebElement element) {
		logger.info("Returning the visible text element" + element);
		return element.getText();
	}

	public String takesScreenShot(String name) {

		TakesScreenshot screenshot = (TakesScreenshot) driver.get();
		File screenshotData = screenshot.getScreenshotAs(OutputType.FILE);

		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("hh-mm-ss");
		String timestamp = format.format(date);

		String shreenshotdir = System.getProperty("user.dir") + "//screenshots";
		String fileName = name + "_" + timestamp + ".png";

		String path = shreenshotdir + fileName;

		File screenshotFile = new File(path);

		try {
			FileUtils.copyFile(screenshotData, screenshotFile);
			logger.info("Screenshot saved at: " + path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("Failed to capture screenshot", e);
		}
		return path;
	}

	public void quitBroser() {
		driver.get().quit();
	}

}
