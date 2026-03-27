package generic_utility;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import orange_pom_base.base_class;

public class ListenersImplementation implements ITestListener{
	ExtentReports extent=extentReportUtility.getExtentInstance();
	ThreadLocal<ExtentTest> test=new ThreadLocal<>();
	WebDriver driver;
	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest et=extent.createTest(result.getMethod().getMethodName());
		test.set(et);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass("test status: passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.get().fail("test status:failed");
		test.get().fail(result.getThrowable());
		Object obj=result.getInstance();
		base_class bc=(base_class)obj;
		WebDriver driver=bc.driver;
		
		screenShotUtility sc=new screenShotUtility();
		try {
		String path=sc.captureScreenshot(driver, result.getMethod().getMethodName());//screenshot folderpath
		 test.get().addScreenCaptureFromPath(path);//screenshot in report
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().skip("test status:skip");
	}

	


	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	
}
