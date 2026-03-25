package testscript;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.WaitUtility;

public class Base {
	
	 public WebDriver driver;
	    public Properties properties;
	    public FileInputStream fileInputStream;

	    @BeforeMethod(alwaysRun = true)
	    @Parameters("browser")
	    public void browserInitialization(@Optional("chrome") String browser) throws Exception {

	        // Load properties
	        try {
	            properties = new Properties();
	            fileInputStream = new FileInputStream(Constant.CONFIGFILE);
	            properties.load(fileInputStream);
	        } catch (Exception e) {
	            throw new RuntimeException("Failed to load config file", e);
	        }

	        // Browser setup
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        } else {
	            throw new Exception("Invalid browser: " + browser);
	        }

	        driver.get(properties.getProperty("url"));
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));
	        driver.manage().window().maximize();
	    }

	    @AfterMethod(alwaysRun = true)
	    public void browserQuitAndClose() {
	        if (driver != null) {   // ✅ Fix
	            driver.quit();
	        }
	    }
}
