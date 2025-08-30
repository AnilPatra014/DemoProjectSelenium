package pom1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver driver;
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTextField;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement passwordTextfeld;
	
	@FindBy(xpath="(//button[normalize-space()='Login'])[1]")
	private WebElement loginButton;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public void logintextlink()
	{
		emailTextField.sendKeys("preetam@gmail.com");
		passwordTextfeld.sendKeys("Anil@123");
		loginButton.click();
	}

}
