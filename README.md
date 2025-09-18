# JavaScript Executor Usage - Automation Testing Project
 
## What This Project Does
 
This is a **Selenium automation testing project** that demonstrates JavaScript Executor usage for specific form interactions. It automatically:
- Opens a demo website (javascript-executioner.netlify.app)
- Clicks "Basic Alert" button and handles JavaScript alerts
- Navigates to registration page
- Fills out registration form with data from Excel
- Uses JavaScript Executor specifically for date field setting
- Submits form and handles success alert
- Verifies form submission success
 
## Technologies Used
 
- **Java** - Programming language
- **Selenium WebDriver** - For web automation
- **TestNG** - For running tests
- **Maven** - For managing dependencies
- **JavaScript Executor** - For setting date field values
- **Excel (Apache POI)** - For reading test data from Excel files
- **ExtentReports** - For test reports
- **Eclipse IDE** - For development
- **WebDriverManager** - For managing browser drivers
 
## Project Structure
 
```
jsExecutor/
├── src/main/java/
│   ├── pages/            # Page Object classes (HomePage, RegistrationPage)
│   ├── utils/            # Helper classes (ConfigReader, ExcelUtil, ScreenshotUtil)
│   ├── models/           # Model classes (RegistrationInfo)
│   ├── listeners/        # TestNG Listeners (ExtentReportListener, ScreenshotListener)
│   ├── base/             # WebDriver setup (DriverSetup)
│   └── MainApp.java      # Main program
├── src/test/java/
│   └── test/             # Test classes (RegistrationPageTest)
├── src/test/resources/
│   ├── testng.xml        # TestNG test suite configuration
│   └── testdata.xlsx     # Excel test data
├── src/main/resources/
│   ├── config.properties # Configuration settings      
├── pom.xml               # Maven dependencies
└── README.md             # Read me file
```
 
## How It Works
 
### 1. **Page Object Model Pattern**
- Separate Java classes for each webpage
- `HomePage.java` - handles bikerentall.netlify.app homepage and alert interactions
- `RegistrationPage.java` - handles registration form functionality and alert handling
- Clean separation of page elements and actions
 
### 2. **Data-Driven Testing**
- Test data comes from Excel file (`testdata.xlsx`)
- Registration information read using `ExcelUtil.readExcelData()`
- Form fields populated with data from Excel using RegistrationInfo model
 
### 3. **JavaScript Executor Implementation**
- **Specific use case**: JavaScript Executor used for setting date field values
- **Date field handling**: `js.executeScript("arguments[0].setAttribute('value', arguments[1])", dob, data.getDate())`
- **Standard interactions**: Most form elements use regular WebElement methods (sendKeys, click)
- **Dropdown handling**: Uses Selenium Select class for city and country dropdowns
 
### 4. **Test Flow**
1. **Browser Launch**: Initialize web browser
2. **Navigate to Demo Site**: Open bikerentall.netlify.app
3. **Handle Alert**: Click "Basic Alert" button (id="alert-button") and accept alert
4. **Navigate to Registration**: Go to registration page
5. **Fill Registration Form**:
   - **Name field** (id="name") - from Excel data
   - **Email field** (id="email") - from Excel data
   - **Address field** (id="address") - from Excel data
   - **Gender selection** (css = "input[name='gender'][value='male']") - male option
   - **Hobby selection** (css = "input[name='hobby'][value='reading']",css = "input[name='hobby'][value='traveling']") - Reading and traveling 
   - **City dropdown** (id="city") - using Select class
   - **Country dropdown** (id="country") - using Select class
   - **Date of Birth** (name="dob") - **using JavaScript Executor**
6. **Form Submission**: Click submit button (icss = "input[type='submit'][value='Submit']")
7. **Handle Success Alert**: Accept form submission success alert
8. **Browser Cleanup**: Close browser after test
 
## Running the Tests
 
### Eclipse IDE (Recommended)
1. Open project in Eclipse
2. Navigate to `src/test/resources/testng.xml`
3. **Right-click on testng.xml**
4. Select **"Run As" → "TestNG Suite"**
5. Tests will run automatically
 
## TestNG Configuration
 
The `testng.xml` file contains:
 
```xml
<?xml version="1.0" encoding="UTF-8"?>
<suite name="Suite">
    <listeners>
        <listener class-name="com.jsexecutor.listeners.ScreenshotListener" />
        <listener class-name="com.jsexecutor.listeners.ExtentReportListener" />
    </listeners>
    <test thread-count="5" name="Test">
        <classes>
            <class name="com.jsexecutor.test.RegistrationPageTest" />
        </classes>
    </test>
</suite>
```
 
## Configuration
 
Key settings in `config.properties`:
 
```properties
# Application Configuration
app.url=https://javascript-executioner.netlify.app
browser=edge
implicit.wait=50
explicit.wait=50
page.load.timeout=30

# Test Data Configuration
test.data.file=/jsExecutor/testdata.xlsx

# Report Configuration
extent.report.path=C:\Users\2421314\eclipse-workspace\jsExecutor\test-output\ExtentReports
screenshot.path=/jsExecutor/test-output/screenshots


screenshot.on.success=true
base.path.extent.screenshot=../../
 
 
```
 
## Excel Data Structure
 
The `testdata.xlsx` file contains registration data with columns:
- **Name** - User's full name
- **Address** - User's address
- **City** - City selection for dropdown
- **Country** - Country selection for dropdown
- **Date** - Date of birth in appropriate format
 
## Test Results
 
After running tests, you get:
- **HTML Report** in `test-output/ExtentReports/`
- **Screenshots** in `test-output/screenshots/`
- **Excel file** with test data
- **TestNG Reports** in `test-output/`
 
## Key Features
 
- **Targeted JavaScript Executor Usage** - Specifically for date field manipulation
- **Microsoft Edge browser automation** (configured as primary browser)
- **Screenshots** on test success (automatically saved)
- **HTML reports** with ExtentReports
- **TestNG suite execution**
- **Automatic listeners** for reporting and screenshots
- **Alert handling** for both basic alerts and form submission alerts
- **Data-driven testing** with Excel integration
- **Page Object Model** design pattern
- **Extended wait times** (50 seconds for reliable automation)
 
## Setup Requirements
 
- Java 8+
- Eclipse IDE
- TestNG plugin for Eclipse
- Maven
- **Microsoft Edge browser** (configured as default browser)
- Internet connection
- Excel file with test data at: `C:\Users\2421314\eclipse-workspace/jsExecutor/src/test/resources/testdata.xlsx`
 
## Quick Start
 
1. Import project into Eclipse
2. Ensure TestNG plugin is installed
3. Verify Excel test data file exists at: `src/test/resources/testdata.xlsx`
4. Right-click on `testng.xml`
5. Select "Run As" → "TestNG Suite"
6. Check reports in `test-output` folder
 
## Troubleshooting
 
- **Browser not launching**: Check Edge browser installation (configured browser=edge)
- **Excel file not found**: Verify test data file exists at hardcoded path: `C:\Users\2421314\eclipse-workspace/jsExecutor/src/test/resources/testdata.xlsx`
- **TestNG not recognized**: Install TestNG plugin in Eclipse
- **Tests not running**: Ensure project is imported as Maven project
- **Date field not setting**: Check JavaScript Executor compatibility with Edge browser
- **Alert handling issues**: Ensure proper wait conditions (50 seconds configured for implicit/explicit waits)
- **Form submission fails**: Verify all required fields are being filled from Excel data
- **Screenshot path issues**: Ensure directory exists at: `C:\Users\2421314\eclipse-worksp/jsExecutor/test-output/screenshots/`
 
---
 
**This project demonstrates practical JavaScript Executor usage for specific form field manipulation combined with standard Selenium automation techniques.**
