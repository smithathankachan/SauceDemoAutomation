package com.qa.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.qa.base.BasePage;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.utils.ExtentManager;

public class HomePageTest extends BasePage{
	HomePage homePage;
    LoginPage loginPage;

	public static final Logger logger=LogManager.getLogger(HomePageTest.class);
ExtentReports extent = ExtentManager.getInstance();
ExtentTest test;
// This method will run before each test method to set up the test environment, including performing login to reach the HomePage.
   @BeforeMethod
	public void setup()
	{
		initialization();
		// perform login first so HomePage is reachable
		loginPage = new LoginPage();
		loginPage.login(p.getProperty("username"), p.getProperty("password"));
		// after successful login, initialize HomePage elements
		homePage = new HomePage();
	}
	// This test will verify that the home page elements (logo, title, inventorylist) are displayed correctly after login.
	@Test
	public void verifyHomePageElements()
	{
		test = extent.createTest("Home Page Elements Test");
		logger.info("Verifying home page elements");

		try {
			// logo
			boolean isApplogo = homePage.isAppLogoDisplayed();
			Assert.assertTrue(isApplogo, "App logo is not displayed on the home page");

			// title
			String expectedTitle = "Products"; // correct expected title
			String actualTitle = homePage.getPageTitle();
			Assert.assertEquals(actualTitle, expectedTitle, "Page title is not as expected");

			// inventory
			int inventoryCount = homePage.getInventoryCount();
			Assert.assertTrue(inventoryCount > 0, "Inventory lists are not displayed on the home page");

			// only mark pass if all assertions succeeded
			test.pass("Home page elements validated: logo displayed, title= " + actualTitle + " , inventoryItems are displayed " + inventoryCount);
			logger.info("Home page elements validated: title='" + actualTitle + "', inventoryItems are displayed " + inventoryCount);

		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("homePage_failure");
				test.fail("Home page validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Home page validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Home page validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Home page elements test execution ended");
		}
	}
	// This test will verify that menubutton is clickable and menu items are visible after clicking the menu button.
	@Test
	public void menuButtonClickTest()
	{
		test = extent.createTest("Menu Button Click Test");
		logger.info("Verifying menu button click functionality");

		try {
			homePage.clickMenuButton();
			boolean isMenuVisible = homePage.isMenuItemsVisible(); // check if menu items are visible
			Assert.assertTrue(isMenuVisible, "Menu items are not visible after clicking the menu button");
			test.pass("Menu button click validated successfully, menu items are visible");
			logger.info("Menu button click validated successfully, menu items are visible");
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("menuButton_failure");
				test.fail("Menu button click validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Menu button click validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Menu button click validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Menu button click test execution ended");
		}
	}
	// This test will verify that the menu items are correct and displayed in the menu after clicking the menu button. It depends on the menuButtonClickTest to ensure the menu is open before checking the items.
	@Test
	public void verifyMenuItems()
	{
		test = extent.createTest("Home Page Menu Items Test");
		logger.info("Verifying home page menu items");

		try {
			homePage.clickMenuButton();
			
			boolean isMenuCorrect = homePage.isMenuItemsCorrect();
			Assert.assertTrue(isMenuCorrect, "Menu items are not as expected");
			test.pass("Home page menu items validated successfully");
			logger.info("Home page menu items validated successfully");
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("menuItems_failure");
				test.fail("Menu items validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Menu items validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Menu items validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Home page menu items test execution ended");
		}
	}
	// This test will verify that the menu close button works correctly and hides the menu items.
	@Test
	public void verifyMenuCloseButtonClick()
	{
		test = extent.createTest("Menu Close Button Test");
		logger.info("Verifying menu close button functionality");

		try {
			homePage.clickMenuButton();
			boolean isMenuClosed =homePage.closeMenu();

			Assert.assertTrue(isMenuClosed, "Menu close button did not work as expected");
			test.pass("Menu close button validated successfully, menuclose button worked and menu items are hidden");
			logger.info("Menu close button validated successfully,menuclose button worked and menu items are hidden");
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("menuCloseButton_failure");
				test.fail("Menu close button validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Menu close button validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Menu close button validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Menu close button test execution ended");
		}
	}
	
	@Test
	public void verifyMenuItemsClickable()
	{
		test = extent.createTest("Menu Items Clickable Test");
		logger.info("Verifying menu items clickable functionality");

		try {
			homePage.clickMenuButton();
			boolean areMenuItemsClickable = homePage.isMenuItemsClickable();

			Assert.assertTrue(areMenuItemsClickable, "Not all menu items are clickable");
			test.pass("All menu items are clickable");
			logger.info("All menu items are clickable");
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("menuItemsClickable_failure");
				test.fail("Menu items clickable validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Menu items clickable validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Menu items clickable validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Menu items clickable test execution ended");
		}
	}
	
	@Test
	public void verifyAboutMenuItemNavigation()
	{
		test = extent.createTest("About Menu Item Navigation Test");
		logger.info("Verifying About menu item navigation functionality");

		try {
			homePage.clickMenuButton();
			homePage.clickAboutMenuItem();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertEquals(currentUrl, "https://saucelabs.com/", "Navigation to About page failed");
		//	driver.navigate().back(); // Navigate back to the home page after validation
			test.pass("Navigation to About page validated successfully, current URL: " + currentUrl);
			logger.info("Navigation to About page validated successfully, current URL: " + currentUrl);
			} catch (AssertionError e) {
				try {
				String screenshotPath = captureScreenshot("aboutMenuItemNavigation_failure");
				test.fail("About menu item navigation validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("About menu item navigation validation failed and screenshot capture failed: " + ex.getMessage());
			
			}
			}
		}
	// This test will verify that the logout functionality works correctly and redirects to the login page.
	@Test
	public void verifyLogoutFunctionality()
	{
		test = extent.createTest("Logout Functionality Test");
		logger.info("Verifying logout functionality");

		try {
			homePage.clickMenuButton();
			homePage.clickLogoutMenuItem();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertEquals(currentUrl, "https://www.saucedemo.com/", "Logout functionality failed");
			test.pass("Logout functionality validated successfully, current URL: " + currentUrl);
			logger.info("Logout functionality validated successfully, current URL: " + currentUrl);
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("logoutFunctionality_failure");
				test.fail("Logout functionality validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Logout functionality validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Logout functionality validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Logout functionality test execution ended");
		}
	}
	// This test will verify that the reset app state menu button works correctly and redirects to the inventory page.
	@Test
	public void verifyResetAppStateMenuItemFunctionality()
	{
		test = extent.createTest("Reset Menu Button Functionality Test");
		logger.info("Verifying reset menu button functionality");

		try {
			homePage.clickMenuButton();
			homePage.clickResetAppStateMenuItem();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html", "Reset menu button functionality failed");
			test.pass("Reset menu button functionality validated successfully");
			logger.info("Reset menu button functionality validated successfully");
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("resetMenuButton_failure");
				test.fail("Reset menu button functionality validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("Reset menu button functionality validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("Reset menu button functionality validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("Reset menu button functionality test execution ended");
		}
	}
	// This test will verify that the all items menu button works correctly and redirects to the inventory page.
	@Test
	public void verifyAllItemsMenuItemFunctionality()
	{
		test = extent.createTest("All Items Menu Button Functionality Test");
		logger.info("Verifying all items menu button functionality");

		try {
			homePage.clickMenuButton();
			homePage.clickAllItemsMenuItem();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertEquals(currentUrl, "https://www.saucedemo.com/inventory.html", "All items menu button functionality failed");
			test.pass("All items menu button functionality validated successfully");
			logger.info("All items menu button functionality validated successfully");
		} catch (AssertionError e) {
			try {
				String screenshotPath = captureScreenshot("allItemsMenuButton_failure");
				test.fail("All items menu button functionality validation failed: " + e.getMessage(), MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			} catch (IOException ex) {
				ex.printStackTrace();
				test.fail("All items menu button functionality validation failed and screenshot capture failed: " + ex.getMessage());
			}
			logger.error("All items menu button functionality validation failed", e.getMessage());
			throw e;
		} finally {
			extent.flush();
			logger.info("All items menu button functionality test execution ended");
		}
	}
	
@AfterMethod
public void tearDown()
{
	driver.quit();
}
}
