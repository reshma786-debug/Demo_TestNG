package ReportsDemo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Listerner_Class implements ITestListener {

	ExtentReports extent = ExtentManager.getReport();
	ExtentTest test;

	// runs once before any test methods in the current class
	@BeforeClass
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		System.out.println("Test Started: " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("Test Passed");
		try {
			String path = ScreenshotUtil.captureScreenshot(BaseTest.getDriver(), result.getMethod().getMethodName());
			test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Test Passed: " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			String path = ScreenshotUtil.captureScreenshot(BaseTest.getDriver(), result.getMethod().getMethodName());
			test.addScreenCaptureFromPath(path);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.fail(result.getThrowable());
		System.out.println("Test Failed: " + result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Execution Started");
	}

	@Override
	@AfterClass
	public void onFinish(ITestContext context) {
		extent.flush();
		File report = new File(System.getProperty("user.dir") + File.separator + "ExtentReport.html");
		System.out.println("Report Exists: " + report.exists());
		System.out.println("Execution Finished");
	}
}
