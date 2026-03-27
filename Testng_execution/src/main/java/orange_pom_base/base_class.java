package orange_pom_base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import Orange_pom.Pim_configuration;
import Orange_pom.addCandidate;
import Orange_pom.dashBoardPage;
import Orange_pom.login;
import Orange_pom.logoutPage;
import generic_utility.WebDriverUtility;
import generic_utility.fileUtility;
@Listeners(generic_utility.ListenersImplementation.class)
public class base_class {
	public WebDriver driver;
	FileInputStream fis;
	Properties prop;
	fileUtility fiu=new fileUtility();
	String Browser;
	WebDriverUtility wdu;
	login l;
	public dashBoardPage dbg;
	logoutPage lo;
	public Pim_configuration pc;
	public addCandidate ac;
	@BeforeSuite
	public void configbeforeSuite() {
		Reporter.log("--Executing suite--",true );
	}
	@BeforeTest
	public void configbeforeTest() {
		Reporter.log("--Executing test--",true);
	}
	@Parameters("BROWSER")
	@BeforeClass
	public void configbeforeclass() throws Exception {
		Reporter.log("--Executing class--",true);
		Browser=fiu.getPropertyKeyValue("browser");
		if(Browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		else if(Browser.contains("edge")) {
			driver=new EdgeDriver();
		}
		else if(Browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}
		wdu=new WebDriverUtility(driver);
		l=new login(driver);
		dbg=new dashBoardPage(driver);
		lo=new logoutPage(driver);
		pc=new Pim_configuration(driver);
		ac=new addCandidate(driver);
		wdu.configMaximizedBrowser();
		wdu.waitForElementsToLoad(10);
		
	}
	@BeforeMethod
	public void configbeforemethod() throws Exception {
		Reporter.log("--Executing method--" ,true);
		String URL=fiu.getPropertyKeyValue("url");
		String validUserName=fiu.getPropertyKeyValue("username");
		String validPassword=fiu.getPropertyKeyValue("password");
		
		//login
		wdu.navigateToApplication(URL);
		l.entercred(validUserName, validPassword);
		
		//pim
		
		
		
	}
	@AfterSuite
	public void configaftersuite() {
		Reporter.log("--Suite done--" ,true);
	}
	@AfterTest
	public void configaftertest() {
		Reporter.log("--Test done--",true );
	}
	@AfterClass
	public void configafterclass() {	
		Reporter.log("--Class done--",true);
		wdu.closingBrowserWindow();
	}
	@AfterMethod
	public void configaftermethod() {
		Reporter.log("--Class done--",true);
		//lo.logout();
        
	}

}
