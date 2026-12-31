package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_005_BlockduplicatemobilePan extends BaseTest {
	
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}

	@Test(priority=2)
	public void dupcustomer()
	{	
		CustomerPage customer=new CustomerPage(driver);
		customer.dublicatepanmob();
		customer.validatedublicatepanmob();
		customer.anothercustomer();
	}
	
	@Test(priority=3)
	public void validatedupcustomer()
	{	
		CustomerPage customer=new CustomerPage(driver);
		customer.validatedublicatepanmob();
		customer.anothercustomer();
	}
	
	@Test(priority=4)
	public void addnewcustomer()
	{	
		CustomerPage customer=new CustomerPage(driver);
		customer.anothercustomer();
	}

}
