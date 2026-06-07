package com.qa.tests;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.qa.base.BasePage;
import com.qa.pages.LoginPage;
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
@AfterMethod
public void tearDown()
{
	driver.quit();
}
}
