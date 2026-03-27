package extentReports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class learningExtentReports {
	@Test
	public void practice() {
		//create a new test
		ExtentReports test=new ExtentReports();
		//create a reporter
		ExtentSparkReporter spark=new ExtentSparkReporter("./reprots/sample_report.html");
		test.attachReporter(spark);
		
		ExtentTest ref=test.createTest("sample test");
		//logging
		ref.info("--staarted test execution--");
		ref.pass("--the test step has passes--");
		ref.fail("--test has failed--");
		//write 
		test.flush();
	}
}
