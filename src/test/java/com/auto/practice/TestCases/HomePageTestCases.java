package com.auto.practice.TestCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.auto.practice.TestBase.TestBase;
import com.auto.practice.TestPages.HomePage;

public class HomePageTestCases extends TestBase
{
	HomePage home;
	public HomePageTestCases()
	{
		super();
	}
	
	@BeforeMethod
	void init()
	{
		initialization();
		home=new HomePage();
	}
	
    @AfterMethod
    void teardown()
    {
    	driver.quit();
    }
    
    @Test
    void verifyloginpageload()
    {
    	home.click();
    	String actual_url=driver.getCurrentUrl();
    	String exp_url="https://automationexercise.com/login";
    	Assert.assertEquals(actual_url, exp_url);
    }
    @Test
    void verifycategoryvisibility()
    {
    	boolean ans=home.categoryvisibility();
    	Assert.assertEquals(true, ans);
    }
}
