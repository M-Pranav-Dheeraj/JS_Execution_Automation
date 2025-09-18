package com.jsexecutor.utility;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for taking screenshots
 */
public class ScreenshotUtil {

//private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
	
	/**
     * Take screenshot and save to specified path
     *
     * @param driver   WebDriver instance
     * @param name Name for screenshot filename
     * @return Screenshot file path
     */
	public static String getScreenshot(WebDriver driver, String name) {
		try {
			File screenshotDir = new File(ConfigReader.getScreenshotPath());
			
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }
            
            String filePath = ConfigReader.getScreenshotPath() + getScreenshotName(name);
            
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            
            FileUtils.copyFile(sourceFile, destFile);
 
            System.out.printf("Screenshot saved: {}", filePath);
            return filePath;
			
		} catch(IOException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	private static String getScreenshotName(String name)  {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss");
        return name + "_" + LocalDateTime.now().format(formatter) + ".png";
    }
	
	public static String getScreenShot1(WebDriver driver) throws Exception {
		File file=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String path="src//main//java//testoutput//screenShot.png";
		
		Files.copy(file.toPath(),new File(path).toPath());
		return path;
	}
 
}
