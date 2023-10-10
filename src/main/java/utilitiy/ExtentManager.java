package utilitiy;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	public static ExtentTest logger;
	public static ExtentReports extent;
	
	public void startTest() {
		extent = new ExtentReports();
		ExtentSparkReporter spark = new ExtentSparkReporter("C:\\Users\\SCLPT 077\\eclipse-workspace\\TestNGSample\\src\\test\\resources\\Reports\\NewSparkReport.html");
		extent.attachReporter(spark);
		extent.createTest("Reliance Digital Testing");
	
	}

	public static ExtentTest getTest() {
		return logger;
	}
}
