package com.auto.practice.TestPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.auto.practice.TestBase.TestBase;

public class DashboardPage extends TestBase
{
	DashboardPage dash;
	
	public DashboardPage()
	{
		super();
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//b[normalize-space()='ashvini']")
	WebElement user;
	
	public String loggedinuser()
	{
		String logUser=user.getText();
		return logUser;
		
	}
	
	
 
}
