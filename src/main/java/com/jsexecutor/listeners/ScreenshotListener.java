package com.jsexecutor.listeners;
 
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.jsexecutor.config.DriverSetup;
import com.jsexecutor.utility.ConfigReader;
import com.jsexecutor.utility.ScreenshotUtil;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class ScreenshotListener  implements ITestListener {

	/**
     * Capture screenshot when test fails
     */
	@Override
    public void onTestFailure(ITestResult result) {
        try {
            if (DriverSetup.getDriver() != null) {
            	String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            	String screenshotPath =  ConfigReader.getScreenshotPath() + "screenshot" + timestamp + ".png";
//                String screenshotPath = ScreenshotUtil.getScreenShot1(DriverSetup.getDriver());
 
                if (screenshotPath != null) {
                	 ExtentReportListener.addScreenshot("C:\\Users\\2421314\\eclipse-workspace\\jsExecutor\\"+screenshotPath);
                	 System.out.printf("Screenshot captured for failed test", screenshotPath);
                }
            }
        } catch (Exception e) {
        	System.out.printf("Failed to capture screenshot on test failure");
        }
    }
	/**
     * Capture screenshot when test is skipped
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        try {
            if (DriverSetup.getDriver() != null) {
                String screenshotPath = ScreenshotUtil.getScreenShot1(DriverSetup.getDriver());
 
                if (screenshotPath != null) {
                	 ExtentReportListener.addScreenshot("C:\\Users\\2421314\\eclipse-workspace\\jsExecutor\\test-output"+screenshotPath);
                	 System.out.printf("Screenshot captured for skipped test");
                }
            }
        } catch (Exception e) {
        	System.out.printf("Failed to capture screenshot on test skip");
        }
    }
 
    /**
     * Optionally capture screenshot when test passes (for documentation)
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        try {
            boolean captureOnSuccess = Boolean.parseBoolean(ConfigReader.getProperty("screenshot.on.success"));

 
            if (captureOnSuccess && DriverSetup.getDriver() != null) {
                String screenshotPath = ScreenshotUtil.getScreenShot1(DriverSetup.getDriver());
 
                if (screenshotPath != null) {
                    ExtentReportListener.addScreenshot("C:/Users/2421314/eclipse-workspace/jsExecutor/"+screenshotPath);
                    System.out.printf("Screenshot captured for passed test", screenshotPath);
                }
            }
        } catch (Exception e) {
        	System.out.printf("Failed to capture screenshot on test success", e.getMessage());
        }
    }

}