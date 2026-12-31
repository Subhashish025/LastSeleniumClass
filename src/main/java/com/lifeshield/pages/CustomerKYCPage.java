package com.lifeshield.pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.lifeshield.base.BasePage;


public class CustomerKYCPage extends BasePage
{
	
	@FindBy(id="kyc-cid")
	private WebElement customer;
	
	@FindBy(id="kyc-dtype")
	private WebElement VerificationDocumentType;
	
	@FindBy(id="kyc-ref")
	private WebElement DocumentTraceReference;
	
	@FindBy(id="kyc-status")
	private WebElement VerificationDecision;
	
	@FindBy(xpath="(//input[@type='radio'])[1]")
	private WebElement checkbox1;
	
	@FindBy(xpath="(//input[@type='radio'])[2]")
	private WebElement checkbox2;
	
	@FindBy(id="kyc-itr")
	private WebElement ITRfileupload;
	
	@FindBy(id="kyc-form16")
	private WebElement form16ITRfileupload;
	
	@FindBy(id="kyc-note")
	private WebElement SanctionsWatchlistRemarks;
	
	@FindBy(xpath="//button[text()='Verify via NSDL PAN & CKYC API']")
	private WebElement VerifyviaNSDLPANCKYCAPI;
	
	@FindBy(xpath="//button[text()='Submit Screening']")
	private WebElement SubmitScreening;
	
	public CustomerKYCPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void verifyCustomers()
	{
		
		
		
		
		wait.until(ExpectedConditions.visibilityOf(VerificationDocumentType));
		selectVisibleSelectTextFromDropdown(VerificationDocumentType, "Permanent Account Number (PAN)");
		
		wait.until(ExpectedConditions.visibilityOf(DocumentTraceReference));
		DocumentTraceReference.sendKeys("CKYC-PEP-101");
		
		wait.until(ExpectedConditions.visibilityOf(VerificationDecision));
		selectVisibleSelectTextFromDropdown(VerificationDecision, "Pending");
		
		try
		{
		  wait.until(ExpectedConditions.visibilityOf(checkbox2));
		  checkbox2.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", checkbox2);
		}
		
		try
		{
		  wait.until(ExpectedConditions.visibilityOf(ITRfileupload));
		  ITRfileupload.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", ITRfileupload);
		}
		
		wait.until(ExpectedConditions.visibilityOf(SanctionsWatchlistRemarks));
		SanctionsWatchlistRemarks.sendKeys("fcdfyfy ygyuvtycyf fcfyug vfyvuvftcxdc");
		
		try
		{
		  wait.until(ExpectedConditions.visibilityOf(SubmitScreening));
		  SubmitScreening.click();
		}
		catch(ElementClickInterceptedException e)
		{
			js.executeScript("arguments[0].click()", SubmitScreening);
		}
		
		
	}

}
