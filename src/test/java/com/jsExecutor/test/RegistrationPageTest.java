package com.jsExecutor.test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import com.jsexecutor.pages.HomePage;
import com.jsexecutor.pages.RegisterationPage;

import org.testng.Assert;

import java.time.Duration;


public class RegistrationPageTest {
	 
    WebDriver driver;
    HomePage homePage;
    RegisterationPage registrationPage;
 
    String homepageUrl = "https://javascript-executioner.netlify.app";
//    String registrationUrl = "https://javascript-executioner.netlify.app/updated_registration";
 
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get(homepageUrl);
 
        homePage = new HomePage(driver);
        registrationPage = new RegisterationPage(driver);
    }
 
    @Test(priority = 1)
    public void testBrowserIsOpened() {
        driver.get("https://javascript-executioner.netlify.app");
        homePage = new HomePage(driver);               
 
        String homepageTitle = driver.getTitle();      
        Assert.assertEquals(homepageTitle, "Alert Page", " Homepage title mismatch");
    }
 
    @Test(priority = 2)
   
    public void testAlertIsClicked() {
    	String alertMessage = homePage.clickAlert();
        Assert.assertEquals(alertMessage, "Hello World", " Incorrect alert message");
    }
 
 
 
    @Test(priority = 2)
    public void testNavigationToRegistrationPage() {
        homePage.navigateTo("https://javascript-executioner.netlify.app/updated_registration");
        String registrationPageTitle = driver.getTitle();
        Assert.assertEquals(registrationPageTitle, "Registration Page", "Registration page title mismatch");
    }
 
    @Test(priority = 3)
    
    public void testFormSubmission() {
        registrationPage.fillForm();
 
 
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
 
        Assert.assertEquals(alertText, "Submission Successful!", "Unexpected alert message after form submission");
 
        alert.accept();
 
    }
 
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
 
 