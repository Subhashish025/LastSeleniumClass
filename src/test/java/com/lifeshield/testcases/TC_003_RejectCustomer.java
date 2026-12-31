package com.lifeshield.testcases;


import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerPage;
import com.lifeshield.pages.LoginPage;

public class TC_003_RejectCustomer extends BaseTest {
	
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.ClickOnInsuranceAdvisor();
		loginpage.login();
	}

	@Test(priority=2)
	public void errorcustomer()
	{	
		CustomerPage customer=new CustomerPage(driver);
		customer.errormessage();
		customer.errormssagevalidate();
	}

}
