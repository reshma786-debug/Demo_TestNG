package ReportsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners(Listerner_Class.class)
public class ReportTest extends BaseTest {
	//WebDriver driver = null;

	

	@Test(priority=0)
	public void launchGoogleApp() {
		driver.get("https://www.google.com");
		boolean flag = driver.findElement(By.xpath("//textarea[@aria-label='Search']")).isDisplayed();
		System.out.println("Google application is launched ");
		Assert.assertEquals(flag, true);
	}
	
	
	@Test(priority=1)
	public void launchAmazonApp() {
		driver.get("https://www.amazon.com");
		boolean flag = driver.findElement(By.xpath("//textarea[@aria-label='Search']")).isDisplayed();
		System.out.println("Amazon application is launched ");
		Assert.assertEquals(flag, true);

	}

}
