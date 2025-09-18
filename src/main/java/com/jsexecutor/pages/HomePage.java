package com.jsexecutor.pages;

import java.time.Duration;

//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.jsexecutor.utility.ConfigReader;


public class HomePage {
//	private static final Logger logger = LogManager.getLogger(HomePage.class);
	public WebDriver driver;
	@FindBy(tagName="button")
	private WebElement alertBtn;
			
	
	public HomePage(WebDriver driver) {
	    this.driver = driver;
	    PageFactory.initElements(driver, this);
	}


	public String clickAlert() {
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
	    alertBtn.click();
	    System.out.println("alert button clicked");

	    Alert alert = driver.switchTo().alert();
	    String alertText = alert.getText(); 
	    alert.accept();                     
	    System.out.println("alert accepted");

	    return alertText;                   
	}


	public void navigateTo(String url) {
		driver.navigate().to(url);
		System.out.println("navigated to registration page");
	}



	
	
}
