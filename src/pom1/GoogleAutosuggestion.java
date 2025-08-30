package pom1;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoogleAutosuggestion {
	
	@FindBy(id="APjFqb")
	private WebElement GoogleSearchtextfeild;
	
	
	@FindBy(xpath="//span[contains(text(),'selenium')]")
	private List<WebElement> SeleniumSuggestionList;
	
	public GoogleAutosuggestion(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public void googleSearchfiled() throws InterruptedException {
		GoogleSearchtextfeild.sendKeys("Selenium");
		Thread.sleep(3000);
	}
	
	public void selectsuggestionMethod() {
		for(int i=0;i<SeleniumSuggestionList.size();i++)
		{
			if(SeleniumSuggestionList.get(i).getText().equalsIgnoreCase("selenium webdriver"))
			{
				SeleniumSuggestionList.get(i).click();
				break;
			}
		}
		
	}

}
