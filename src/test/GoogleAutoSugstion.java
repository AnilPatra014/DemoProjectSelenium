package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import pom1.GoogleAutosuggestion;

public class GoogleAutoSugstion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\anilc\\OneDrive\\Desktop\\chromedriver-win646\\chromedriver-win64\\chromedriver.exe"
				);
		
		  ChromeOptions options = new ChromeOptions();
		  options.addArguments("--remote-allow-origins=*");
		 
		
		WebDriver driver = new ChromeDriver(options);
	    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		driver.get("https://www.google.com/");
		
		GoogleAutosuggestion gl=new GoogleAutosuggestion(driver);
		gl.googleSearchfiled();
		gl.selectsuggestionMethod();
	}

}
