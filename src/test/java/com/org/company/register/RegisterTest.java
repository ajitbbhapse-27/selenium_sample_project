package com.org.company.register;

import java.net.MalformedURLException;
import java.net.URL;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.org.company.RegisterPage;

public class RegisterTest {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() throws MalformedURLException {
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setBrowserName("chrome");
		
		driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), caps);
				
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
	}

	
	@Test
	public void register(){
		String user = System.getProperty("user");
		String password = System.getProperty("password");
		System.out.println("user name is :"+ user + " Password is :"+password);
		
		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.enterFirstName("Amol");
		registerPage.enterSecondName("Kumar");
		registerPage.enterEmail("amolkumar@gmail.com");
		registerPage.entertelephone("8976898798");
		registerPage.enterPassword("test@123");
		registerPage.enterConfirmPassword("test@123");
		registerPage.selectNewsLetter("1");
		registerPage.clickPrivacyPolicy();
		registerPage.clickContinue();
		
		//add assertions once registration is completed.
	}
}
