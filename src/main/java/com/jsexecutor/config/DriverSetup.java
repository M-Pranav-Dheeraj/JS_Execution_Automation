package com.jsexecutor.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.jsexecutor.utility.ConfigReader;


import java.time.Duration;

/**
 * Base class for all test classes
 * Contains WebDriver initialization and common utilities
 */
public class DriverSetup {


    private static WebDriver driver;
    private static WebDriverWait wait;
    
    
    private DriverSetup() {}
    
    /**
     * Initialize WebDriver based on browser configuration
     * 
     * @param browserName Browser name (chrome/edge)
     */
    public static void initializeDriver(String browserName) {
        try {
        	System.out.printf("Initializing WebDriver for browser: {}",browserName+"\n");

            switch (browserName.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--disable-popup-blocking");
                    chromeOptions.addArguments("--start-maximized");
                    driver = new ChromeDriver(chromeOptions);
                    System.out.println("Chrome Browser Opened");
                    break;

                case "firefox":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    edgeOptions.addArguments("--disable-notifications");
                    driver = new EdgeDriver(edgeOptions);
                    driver.manage().window().maximize();
                    System.out.println("Edge Browser Opened");
                    break;

                default:
                    throw new IllegalArgumentException("Browser not supported: " + browserName +"\n");
            }

            // Set timeouts
            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(ConfigReader.getImplicitWait()));
            driver.manage().timeouts().pageLoadTimeout(
                    Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));

            // Initialize WebDriverWait
            wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));

            System.out.println("WebDriver initialized successfully");

        } catch (Exception e) {
        	System.out.printf("Failed to initialize WebDriver");
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    /**
     * Navigate to application URL
     */
    public static void navigateToApplication() {
        try {
            String url = ConfigReader.getProperty("app.url");
            System.out.printf("Navigating to application URL", url);
            System.out.println("\n");
            driver.get(url);


            System.out.println("Successfully navigated to application");
            System.out.println("");
        } catch (Exception e) {
            System.out.printf("Failed to navigate to application");
            throw new RuntimeException("Navigation failed", e);
        }
    }

    /**
     * Close browser and cleanup resources
     */
    public static void tearDown() {
        try {
            if (driver != null) {
            	System.out.println("Closing browser and cleaning up resources");
                driver.quit();
                System.out.println("Browser closed successfully");
            }
        } catch (Exception e) {
        	System.out.printf("Error during teardown");
        	System.out.println("\n");
        }
    }

    /**
     * Get WebDriver instance
     * 
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        return driver;
    }

    /**
     * Get WebDriverWait instance
     * 
     * @return WebDriverWait instance
     */
    public static WebDriverWait getWait() {
        return wait;
    }
}
