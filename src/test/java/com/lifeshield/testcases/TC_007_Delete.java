package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_007_Delete extends BaseTest 
{
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}
	
	@Test(priority=2)
	public void addcustomers()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.Dob2();
		customer.Dob3();
	}
	
	@Test(priority=3)
	public void Delete()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.deletecustomer();
		customer.validatedelcustomer();
	}

}
