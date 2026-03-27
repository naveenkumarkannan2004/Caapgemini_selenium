package extentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Orange_pom.dashBoardPage;
import Orange_pom.login;
import generic_utility.ListenersImplementation;
import generic_utility.WebDriverUtility;
import generic_utility.screenShotUtility;
import orange_pom_base.base_class;
@Listeners(ListenersImplementation.class)
public class testReportsUsingUtility extends base_class{
	@Test
	public void test() throws InterruptedException {
		//WebDriver driver=new ChromeDriver();
//		WebDriverUtility wu=new WebDriverUtility(driver);
//		login lp=new login(driver);
//		dashBoardPage dsp=new dashBoardPage(driver);
//		screenShotUtility ssu=new screenShotUtility();

//		wu.configMaximizedBrowser();
//		wu.waitForElementsToLoad(10);
//		wu.navigateToApplication("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		lp.entercred("Admin", "admin12");
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		
		
		
		
		
		
		//!driver.getCurrentUrl().contains("dashboard")

        
		
	} 

}
