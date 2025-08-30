package pom1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Bimboxfeedpage {
	
	public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(xpath="(//a[@href='/feed'])[1] ")
	private WebElement feedlink;
	
	@FindBy(xpath="//button[.='View Profile']")
	private WebElement veiwprofilefeild;
	
	@FindBy(xpath="(//div[contains(@class,'px-1 py-1 space-x-4 border hover:bg-black/10 transition-all duration-150 ease-in-out border-[#99C2F3] rounded-full flex-1')])[1]")
	private WebElement postfield;
	
	@FindBy(xpath="//textarea[@placeholder='Write your comment...']")
	private WebElement entertextinPost;
	
	@FindBy(xpath="//button[.='Post']")
	private WebElement postbutton;
	
	
	
	
	
	public Bimboxfeedpage(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver,this);
	}
	
	
	public void feedlinkbutton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@href='/feed'])[1]")));
		feedlink.click();
	}
	
	public void postcreat()
	{
		postfield.click();
		entertextinPost.sendKeys("anjhdjdi");
		postbutton.click();
	}
	
	
	public void veiwprofilesection(){
		veiwprofilefeild.click();
	}

}
