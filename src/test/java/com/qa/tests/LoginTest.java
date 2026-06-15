package com.qa.tests;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.qa.base.BasePage;
import com.qa.pages.LoginPage;
import com.qa.utils.ExcelReader;
import com.qa.utils.ExtentManager;

public class LoginTest extends BasePage{
LoginPage logpage;
public static final Logger logger=LogManager.getLogger(LoginTest.class);
ExtentReports extent = ExtentManager.getInstance();
ExtentTest test;
@BeforeMethod
public void setup()
{
	initialization();

	logpage=new LoginPage();
}
@Test
public void loginTest()
{
	test = extent.createTest("Login Test");
	logger.info("Login test execution started");
	test.info("Attempting to log in with valid credentials");
	
	logpage.login(p.getProperty("username"), p.getProperty("password"));
	try
	{
	Assert.assertTrue(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"), "Login test is failed: URL is not matched");
	test.pass("Login test is passed: URL is matched");

		logger.info("Login test is passed");
	}
	catch(AssertionError e)
	{
		try {
			String screenshotPath = captureScreenshot("loginTest_failure");
		test.fail("Login test is failed: URL is not matched",MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		} catch (IOException ex) {
			ex.printStackTrace();
			test.fail("Failed to capture screenshot: " + ex.getMessage());
		}
		logger.error("Login test is failed", e.getMessage());
		throw e;
	}
	finally {
		extent.flush();
        logger.info("Login test execution ended");
    }
}

@DataProvider(name = "loginData")
public Object[][] getData() throws IOException {
    return ExcelReader.getTestData("LoginCredentials"); // name of Excell sheet 
}

@Test(dataProvider = "loginData")
public void loginTestUsingCredentials(String username, String password) {
    test = extent.createTest("Login Test: " + username);
    logger.info(username+" Login test execution of started");
	test.info("Attempting to log in with valid credentials");
	
	logpage.login(username, password);
	try
	{
	Assert.assertTrue(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"), "Login test is failed: URL is not matched");
	test.pass("Login test is passed: URL is matched");

		logger.info("Login test is passed");
	}
	catch(AssertionError e)
	{
		try {
			String screenshotPath = captureScreenshot("loginTest_failure");
		test.fail("Login test is failed: URL is not matched",MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		} catch (IOException ex) {
			ex.printStackTrace();
			test.fail("Failed to capture screenshot: " + ex.getMessage());
		}
		logger.error("Login test is failed", e.getMessage());
		throw e;
	}
	finally {
		extent.flush();
        logger.info(username+"Login test execution ended");
    }
}

@Test
public void invalidLoginTest() {
	test = extent.createTest("Invalid Login Test");
	logger.info("Invalid Login test execution started");
	test.info("Attempting to log in with invalid credentials");

	// use clearly invalid credentials
	logpage.login("invalid_user", "invalid_pass");
	try {
		String err = logpage.getLoginErrorText();
		Assert.assertFalse(err.isEmpty(), "Expected an error message for invalid login, but none was shown.");
		test.pass("Invalid login produced error message: " + err);
		logger.info("Invalid Login test passed");
	} catch (AssertionError e) {
		try {
			String screenshotPath = captureScreenshot("invalidLogin_failure");
			test.fail("Invalid login test failed: no error message", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		} catch (IOException ex) {
			ex.printStackTrace();
			test.fail("Failed to capture screenshot: " + ex.getMessage());
		}
		logger.error("Invalid login test failed", e.getMessage());
		throw e;
	} finally {
		extent.flush();
		logger.info("Invalid Login test execution ended");
	}
}
@AfterMethod
public void tearDown()
{
	driver.quit();
}
}
