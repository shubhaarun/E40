package Listener;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener,ISuiteListener {
	
	ExtentReports report;//globally declared the extent reports to access in all methods
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		Date d=new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./advanceReport/NinzaReport_"+newdate+".html");
		spark.config().setDocumentTitle("CRM");
		spark.config().setReportName("NinzaReports");
		spark.config().setTheme(Theme.DARK);
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "windows11");
		report.setSystemInfo("browser", "chrome");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
	 test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "execution started");
		Reporter.log("execution started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("execution successful",true);
		test.log(Status.PASS, "executed successfully");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		test.log(Status.FAIL, "execution failed");
		Date d=new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src,testname+newdate);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("execution skipped",true);
		test.log(Status.SKIP, "execution skipped");
	}
	

}
