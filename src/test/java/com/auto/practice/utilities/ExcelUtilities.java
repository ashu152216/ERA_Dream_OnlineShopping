package com.auto.practice.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelUtilities
{
	public FileInputStream fis;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	
	String path;
	public ExcelUtilities(String path)
	{
		this.path=path;
	}
	
	public int getrowcount(String sheetname) throws IOException
	{
		fis=new FileInputStream(path);
		workbook=new XSSFWorkbook();
		sheet=workbook.getSheet(sheetname);
		int rowcount=sheet.getLastRowNum();
		workbook.close();
		fis.close();
		return rowcount;
		
	}
	
	
	public int getcellcount(String sheetname,int rownum) throws IOException
	{
		fis=new FileInputStream(path);
		workbook=new XSSFWorkbook();
		sheet=workbook.getSheet(sheetname);
		row=sheet.getRow(rownum);
		int cellcount=row.getLastCellNum();
		workbook.close();
		fis.close();
		return cellcount;
	}
	

	public String getcellData(String Sheetname, int rownum , int cellnum) throws IOException {
		
		fis=new FileInputStream(path);
		workbook=new XSSFWorkbook();
		sheet=workbook.getSheet(Sheetname);
		row=sheet.getRow(rownum);
		cell=row.getCell(cellnum);
		
		DataFormatter formatter=new DataFormatter();
		
		String Data=formatter.formatCellValue(cell);
		
		workbook.close();
		fis.close();
		return Data;
	}

	
	}
	


