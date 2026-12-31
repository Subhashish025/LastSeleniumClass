package com.lifeshield.testcases;

import org.testng.annotations.Test;

import com.lifeshield.base.BaseTest;
import com.lifeshield.pages.CustomerKYCPage;
import com.lifeshield.pages.LoginPage;

public class TC_020_verifycostumer extends BaseTest 
{
	@Test(priority=1)
	public void logionOnInsuranceAdvisor()
	{
		
		LoginPage loginpage2=new LoginPage(driver);
		loginpage2.ClickOnKYC();
		loginpage2.login2();
	}
	
	@Test(priority=2)
	public void verifyinputcustomers()
	{
		CustomerKYCPage customerverify=new CustomerKYCPage(driver);
		customerverify.verifyCustomers();
	}

}
