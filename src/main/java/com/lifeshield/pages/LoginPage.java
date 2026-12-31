package com.lifeshield.pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.lifeshield.base.BasePage;


public class LoginPage extends BasePage{

	@FindBy(xpath="//button[text()='Insurance Advisor (IRDAI IC-38)']")
	private WebElement InsuranceAdvisor;
	
	@FindBy(xpath="//button[text()='KYC & AML Compliance Analyst']")
	private WebElement KYC;
	
	@FindBy(xpath="//button[text()='Medical Underwriter']")
	private WebElement MedicalUnderwriter;
	
	@FindBy(xpath="//button[text()='Policy Servicing & Billing']")
	private WebElement PolicyServicing;
	
	@FindBy(xpath="//button[text()='Claims Examiner (Maker)']")
	private WebElement ClaimsExaminer;
	
	@FindBy(xpath="//button[text()='Compliance Checker & Grievance']")
	private WebElement ComplianceChecker;
	
	@FindBy(xpath="//button[text()='System Administrator']")
	private WebElement SystemAdministrator;
	
	@FindBy(xpath="//button[text()='Customer (Policyholder))']")
	private WebElement CustomerPolicyholder;
	
	@FindBy(id="login-email")
	private WebElement loginemail;
	
	@FindBy(id="login-pass")
	private WebElement loginpass;
	
	@FindBy(id="remember-cred")
	private WebElement checkbox;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement submit;

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void ClickOnInsuranceAdvisor()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(InsuranceAdvisor));
			InsuranceAdvisor.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", InsuranceAdvisor);
		}
	}
	
	public void ClickOnKYC()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(KYC));
			KYC.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", KYC);
		}
	}
	
	public void ClickOnMedicalUnderwriter()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(MedicalUnderwriter));
			MedicalUnderwriter.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", MedicalUnderwriter);
		}
	}
	
	public void ClickOnPolicyServicing()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(PolicyServicing));
			PolicyServicing.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", PolicyServicing);
		}
	}
	
	public void ClickOnClaimsExaminer()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(ClaimsExaminer));
			ClaimsExaminer.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", ClaimsExaminer);
		}
	}
	
	public void ClickOnComplianceChecker()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(ComplianceChecker));
			ComplianceChecker.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", ComplianceChecker);
		}
	}
	
	public void ClickOnSystemAdministrator()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(SystemAdministrator));
			SystemAdministrator.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", SystemAdministrator);
		}
	}
	
	public void ClickOnCustomerPolicyholder()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(CustomerPolicyholder));
			CustomerPolicyholder.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", CustomerPolicyholder);
		}
	}
	
	public void login()
	{
		wait.until(ExpectedConditions.visibilityOf(loginemail));
		loginemail.clear();
		loginemail.sendKeys(properties.getProperty("username(InsuranceAdviser)"));
//		loginemail.sendKeys("advisor@lifeshieldindia.in");
		
		wait.until(ExpectedConditions.visibilityOf(loginpass));
		loginpass.clear();
		loginpass.sendKeys(properties.getProperty("password(InsuranceAdviser)"));
//		loginpass.sendKeys("Adv#2026");
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(checkbox));
			checkbox.click();
			
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", checkbox);
		}
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(submit));
			submit.click();
			
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", submit);
		}
	}
	
	
	public void login2()
	{
		wait.until(ExpectedConditions.visibilityOf(loginemail));
		loginemail.clear();
		loginemail.sendKeys(properties.getProperty("username(KYC&AMLComplianceAnalyst)"));
//		loginemail.sendKeys("kyc@lifeshieldindia.in");
		
		wait.until(ExpectedConditions.visibilityOf(loginpass));
		loginpass.clear();
		loginemail.sendKeys(properties.getProperty("password(KYC&AMLComplianceAnalyst)"));
//		loginpass.sendKeys("Kyc#2026");
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(checkbox));
			checkbox.click();
			
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", checkbox);
		}
		
		try
		{
			wait.until(ExpectedConditions.visibilityOf(submit));
			submit.click();
			
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", submit);
		}
	}
}
