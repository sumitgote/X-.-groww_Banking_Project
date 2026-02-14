package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import UtilClasses.UtilityClass;

public class Fund_Page extends UtilityClass{
	
	WebDriver driver;
	
	@FindBy(xpath="//div[text()='Balance available']")
	private WebElement fundAvelebalText;
	
	
	@FindBy (xpath ="//input[@id='wrs445Amount']")
	private WebElement amountInputfield;
	
	@FindBy (xpath ="//div[text()='More Options']")
	private WebElement moreOption;
	
	
	
	
	
	
	public Fund_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	public boolean verifyFundPageLoaded()
	{
		WebElement element =  explicitwait(driver, fundAvelebalText );
		
		String text = element.getText().trim();
		
		String dataFromExcel = "Balance available";
		if(text.equals(dataFromExcel))
		{
			return true;
		}
		
		return false;
	}
	
	public boolean enterDepositAmount()
	{
		amountInputfield.clear();
		
		String amountToEnter = "500" ;
		
		amountInputfield.sendKeys(amountToEnter);
		
		String getEnterAmount = amountInputfield.getText();
		
		System.out.println(getEnterAmount);
		
		if(amountToEnter.equals(getEnterAmount))
		{
			return true;
		}
		
		return false;
	}
	
	public void clickonMoreButton()
	{
		explicitwait(driver, moreOption );
		
		moreOption.click();
	}

	
}
