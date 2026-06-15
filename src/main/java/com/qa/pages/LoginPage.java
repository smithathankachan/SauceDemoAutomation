package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.BasePage;

public class LoginPage extends BasePage{
	public LoginPage()
	{
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement loginBtn;
    
	@FindBy(css = "[data-test='error']")
	WebElement loginError;
	
	
	public void login(String un,String pwd)
	{
		username.sendKeys(un);
		password.sendKeys(pwd);
		loginBtn.click();
	}

	public String getLoginErrorText()
	{
		try {
			return loginError.getText();
		} catch (Exception e) {
			return "";
		}
	}
	

}
