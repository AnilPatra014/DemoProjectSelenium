package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import pom1.ActitimeLogin;
import pom1.Bimboxfeedpage;
import pom1.LoginPage;
import pom1.NameSignUp;
import pom1.OtpVerificationfield;
import pom1.SignUpFill;

public class BimBoxTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\anilc\\OneDrive\\Desktop\\chromedriver-win646\\chromedriver-win64\\chromedriver.exe"
				);
		
		  ChromeOptions options = new ChromeOptions();
		  options.addArguments("--remote-allow-origins=*");
		 
		
		WebDriver driver = new ChromeDriver(options);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://bimbox.ai/ ");
		
		ActitimeLogin act=new ActitimeLogin(driver);
		//act.SignUp();
		act.LoginUp();
		
		LoginPage ln=new LoginPage(driver);
		ln.logintextlink();
		
		
		
		/*
		 * SignUpFill sin=new SignUpFill(driver); sin.professionall();
		 * sin.continueSingUp(); //sin.LoginButtonClick();
		 */	
		
		
		/*
		 * OtpVerificationfield ot=new OtpVerificationfield(driver); ot.otpSection();
		 * ot.visiblity(); ot.setpasswrd();
		 * 
		 * ot.continuepasswrd();
		 */
		
		
		
		/*
		 * NameSignUp nm=new NameSignUp(driver); nm.firstname(); nm.lastname();
		 * nm.expelevele(); nm.finishbutton();
		 */
		
		
		
		Bimboxfeedpage bm=new Bimboxfeedpage(driver);
		bm.feedlinkbutton();
		bm.postcreat();
		//bm.veiwprofilesection();
		
		
	}

}
