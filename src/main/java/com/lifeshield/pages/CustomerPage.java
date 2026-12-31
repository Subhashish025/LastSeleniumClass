package com.lifeshield.pages;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.Reporter;

import com.lifeshield.base.BasePage;
import com.lifeshield.utilities.ExcellLibrary;

public class CustomerPage extends BasePage
{

	@FindBy(id="c-fn")
	private WebElement firstname;
	
	@FindBy(id="c-ln")
	private WebElement lastname;
	
	@FindBy(id="c-dob")
	private WebElement dob;
	
	@FindBy(id="c-gen")
	private WebElement gender;
	
	@FindBy(id="c-mob")
	private WebElement mobileno;
	
	@FindBy(id="c-mail")
	private WebElement email;
	
	@FindBy(id="c-pan")
	private WebElement Adhar;
	
	@FindBy(id="c-occ")
	private WebElement occupation;
	
	@FindBy(id="c-inc")
	private WebElement income;
	
	@FindBy(id="c-addr")
	private WebElement address;
	
	@FindBy(id="c-note")
	private WebElement AlternateContact;
	
	@FindBy(id="c-submit-btn")
	private WebElement saveCustomer;
	
	@FindBy(xpath = "(//tbody//td)[2]")
	private List<WebElement> customerList;
	
	@FindBy(xpath = "(//strong[text()='Rohan Sharma'])[1]/../../..//div[@class='tabular-nums']")
	private WebElement customerMobilevalidate;
	
	@FindBy(xpath = "(//strong[text()='Rohan Sharma'])[1]/../../..//div[@class='font-mono text-[11px] text-slate-500']")
	private WebElement customerpanvalidate;
	
	@FindBy(id = "toggle-pii")
	private WebElement toggle;
	
	@FindBy(xpath = "(//tbody//td)[5]/span")
	private WebElement kycStatus;
	
	@FindBy(id="c-err")
	private WebElement errormsgvalidate;
	
	@FindBy(xpath="//button[text()='Edit']")
	private WebElement edit;
	
	@FindBy(id="c-err")
	private WebElement errormonnommsgvalidate;
	
	@FindBy(id="c-err")
	private WebElement wrongpangvalidate;
	
	@FindBy(id="c-err")
	private WebElement duplicatemobilePanvalidate;
	
	@FindBy(id="c-err")
	private WebElement belowagevalidate;
	
	@FindBy(id="c-err")
	private WebElement aboveagevalidate;
	
	@FindBy(xpath = "(//tbody//td)[2]")
	private List<WebElement> customerList1;
	
	@FindBy(xpath = "(//tbody//td)[2]")
	private List<WebElement> customerList2;
	
	@FindBy(xpath = "(//button[text()='Delete'])[1]")
	private WebElement delfirstcustomer;
	
	@FindBy(id="confirm-ok")
	private WebElement confirm;
	
	@FindBy(xpath = "(//table//tbody//tr)[1]")
	private List<WebElement> customerList3;
	
	
	public CustomerPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void addCustomers() throws IOException
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 0));
		
		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 1));
		
		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 2));
		
		wait.until(ExpectedConditions.visibilityOf(gender));
		selectVisibleSelectTextFromDropdown(gender, ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 3));
		
		wait.until(ExpectedConditions.visibilityOf(mobileno));
		mobileno.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 4));
		
		wait.until(ExpectedConditions.visibilityOf(email));
		email.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 5));
		
		wait.until(ExpectedConditions.visibilityOf(Adhar));
		Adhar.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 6));
		
		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleSelectTextFromDropdown(occupation, ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 7));
		
		wait.until(ExpectedConditions.visibilityOf(income));
		income.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 8));
		
		wait.until(ExpectedConditions.visibilityOf(address));
		address.sendKeys(ExcellLibrary.getStringDataFromCell("Customer_Onboarding", 1, 9));
		
		wait.until(ExpectedConditions.visibilityOf(AlternateContact));
		AlternateContact.sendKeys("3456278698");
		
		try
		{
		  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
		  saveCustomer.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", saveCustomer);
		}
	}
	
	                                                                            // VALIDATES
	
	public void addCustomerValidate()
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(customerList));
		for(WebElement ele : customerList)
		{
			if(ele.getText().contains("Rohan Sharma"))
				Reporter.log("customer is added",true);
			else
				Reporter.log("customer is not added",true);
		}
	}
	
	public void kycValidate()
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(kycStatus));
//		if(kycStatus.getText().equals("PENDING"))
//			Reporter.log("kyc status of customer is pending after creation",true);
//		else
//			Reporter.log("kyc status of customer is not pending after creation",true);
		
		Assert.assertEquals(kycStatus.getText(),"PENDING","kyc status of customer is not pending after creation");
		Reporter.log("kyc status of customer is pending after creation",true);
		
	}
	
	public void mobilepanmaskValidation()
	{
		wait.until(ExpectedConditions.visibilityOf(customerMobilevalidate));
		if(customerMobilevalidate.getText().contains("XXXXXX"))
			Reporter.log("mobile is masked",true);
		else
			Reporter.log("mobile is not masked",true);
		
		wait.until(ExpectedConditions.visibilityOf(customerpanvalidate));
		if(customerpanvalidate.getText().contains("****"))
			Reporter.log("pan is masked",true);
		else
			Reporter.log("pan is not masked",true);
	}
	
	public void toggleValidation()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(toggle));
			toggle.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", toggle);
		}
		
		if(mobileno.getText().contains("XXXXXX"))
			Reporter.log("mobile still masked after PII toggle click",true);
		else
			Reporter.log("mobile not masked after PII toggle click",true);
	}
	
	
	//**********************************
	
		public void errormessage()
		{
			wait.until(ExpectedConditions.visibilityOf(lastname));
			lastname.clear();
			
			try
			{
			  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			  saveCustomer.click();
			}
			catch(ElementClickInterceptedException e)
			{
				js.executeScript("arguments[0].click()", saveCustomer);
			}
		}
		
		// validate
		
		public void errormssagevalidate()
		{
			wait.until(ExpectedConditions.visibilityOf(errormsgvalidate));
			if(errormsgvalidate.getText().contains("Please fill all mandatory (*) fields."))
				Reporter.log("error msg showed",true);
			else
				Reporter.log("error msg not  showed",true);
		}
		
		//********************************
		
		public void EnterMobileSaveCustomer()
		{
			
			try
			{
			  wait.until(ExpectedConditions.visibilityOf(edit));
			  edit.click();
			}
			catch(ElementClickInterceptedException e)
			{
				js.executeScript("arguments[0].click()", edit);
			}
			
			wait.until(ExpectedConditions.visibilityOf(mobileno));
			mobileno.clear();
			mobileno.sendKeys("5123456789");
			
			try
			{
			  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
			  saveCustomer.click();
			}
			catch(ElementClickInterceptedException e)
			{
				js.executeScript("arguments[0].click()", saveCustomer);
			}
		}
		
		//validate
		
		public void validateEnterMobileSaveCustomer()
		{
			wait.until(ExpectedConditions.visibilityOf(errormonnommsgvalidate));
			if(errormonnommsgvalidate.getText().equals("Mobile must be 10 digits starting with 6–9."))
				Reporter.log("moble no. is wrong",true);
			else
				Reporter.log("moble no. is not wrong",true);
		}
		
		
		//********************************
		
			public void EnterPanSaveCustomer()
			{
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(edit));
				  edit.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", edit);
				}
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.clear();
				mobileno.sendKeys("9811223344");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.clear();
				Adhar.sendKeys("ABC123456F");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
			}
			
			//validate
			
			public void validateEnterpanSaveCustomer()
			{
				wait.until(ExpectedConditions.visibilityOf(wrongpangvalidate));
				if(wrongpangvalidate.getText().equals("PAN must be 10 characters (e.g., ABCDE1234F)."))
					Reporter.log("PAN is incorrect",true);
				else
					Reporter.log("PAN is correct",true);
			}
			
			//**********************************************
			
			public void dublicatepanmob()
			{
				
				
				wait.until(ExpectedConditions.visibilityOf(firstname));
				firstname.sendKeys("Rohan");
				
				wait.until(ExpectedConditions.visibilityOf(lastname));
				lastname.sendKeys("Shama");
				
				wait.until(ExpectedConditions.visibilityOf(dob));
				dob.sendKeys("05-14-1989");
				
				wait.until(ExpectedConditions.visibilityOf(gender));
				selectVisibleSelectTextFromDropdown(gender, "Male");
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.sendKeys("9820112345");
				
				wait.until(ExpectedConditions.visibilityOf(email));
				email.sendKeys("rian65@gmail.com");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.sendKeys("ABCDE1234F");
				
				wait.until(ExpectedConditions.visibilityOf(occupation));
				selectVisibleSelectTextFromDropdown(occupation, "Standard (Salaried / Professional)");
				
				wait.until(ExpectedConditions.visibilityOf(income));
				income.sendKeys("1900000");
				
				wait.until(ExpectedConditions.visibilityOf(address));
				address.sendKeys("Mumbai");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
			}
			
		//// validate 
		//	
			public void validatedublicatepanmob()
			{
				wait.until(ExpectedConditions.visibilityOf(duplicatemobilePanvalidate));
				if(duplicatemobilePanvalidate.getText().equals("Duplicate blocked: PAN or Mobile already exists."))
					Reporter.log("PAN & mobile no. is dublicate",true);
				else
					Reporter.log("PAN & mobile no. is dublicate",true);
			}
			
		//********************************************8
			
			public void anothercustomer()
			{
				
				wait.until(ExpectedConditions.visibilityOf(firstname));
				firstname.clear();
				firstname.sendKeys("Rohit");
				
				wait.until(ExpectedConditions.visibilityOf(lastname));
				lastname.clear();
				lastname.sendKeys("Shaoo");
				
				wait.until(ExpectedConditions.visibilityOf(dob));
				dob.clear();
				dob.sendKeys("09-14-1989");
				
				wait.until(ExpectedConditions.visibilityOf(gender));
				selectVisibleSelectTextFromDropdown(gender, "Male");
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.clear();
				mobileno.sendKeys("9820112233");
				
				wait.until(ExpectedConditions.visibilityOf(email));
				email.clear();
				email.sendKeys("rohit65@gmail.com");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.clear();
				Adhar.sendKeys("XYZAB9876C");
				
				wait.until(ExpectedConditions.visibilityOf(occupation));
				selectVisibleSelectTextFromDropdown(occupation, "Standard (Salaried / Professional)");
				
				wait.until(ExpectedConditions.visibilityOf(income));
				income.clear();
				income.sendKeys("2000000");
				
				wait.until(ExpectedConditions.visibilityOf(address));
				address.clear();
				address.sendKeys("Mumbai");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
			}
		
			
			public void Dob()
			{
				wait.until(ExpectedConditions.visibilityOf(firstname));
				firstname.sendKeys("Rohan");
				
				wait.until(ExpectedConditions.visibilityOf(lastname));
				lastname.sendKeys("Sharma");
				
				wait.until(ExpectedConditions.visibilityOf(dob));
				dob.sendKeys("05-14-2009");
				
				wait.until(ExpectedConditions.visibilityOf(gender));
				selectVisibleSelectTextFromDropdown(gender, "Male");
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.sendKeys("9820112233");
				
				wait.until(ExpectedConditions.visibilityOf(email));
				email.sendKeys("rihan65@gmail.com");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.sendKeys("ABCDE1234F");
				
				wait.until(ExpectedConditions.visibilityOf(occupation));
				selectVisibleSelectTextFromDropdown(occupation, "Standard (Salaried / Professional)");
				
				wait.until(ExpectedConditions.visibilityOf(income));
				income.sendKeys("1800000");
				
				wait.until(ExpectedConditions.visibilityOf(address));
				address.sendKeys("Mumbai, MH");
				
				wait.until(ExpectedConditions.visibilityOf(AlternateContact));
				AlternateContact.sendKeys("3456278698");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
				
				
			}
			
			// validate
			
			public void Dobvalidate()
			{
				wait.until(ExpectedConditions.visibilityOf(belowagevalidate));
				if(belowagevalidate.getText().contains("Applicant age (17) must be between 18 and 80 years."))
					Reporter.log("below 17 can't be customer",true);
				else
					Reporter.log("below 17 can be customer",true);
			}
			
			//--------------------------------------------------------------------------
			
			public void Dob1()
			{
				wait.until(ExpectedConditions.visibilityOf(firstname));
				firstname.clear();
				firstname.sendKeys("Rohan");
				
				wait.until(ExpectedConditions.visibilityOf(lastname));
				lastname.clear();
				lastname.sendKeys("Sharma");
				
				wait.until(ExpectedConditions.visibilityOf(dob));
				dob.sendKeys("06-14-1945");
				
				wait.until(ExpectedConditions.visibilityOf(gender));
				selectVisibleSelectTextFromDropdown(gender, "Male");
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.sendKeys("9820112238");
				
				wait.until(ExpectedConditions.visibilityOf(email));
				email.sendKeys("rihan65@gmail.com");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.sendKeys("ABCDE1264F");
				
				wait.until(ExpectedConditions.visibilityOf(occupation));
				selectVisibleSelectTextFromDropdown(occupation, "Standard (Salaried / Professional)");
				
				wait.until(ExpectedConditions.visibilityOf(income));
				income.clear();
				income.sendKeys("1800000");
				
				wait.until(ExpectedConditions.visibilityOf(address));
				address.sendKeys("Mumbai, MH");
				
				wait.until(ExpectedConditions.visibilityOf(AlternateContact));
				AlternateContact.sendKeys("3456278698");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
				
				
			}
			
			// validate
			
			public void Dobvalidate1()
			{
				wait.until(ExpectedConditions.visibilityOf(aboveagevalidate));
				if(aboveagevalidate.getText().contains("Applicant age (81) must be between 18 and 80 years."))
					Reporter.log("above 80 can't be customer",true);
				else
					Reporter.log("above 80 can be customer",true);
			}
			
			//--------------------------------------------------------------------------------
			
			
			public void Dob2()
			{
				wait.until(ExpectedConditions.visibilityOf(firstname));
				firstname.clear();
				firstname.sendKeys("Rohan");
				
				wait.until(ExpectedConditions.visibilityOf(lastname));
				lastname.clear();
				lastname.sendKeys("Sharma");
				
				wait.until(ExpectedConditions.visibilityOf(dob));
				dob.sendKeys("06-14-1946");
				
				wait.until(ExpectedConditions.visibilityOf(gender));
				selectVisibleSelectTextFromDropdown(gender, "Male");
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.sendKeys("9820112239");
				
				wait.until(ExpectedConditions.visibilityOf(email));
				email.sendKeys("rihan65@gmail.com");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.sendKeys("ABCDE1236F");
				
				wait.until(ExpectedConditions.visibilityOf(occupation));
				selectVisibleSelectTextFromDropdown(occupation, "Standard (Salaried / Professional)");
				
				wait.until(ExpectedConditions.visibilityOf(income));
				income.clear();
				income.sendKeys("1800000");
				
				wait.until(ExpectedConditions.visibilityOf(address));
				address.sendKeys("Mumbai, MH");
				
				wait.until(ExpectedConditions.visibilityOf(AlternateContact));
				AlternateContact.sendKeys("3456278698");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
				
				
			}
			
			// validate
			
			public void Dobvalidate2()
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(customerList1));
				for(WebElement ele : customerList1)
				{
					if(ele.getText().contains("Rohan Sharma"))
						Reporter.log("age 80 can be customer",true);
					else
						Reporter.log("age 80 can't be customer",true);
				}
			}
			
			//-------------------------------------------------------------------------
			
			
			public void Dob3()
			{
				wait.until(ExpectedConditions.visibilityOf(firstname));
				firstname.clear();
				firstname.sendKeys("Roha");
				
				wait.until(ExpectedConditions.visibilityOf(lastname));
				lastname.clear();
				lastname.sendKeys("Sharma");
				
				wait.until(ExpectedConditions.visibilityOf(dob));
				dob.clear();
				dob.sendKeys("06-14-2008");
				
				wait.until(ExpectedConditions.visibilityOf(gender));
				selectVisibleSelectTextFromDropdown(gender, "Male");
				
				wait.until(ExpectedConditions.visibilityOf(mobileno));
				mobileno.sendKeys("9820112232");
				
				wait.until(ExpectedConditions.visibilityOf(email));
				email.sendKeys("rihan65@gmail.com");
				
				wait.until(ExpectedConditions.visibilityOf(Adhar));
				Adhar.sendKeys("ABCDE1235F");
				
				wait.until(ExpectedConditions.visibilityOf(occupation));
				selectVisibleSelectTextFromDropdown(occupation, "Standard (Salaried / Professional)");
				
				wait.until(ExpectedConditions.visibilityOf(income));
				income.clear();
				income.sendKeys("1800000");
				
				wait.until(ExpectedConditions.visibilityOf(address));
				address.sendKeys("Mumbai, MH");
				
				wait.until(ExpectedConditions.visibilityOf(AlternateContact));
				AlternateContact.sendKeys("3456278698");
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(saveCustomer));
				  saveCustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", saveCustomer);
				}
				
				
			}
			
			// validate
			
			public void Dobvalidate3()
			{
				wait.until(ExpectedConditions.visibilityOfAllElements(customerList2));
				for(WebElement ele : customerList2)
				{
					if(ele.getText().contains("Roha Sharma"))
						Reporter.log("age 18 can be customer",true);
					else
						Reporter.log("age 18 can't be customer",true);
				}
			}
			
			//-------------------------------------------------------
			
			public void deletecustomer()
			{
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(delfirstcustomer));
				  delfirstcustomer.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()", delfirstcustomer);
				}
				
				try
				{
				  wait.until(ExpectedConditions.visibilityOf(confirm));
				  confirm.click();
				}
				catch(ElementClickInterceptedException e)
				{
					js.executeScript("arguments[0].click()",confirm);
				}
			}
			
			//validate
			
			public void validatedelcustomer()
			{
					wait.until(ExpectedConditions.visibilityOfAllElements(customerList3));
					for(WebElement ele : customerList3)
					{
						if(ele.getText().contains("Roha Sharma"))
							Reporter.log("customer is deleted",true);
						else
							Reporter.log("customer is not deleted",true);
					}
			}
			
			
			
		
}
