package TestClasses;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import BaseClasses.BaseClass;
import pomClasses.Fund_Page;
import pomClasses.Home_Page;
import pomClasses.Login_Page;

public class VerifyUserCandAddFundTOAccount {
	
	WebDriver driver ;
	Login_Page lp;
	Home_Page hp;
	Fund_Page fp;
	
	ExtentHtmlReporter htmlReport;
	ExtentReports report;
	ExtentTest test ;
	
	@Parameters("browser")
	
	
	@BeforeClass
	public void beforeclass(String bname)
	{
	    htmlReport = new ExtentHtmlReporter("ExtentReport.html");
		 report = new ExtentReports() ;
		report.attachReporter(htmlReport);

		test = report.createTest("VerifyUserCandAddFundTOAccount");
		
		driver = BaseClass.getDriver(bname);
	}
	
	
	@BeforeMethod
	public void beforemethod()
	{
		lp = new Login_Page(driver);
	    hp = new Home_Page(driver);
	    fp = new Fund_Page(driver);
	}
	
	
	@Test
	public void verifyUserCanLogin() throws IOException, InterruptedException
	{
		lp.ClickOnLoginButton();
		lp.enterEmail();
		lp.continuButton();
		lp.enterPassword();
		lp.ClicksubmitButton();
		lp.enterPin();
		
		Thread.sleep(2000);
		
		hp.ClickonprofileIcon();
		
		Assert.assertTrue(hp.VerifyUser());
	}
	
	@Test
	public void verifyUserCanOpenFundPage()
	{   
		hp.clickOnfundButton();
		
		Assert.assertTrue(fp.verifyFundPageLoaded());
	}
	
	@Test
	public void VerifyUserCanParticularAmount()
	{
		
		Assert.assertTrue(fp.enterDepositAmount());
		
		fp.clickonMoreButton();
	}
	
	
	@AfterMethod
	public void aftermethod(ITestResult result) throws IOException
	{
		if(result.getStatus() == ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "Test is passed " + result.getName());
		}
		else
		{
			String path = hp.getScreenshot(driver, result.getName());
			test.log(Status.FAIL, "Test is failed " + result.getName(), MediaEntityBuilder.createScreenCaptureFromPath(path).build());
		}
	}
	
	
	@AfterClass
	public void afterclass()
	{
		report.flush();
	}

	
}
