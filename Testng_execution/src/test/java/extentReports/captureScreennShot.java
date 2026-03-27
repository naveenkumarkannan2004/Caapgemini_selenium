package extentReports;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import Orange_pom.dashBoardPage;
import Orange_pom.login;
import generic_utility.WebDriverUtility;

public class captureScreennShot {
	
	@Test(invocationCount = 2)
	public void screenshot() throws IOException, InterruptedException {
	WebDriver driver=new ChromeDriver();
	WebDriverUtility wu=new WebDriverUtility(driver);
	login lp=new login(driver);
	dashBoardPage dsp=new dashBoardPage(driver);
	//creating a method for time-stamp
	String timeStamp=new SimpleDateFormat("(yyyy-mm-dd)[hh-mm-ss]").format(new Date());
	
	wu.configMaximizedBrowser();
	wu.waitForElementsToLoad(10);
	wu.navigateToApplication("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	lp.entercred("Admin", "admin123");
	Thread.sleep(5000);
	
	//capture the screenshot of home page
	TakesScreenshot ts=(TakesScreenshot)driver;
	File temp=ts.getScreenshotAs(OutputType.FILE);
	File perm=new File("./reports/dashboard"+timeStamp+".png");
	FileHandler.copy(temp,perm);
	
	//Capture the screenshot of web element
	WebElement recuritment=dsp.getRecruitmentlink();
	File tempsrc=recuritment.getScreenshotAs(OutputType.FILE);
	File permtrg=new File("reports/recuritment"+timeStamp+".png");
	FileHandler.copy(tempsrc, permtrg);
	
	
	}
	
}
