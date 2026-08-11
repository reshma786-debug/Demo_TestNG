package ReportsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(Listerner_Class.class)
public class TestClass1 extends BaseTest {

	@Test(priority = 0, suiteName = "Regression")
	public void launchGoogleApp() {
		driver.get("https://www.google.com");
		boolean flag = driver.findElement(By.xpath("//textarea[@aria-label='Search']")).isDisplayed();
		System.out.println("Google application is launched");
		Assert.assertEquals(flag, true);
	}

	@Test(priority = 1, suiteName = "Regression")
	public void launchAmazonApp() {
		driver.get("https://www.amazon.com");
		boolean flag = driver.findElement(By.xpath("//textarea[@aria-label='Search']")).isDisplayed();
		System.out.println("Amazon application is launched");
		Assert.assertEquals(flag, true);
	}
}
