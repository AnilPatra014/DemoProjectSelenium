package pom1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OtpVerificationfield {
	
	
	public WebDriver driver;	
	 public  WebDriverWait wait;
	
	@FindBy(css="input.MuiInputBase-input[maxlength='1'][type='text']")
	private List<WebElement> otpVErificationButton;
	
	@FindBy(xpath="//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-edgeEnd MuiIconButton-sizeMedium css-slyssw']")
	private WebElement toggleEye;
	
	@FindBy(xpath="//label[text()='Set Password']/following::input[1]")
	private WebElement SetPasswordButton;
	
	@FindBy(xpath="(//button[@type='submit'])[1]")
	private WebElement ContinuePasswordButton;
	
	
	public OtpVerificationfield(WebDriver driver)
		{
		 this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        PageFactory.initElements(driver,this);
		}
		
	public void otpSection()
	{
		String otp = "123456";
        // ensure all six inputs are present
        wait.until(ExpectedConditions
            .numberOfElementsToBe(
                By.cssSelector("input.MuiInputBase-input[maxlength='1'][type='text']"), 
                6));
        for (int i = 0; i < otp.length(); i++) {
            otpVErificationButton.get(i)
                .sendKeys(String.valueOf(otp.charAt(i)));
            
        }
        
        
		
	}
	
	public void visiblity() {
		 wait.until(ExpectedConditions.elementToBeClickable(toggleEye))
         .click();
	}
	
	public void setpasswrd() throws InterruptedException
	{
		Thread.sleep(3000);
		/*
		 * wait.until(ExpectedConditions.elementToBeClickable(SetPasswordButton))
		 * .sendKeys("Anil@123");
		 */
		SetPasswordButton.sendKeys("Anil@123");
	}
	
	public void continuepasswrd()
	{
		  wait.until(ExpectedConditions.elementToBeClickable(ContinuePasswordButton))
          .click();
		//ContinuePasswordButton.click();
	}

}
