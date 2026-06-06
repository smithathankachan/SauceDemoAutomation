package com.qa.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.BasePage;
import com.qa.pages.LoginPage;

public class LoginTest extends BasePage{
LoginPage log;
@BeforeMethod
public void setup()
{
	initialization();

	log=new LoginPage();
}
@Test
public void loginTest()
{
	log.login(p.getProperty("username"), p.getProperty("password"));
	if(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
	{
		System.out.println("Login is successful");
	}
	else
	{
		System.out.println("Login is not successful");
	}
}
@AfterMethod
public void tearDown()
{
	driver.quit();
}
}
