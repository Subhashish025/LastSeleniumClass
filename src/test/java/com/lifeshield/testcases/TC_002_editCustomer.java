package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage_Edit;
import com.lifeshield.pages.LoginPage;

public class TC_002_editCustomer extends BaseTest{
	
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}

	@Test(priority=2)
	public void adcustomer()
	{	
		CustomerPage_Edit customer1=new CustomerPage_Edit(driver);
		customer1.addCustomers();
	}
	
	@Test(priority=3)
	public void editfilds()
	{
		CustomerPage_Edit customer1=new CustomerPage_Edit(driver);
		customer1.editCustomers();
	}
	
	@Test(priority=4)
	public void editverify()
	{
		CustomerPage_Edit customer1=new CustomerPage_Edit(driver);
		customer1.verifyreset_pwd_Validate();
	}
	
	@Test(priority=5)
	public void reset()
	{
		CustomerPage_Edit customer1=new CustomerPage_Edit(driver);
		customer1.UpdateCustomer();
		customer1.verifyreset_Validate();
		customer1.occupationValidate();
		customer1.searchCustomer();
	}
	
	
}
