package com.lifeshield.testcases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_001_addCustomer extends BaseTest {

	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}

	@Test(priority=2)
	public void adcustomer() throws IOException
	{

		CustomerPage customer=new CustomerPage(driver);
		customer.addCustomers();
	}

	//	@Test(priority=3)
	//	public void  customervalidates()
	//	{
	//		CustomerPage customer=new CustomerPage(driver);
	//		customer.addCustomerValidate();
	//		customer.kycValidate();
	//		customer.mobilepanmaskValidation();
	//		customer.toggleValidation();
	//	}

}