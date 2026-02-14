package pomClasses;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import UtilClasses.UtilityClass;

public class Login_Page extends UtilityClass {
	
	WebDriver driver;
	
	@FindBy(xpath="//div[contains(@class,'btn51Btn')]")
	private WebElement LogiButton;
	
	@FindBy(xpath="//input[@id='login_email1']")
	private WebElement email;
	
	@FindBy(xpath="(//div[contains(@class,'btn51Btn')] )[1] ")
	private WebElement ContinueButton;
	
	@FindBy(xpath = "//input[@id='login_password1']")
	private WebElement Password;
	
	@FindBy (xpath="//div[@class='col l12 leps592LoginButton']")
	private WebElement SubmitButton;
	
	@FindBy (xpath = "(//input[@type='number'])[1]")
	private WebElement Pinfield ;
	
	public Login_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	public void ClickOnLoginButton()
	{
		LogiButton.click();
	}
	
	public void enterEmail() throws IOException
	{
		explicitwait(driver , email);
		email.sendKeys(getDataFromPropertyFile("email"));
	}
	
	public void continuButton()
	{
		explicitwait(driver , ContinueButton);
		ContinueButton.click();
	}
	
	
	public void enterPassword() throws IOException
	{
		explicitwait(driver , Password);
		Password.sendKeys(getDataFromPropertyFile("password"));
	}

	public void ClicksubmitButton()
	{
		explicitwait(driver , SubmitButton);
		SubmitButton.click();
	}
	
	public void enterPin() throws IOException, InterruptedException
	{
	
		String pin = getDataFromPropertyFile("pin");
		
		char[] digit = pin.toCharArray();
		
		System.out.println(Arrays.toString(digit));
		
		Thread.sleep(4000);
		
		explicitwait(driver , Pinfield);
		
		List<WebElement> elements = driver.findElements(By.xpath("//input[@type='number']"));
		
		for(int i=0; i<digit.length ;i++)
		{
			elements.get(i).sendKeys(String.valueOf(digit[i]));
		}
				
	}
	
}
