package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_005_Validateage extends BaseTest 
{
	
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}
	
	@Test(priority=2)
	public void dobvalidate1()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.Dob();
		customer.Dobvalidate();
	}
	
	@Test(priority=3)
	public void dobvalidate2()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.Dob1();
		customer.Dobvalidate1();
	}
	
	@Test(priority=3)
	public void dobvalidate3()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.Dob2();
		customer.Dobvalidate2();
	}
	
	@Test(priority=4)
	public void dobvalidate4()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.Dob3();
		customer.Dobvalidate3();
	}

}
