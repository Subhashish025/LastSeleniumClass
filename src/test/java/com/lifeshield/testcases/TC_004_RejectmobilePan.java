package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_004_RejectmobilePan extends BaseTest {
	
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}

	@Test(priority=2)
	public void enterdata()
	{	
		CustomerPage customer=new CustomerPage(driver);
		customer.EnterMobileSaveCustomer();
	}
	
	@Test(priority=3)
	public void validatemobilepan()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.validateEnterMobileSaveCustomer();
	}
	
	@Test(priority=4)
	public void savecustomer()
	{
		CustomerPage customer=new CustomerPage(driver);
		customer.EnterPanSaveCustomer();
		customer.validateEnterpanSaveCustomer();
	}

}
