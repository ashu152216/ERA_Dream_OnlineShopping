package com.auto.practice.TestCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.auto.practice.TestBase.TestBase;
import com.auto.practice.TestPages.DashboardPage;
import com.auto.practice.TestPages.HomePage;
import com.auto.practice.TestPages.LoginPage;
import com.auto.practice.utilities.DATAprovider;

public class LoginPageTestCases extends TestBase
{
	HomePage home;
	LoginPage login;
	DashboardPage dash;
	public LoginPageTestCases()
	{
		super();
	}
	
	@BeforeMethod
	void init()
	{
		initialization();
		home=new HomePage();
		login=new LoginPage();
		dash=new DashboardPage();
	}
	
	@AfterMethod
	void teardown()
	{
		driver.quit();
	}
	@Test
	void Verify_user_loggedin()
	{
		home.click();
		login.enterusername("ashvinikachwe@gmail.com");
		login.enterpassword("123");
		login.loginclick();
	    String name=dash.loggedinuser();
		Assert.assertEquals(name, "ashvini");
	}
	
	@Test(dataProvider = "loginData",dataProviderClass = DATAprovider.class)
	void Verify_Excel_loggedin(String user,String psw)
	{
		home.click();
		login.enterusername(user);
		login.enterpassword(psw);
		login.loginclick();
	    String name=dash.loggedinuser();
		Assert.assertEquals(name, "ashvini");
	}

	
		
	}
  

