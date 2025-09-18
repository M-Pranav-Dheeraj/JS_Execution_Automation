package com.jsexecutor;

import org.openqa.selenium.WebDriver;
import com.jsexecutor.config.DriverSetup;
import com.jsexecutor.pages.HomePage;
import com.jsexecutor.pages.RegisterationPage;

public class BaseApp{
	

    public static void main(String[] args) {
    	WebDriver driver = null;
    	try {
    		
    		DriverSetup.initializeDriver("Chrome"); 
            driver = DriverSetup.getDriver();
            
            System.out.println("Navigating to the login page.\n");
            DriverSetup.navigateToApplication();

            HomePage home = new HomePage(driver);
            home.clickAlert();
            home.navigateTo("https://javascript-executioner.netlify.app/updated_registration");

            RegisterationPage register = new RegisterationPage(driver);
            register.fillForm();
            register.clickAlert();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage()+"\n");
        } 
    }
    }

    
    
    
