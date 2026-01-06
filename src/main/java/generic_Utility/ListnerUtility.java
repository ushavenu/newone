package generic_Utility;

import java.io.IOException;
import java.security.PublicKey;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IRetryAnalyzer;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListnerUtility extends Baseclass implements ITestListener,ISuiteListener,IRetryAnalyzer {

	public ExtentReports report;
	public static  ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("=====>"+result.getName()+">===START==");
		 test = report.createTest(result.getName());
		test.log(Status.INFO, result.getName()+"===>STARTED");
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname=result.getName();
		TakesScreenshot ts=(TakesScreenshot)driver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		
		String time = new Date().toString().replace(":", "_").replace(" ", "_");
		test.addScreenCaptureFromBase64String(src+" "+time);
		test.log(Status.FAIL,result.getName()+"===>Failed");
	}

	@Override
	public void onStart(ISuite suite) {
		System.out.println("report configuration");
		ExtentSparkReporter spark=new ExtentSparkReporter("./Advancereport/Report.html");
		spark.config().setDocumentTitle("CRM test suite");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "WINDOWS 10");
		report.setSystemInfo("BROWSER", "CHROME");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("report backup");
		report.flush();
	}

	@Override
	public boolean retry(ITestResult result) {
		int count=0;
		int limit=5;
		
		if(count<limit)
		{
			count++;
			return true;
		}
		return false;
	}
 
	
}
