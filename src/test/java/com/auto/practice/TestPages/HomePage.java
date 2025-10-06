package com.auto.practice.TestPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.auto.practice.TestBase.TestBase;

public class HomePage extends TestBase
{
	public HomePage()
	{
		super();
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//a[normalize-space()='Signup / Login']")
	WebElement loginlink;
	
	@FindBy(xpath = "//h2[normalize-space()='Category']")
	WebElement category;
	
	 public void click()
	{
		loginlink.click();
	}
	 
	 public boolean categoryvisibility()
	 {
		 boolean status =category.isDisplayed();
		return status;
		 
	 }
 
}
