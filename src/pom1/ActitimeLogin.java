package pom1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ActitimeLogin {
	
	@FindBy(xpath="//button[.='Signup']")
	private WebElement SihnUpButton;
	
	@FindBy(xpath="//button[.='Login']")
	private WebElement LoginButton;
	
	@FindBy(xpath="//div[@class='flex items-center']")
	private WebElement LogoImage;
	
	@FindBy(xpath="(//button[.='HOME'])[1]")
	private WebElement HomePageTab;
	
	@FindBy(xpath="(//button[.='FAQ'])[1]")
	private WebElement FaqPageTab;
	
	
	@FindBy(xpath="(//button[.='PRIVACY POLICY'])[1]")
	private WebElement PrivacyAndPolicyPageTAb ;
	
	@FindBy(xpath="(//button[.='TERMS & CONDITIONS'])[1]")
	private WebElement TermsAndConditionPageTab;
	
	@FindBy(xpath="(//button[.='ABOUT US'])[1]")
	private WebElement AboutPageTab;
	


public ActitimeLogin(WebDriver driver)
{
	PageFactory.initElements(driver,this);
}

public void SignUp() throws InterruptedException
{
	SihnUpButton.click();
	Thread.sleep(3000);
}

public void LoginUp()
{
	LoginButton.click();
}


 
	
	
	
	
	
	

	
		

	}


