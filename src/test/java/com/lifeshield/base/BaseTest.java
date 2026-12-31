package com.lifeshield.base;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest extends BasePage
{

	@BeforeClass
	public  void setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(properties.getProperty("url"));
	}

	@AfterClass
	public  void teardown()
	{
//		driver.quit();
	}
}