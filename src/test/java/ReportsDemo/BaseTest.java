package ReportsDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	protected static WebDriver driver;

	public static WebDriver getDriver() {
		return driver;
	}

	// executed before suite execution this suite contains many classes.
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("TestNG runs the test cases");
	}

	// execute a method once before any @Test methods
	@BeforeTest
	public void login() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}

	@BeforeClass
	public void setup() {
		driver.get("https://www.google.com");
	}

	// exactly once immediately before each individual @Test method
	@BeforeMethod
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	// execute a method once before any @Test methods
	@AfterTest
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
