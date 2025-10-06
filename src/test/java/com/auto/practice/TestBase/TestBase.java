package com.auto.practice.TestBase;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class TestBase
{
	public static Properties prop;
	public static WebDriver driver;
	
	
	public TestBase()
	{
		try
		{
			prop=new Properties();
			FileInputStream fis=new FileInputStream("E:\\Java 17 Workspace\\com.autom.dreamERA\\src\\main\\java\\com\\autom\\dreamERA\\config\\config.properties");
			prop.load(fis);
		}catch(Exception e)
		{
			System.out.println(e);
		}
	}
	@Test
	public void initialization()
	{
		String browsername=prop.getProperty("browser");
		System.out.println(browsername);
		
		if(browsername.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else
		{
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(prop.getProperty("url"));
		driver.get(prop.getProperty("url"));
		
		
	}
	
  
}

	

