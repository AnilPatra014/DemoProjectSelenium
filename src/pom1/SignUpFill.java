package pom1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpFill {
	
	@FindBy(xpath="//div[.='Professional']")
	private WebElement SignUpFillButton;
	
	@FindBy(xpath="//input[@class='MuiInputBase-input MuiOutlinedInput-input css-1x5jdmq']")
	private WebElement EmailtextField;
	
	
	@FindBy(xpath="//div[@class='!w-full !h-full flex items-center justify-center']")
	private WebElement Googlessobutton;
	
	
	@FindBy(xpath="//button[.='Continue']")
	private WebElement SignUpContinueButton;
	
	@FindBy(xpath="//span[.='Login']")
	private WebElement LoginButton;
	
	
	public SignUpFill(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
	public void professionall()
	{
		SignUpFillButton.click();
	}
	
	public void continueSingUp() {
		EmailtextField.sendKeys("sapanaa132@gmail.com");
		SignUpContinueButton.click();
	}
	
	public void LoginButtonClick() {
		LoginButton.click();
	}
		
		
		
		
	}
	
	
	


