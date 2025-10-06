package com.auto.practice.TestPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.auto.practice.TestBase.TestBase;

public class LoginPage extends TestBase
{
	public LoginPage()
	{
		super();
		PageFactory.initElements(driver, this);
	}
     
	@FindBy(xpath ="//input[@placeholder='Password']") 
	WebElement password;
	
	   
	@FindBy(xpath ="//input[@data-qa='login-email']")
	WebElement userid;
		
	@FindBy(xpath ="//button[normalize-space()='Login']")
	WebElement loginbutton;
	
	
	public void enterusername(String uname)
	{
		userid.sendKeys(uname);
	}
	
	public void enterpassword(String psw)
	{
		password.sendKeys(psw);
	}
	
	
	public void loginclick()
	{
		loginbutton.click();
	}
	


}
