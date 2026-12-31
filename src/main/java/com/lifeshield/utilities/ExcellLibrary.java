package com.lifeshield.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcellLibrary 
{

	//	public static  String getStringDataFromCell(String sheet, int row, int cell) throws IOException
	//	{
	//		
	//		FileInputStream fis = new FileInputStream("./testdata/Demo.xlsx");
	//		Workbook wb = new XSSFWorkbook(fis);
	//		String data=wb.getSheet("demo").getRow(row).getCell(cell).getStringCellValue();
	//		return data;
	//	}
	//	
	//	public static  double getNumericDataFromCell(String sheet, int row, int cell) throws IOException
	//	{
	//		
	//		FileInputStream fis = new FileInputStream("./testdata/Demo.xlsx");
	//		Workbook wb = new XSSFWorkbook(fis);
	//		double data=wb.getSheet("demo").getRow(row).getCell(cell).getNumericCellValue();
	//		return data;
	//	}
	//	
	//	public static  boolean getBooleanDataFromCell(String sheet, int row, int cell) throws IOException
	//	{
	//		
	//		FileInputStream fis = new FileInputStream("./testdata/Demo.xlsx");
	//		Workbook wb = new XSSFWorkbook(fis);
	//		boolean data=wb.getSheet("demo").getRow(row).getCell(cell).getBooleanCellValue();
	//		return data;
	//	}
	//	
	//	public static  Date getDateDataFromCell(String sheet, int row, int cell) throws IOException
	//	{
	//		
	//		FileInputStream fis = new FileInputStream("./testdata/Demo.xlsx");
	//		Workbook wb = new XSSFWorkbook(fis);
	//		Date data=wb.getSheet("demo").getRow(row).getCell(cell).getDateCellValue();
	//		return data;
	//	}



	static String excel_path = "./src/test/resources/testdata/LifeShield_India_Selenium_TestData (1).xlsx";
	private static FileInputStream fis;
	private static Workbook wb;

	public static String getStringDataFromCell(String sheet, int row, int cell) throws IOException {
		fis = new FileInputStream(excel_path);
		wb = new XSSFWorkbook(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		wb.close();
		fis.close();
		return data;
	}
}