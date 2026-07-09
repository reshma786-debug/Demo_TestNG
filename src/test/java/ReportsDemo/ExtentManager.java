package ReportsDemo;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {

            String path =  "test-output/ExtentReport.html";

            System.out.println("Report Path: " + path);

            ExtentSparkReporter spark = new ExtentSparkReporter(path);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            spark.config().setDocumentTitle("Selenium Automation Report");
            spark.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");
            
            System.out.println("Extent Report Initialized");
        }

        return extent;
    }
}