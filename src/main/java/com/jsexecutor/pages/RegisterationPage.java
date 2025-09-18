package com.jsexecutor.pages;

import java.time.Duration;

//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.jsexecutor.models.RegistrationInfo;
import com.jsexecutor.utility.ConfigReader;
import com.jsexecutor.utility.ExcelUtil;

public class RegisterationPage {


    WebDriver driver;

    @FindBy(id = "name")
    private WebElement nameFeild;
    @FindBy(id = "address")
    private WebElement address;
    @FindBy(css = "input[name='gender'][value='male']")
    private WebElement gender;
    @FindBy(css = "input[name='hobby'][value='reading']")
    private WebElement hobby1;
    @FindBy(css = "input[name='hobby'][value='traveling']")
    private WebElement hobby2;
    @FindBy(id = "city")
    private WebElement city;
    @FindBy(id = "country")
    private WebElement country;
    @FindBy(name = "dob")
    private WebElement dob;
    @FindBy(css = "input[type='submit'][value='Submit']")
    private WebElement submit;


    
    private String filename = "C:\\Users\\2421314\\eclipse-workspace\\jsExecutor\\src\\test\\resources\\testdata.xlsx"; 
    private String sheet="Sheet1";
    public RegisterationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        System.out.println("RegisterationPage initialized.");
    }

    public void fillForm() {
        try {
                        
            RegistrationInfo data= ExcelUtil.readExcelData(filename, sheet);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
            
            
            
            wait.until(ExpectedConditions.visibilityOf(nameFeild)).sendKeys(data.getName());
            
            address.sendKeys(data.getAddress());
            gender.click();
            hobby1.click();
            hobby2.click();

            Select selectCity = new Select(city);
            selectCity.selectByVisibleText(data.getCity());
            System.out.printf("City selected", data.getCity());
            System.out.println("");

            Select selectCountry = new Select(country);
            selectCountry.selectByVisibleText(data.getCountry());
            System.out.printf("Country selected", data.getCountry());
            System.out.println("");

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].setAttribute('value', arguments[1])", dob, data.getDate());
            System.out.printf("DOB set using JS ",data.getDate());
            System.out.println("");

            submit.click();
            System.out.println("Form submitted successfully.");
            System.out.println("");

        } catch (Exception e) {
        	System.out.printf("Unexpected error during form fill", e);
        	System.out.println("");
        }
    }

    public void clickAlert(){
        try {
            Alert alert = driver.switchTo().alert();
            System.out.printf("Alert detected", alert.getText());
            System.out.println("");
   
            alert.accept();
            System.out.println("Alert accepted.");
            System.out.println("");
            
            driver.quit();
            System.out.println("Browser closed.");
            
        } catch (Exception e) {
        	System.out.printf("Error handling alert", e);
        }
    }
}
