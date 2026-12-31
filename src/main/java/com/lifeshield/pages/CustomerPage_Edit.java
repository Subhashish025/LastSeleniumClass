package com.lifeshield.pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Reporter;

import com.lifeshield.base.BasePage;

public class CustomerPage_Edit extends BasePage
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
	
	@FindBy(xpath="//button[text()='Edit']")
	private WebElement edit;
	
	@FindBy(id="c-cancel-btn")
	private WebElement Cancel_Edit;
	
	@FindBy(xpath = "((//tbody//td)[4]/div)[1]")
	private WebElement verifyreset_pwd_Validate;
	
	@FindBy(id="c-submit-btn")
	private WebElement UpdateCustomer;
	
	@FindBy(xpath="(//tbody//td)//div[text()='₹24,00,000']")
	private WebElement verifyreset_Validate;
	
	@FindBy(xpath="//option[@value='Hazardous']")
	private WebElement occupationValidate;
	
	@FindBy(id="c-search")
	private WebElement search;
	
	
	public CustomerPage_Edit(WebDriver driver)
	{
		super(driver);
	}
	
	public void addCustomers()
	{
		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.sendKeys("Rohan");
		
		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.sendKeys("Sharma");
		
		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.sendKeys("05-14-1988");
		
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
	
	public void editCustomers()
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
		
		wait.until(ExpectedConditions.visibilityOf(income));
		income.sendKeys("2400000");
		
		try
		{
		  wait.until(ExpectedConditions.visibilityOf(Cancel_Edit));
		  Cancel_Edit.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", Cancel_Edit);
		}
	}

// VALIDATE 1
	
	public void verifyreset_pwd_Validate()
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(income));
		if(income.getText().equals("2400000"))
			Reporter.log("income is not reset",true);	
		else
			Reporter.log("income is reset",true);	
	}
	
	
	public void UpdateCustomer()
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
		
		wait.until(ExpectedConditions.visibilityOf(income));
		income.clear();
		income.sendKeys("2400000");
		
		wait.until(ExpectedConditions.visibilityOf(occupation));
		selectVisibleSelectTextFromDropdown(occupation, "Hazardous (+15% Occupation Loading)");
		
		try
		{
		  wait.until(ExpectedConditions.visibilityOf(UpdateCustomer));
		  UpdateCustomer.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", UpdateCustomer);
		}
	}
	
	
	// VALIDATE 2
	
		public void verifyreset_Validate()
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(income));
			if(firstname.getAttribute("value").isEmpty() && lastname.getAttribute("value").isEmpty() && mobileno.getAttribute("value").isEmpty()
			        && email.getAttribute("value").isEmpty() && Adhar.getAttribute("value").isEmpty() && income.getAttribute("value").isEmpty()
			        && address.getAttribute("value").isEmpty())
				    Reporter.log("reset successful",true);	
			    else
			    	Reporter.log("reset unsuccessful",true);	
		}
		
		public void occupationValidate()
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(occupation));
			if(occupation.getAttribute("value").equals("2400000") &&
			        getFirstSelectedOptionFromDropdown(occupation).getText().equals("Hazardous (+15% Occupation Loading)"))
				Reporter.log("annual income and occupation risk class updated successfully",true);	
			else
				Reporter.log("annual income and occupation risk class not updated successfully",true);	
		}
//	
//		public void search()
//		{
//			wait.until(ExpectedConditions.visibilityOf(search));
//			search.sendKeys("Rohan Sharma");
//			if(search.getText().equals("Rohan Sharma"))
//				System.out.println("search of customer successful");
//			else
//				System.out.println("search of customer not successful");
//		}
		
		public void searchCustomer() {
		    wait.until(ExpectedConditions.visibilityOf(search));
		    search.sendKeys("ABCDE1234F");
		    if (search.getText().equals("ABCDE****F")) {
		    	Reporter.log("search of customer successful",true);		        
		    } else {
		    	Reporter.log("search of customer not successful",true);
		    }
		}
	
		
}
