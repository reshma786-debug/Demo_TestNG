package ReportsDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	    protected static WebDriver driver;

	    public static WebDriver getDriver() {
	        return driver;
	    }
	    
	    @BeforeMethod
	    public void setup() {
	    	WebDriverManager.chromedriver().setup();
	    	driver= new ChromeDriver();
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

