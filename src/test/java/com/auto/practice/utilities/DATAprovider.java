package com.auto.practice.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DATAprovider
{
	@DataProvider(name="loginData")
	public String[][] getdata() throws IOException
	{
		String path="C:\\Users\\Dell\\Desktop\\ExcelDataProvider.xlsx";
		ExcelUtilities e=new ExcelUtilities(path);
		int totalrows=e.getrowcount("Sheet1");
		int totalcols=e.getcellcount("Sheet1",1);
		
		String Logindata[][]=new String[totalrows][totalcols];
		
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=1;j<=totalcols-1;j++)
			{
				String Logindata1[][]=new String[totalrows][totalcols];
			}
		}
		return Logindata;
		
	}	
	
}
