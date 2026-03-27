package extentReports;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


import generic_utility.WebDriverUtility;
import generic_utility.fileUtility;

public class loginTestReport {
	@Test
	public void login() throws IOException {
		ExtentReports extent=new ExtentReports();
		ExtentSparkReporter spark=new ExtentSparkReporter("./reports/login_report.html");
		extent.attachReporter(spark);
		ExtentTest test=extent.createTest("Login test");
		WebDriver driver=new ChromeDriver();
		
		WebDriverUtility wu=new WebDriverUtility(driver);
		fileUtility fu=new fileUtility();
		Orange_pom.login lp=new Orange_pom.login(driver);
		wu.configMaximizedBrowser();
		wu.waitForElementsToLoad(10);
		
		String url=fu.getPropertyKeyValue("url");
		String un=fu.getPropertyKeyValue("username");
		String pass=fu.getPropertyKeyValue("password");
		//navigating to application
		
		wu.navigateToApplication(url);
		test.log(Status.INFO, "Navigated orangehrm");
		lp.entercred(un, pass);
		test.log(Status.PASS, "login sucess");
		test.pass("login sucess");
		extent.flush();
	}
}
