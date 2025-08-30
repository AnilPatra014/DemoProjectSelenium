package pom1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NameSignUp {
	
	public WebDriver driver;
	
	@FindBy(xpath="//input[@class='MuiInputBase-input MuiOutlinedInput-input css-1x5jdmq']")
	private WebElement firstNametextfield;
	
	@FindBy(xpath="//label[text()='Last Name']/following-sibling::div//input")
	private WebElement lastNameTextfield;
	
	@FindBy(id="experience-level")
	private WebElement experienceLevel;
	
	//li[.='3-5 years']
	@FindBy(xpath="//li[.='3-5 years']")
	private WebElement experienceyr;
	
	@FindBy(xpath="//button[normalize-space()='Finish Setup']")
	private WebElement finishfield;
	
	
	
	public NameSignUp(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	

	public void firstname()
	{
		firstNametextfield.sendKeys("Jojo");
	}
	
	public void lastname()
	{
		lastNameTextfield.sendKeys("Gogo");
	}
	
	
	public void expelevele() throws InterruptedException
	{
		
		experienceLevel.click();
		Thread.sleep(3000);
		experienceyr.click();
	}
	
	public void finishbutton()
	{
		finishfield.click();
	}
	
	
}
