package Object_repo_orangeHRM;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class baseClass {
	
	public WebDriver driver;
	public FileInputStream f1;
	public loginpage lp;
	public Properties prop;
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("--Executing suite--",true );
	}
	@BeforeTest
	public void beforeTest() {
		Reporter.log("--Executing test--",true);
	}
	@BeforeClass
	public void beforeclass() throws IOException {
		f1=new FileInputStream("./src/main/java/commondata/commonData.properties");
		prop=new Properties();
		prop.load(f1);
		String browser=prop.getProperty("browser");
		if(browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		
		else if(browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}
		
		else if(browser.contains("edge")){
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp=new loginpage(driver);
		
		
	}
	
	
	@BeforeMethod
	public void beforemethod() {
		String url=prop.getProperty("url");
		String un=prop.getProperty("username");
		String pass=prop.getProperty("password");
		lp.enterCredentials(un,pass);
		Reporter.log("--Executing class--" ,true);
		
	}
	@AfterSuite
	public void aftersuite() {
		Reporter.log("--Suite done--" ,true);
	}
	@AfterTest
	public void aftertest() {
		Reporter.log("--Test done--",true );
	}
	@AfterClass
	public void afterclass() {
		
		
		Reporter.log("--Class done--",true);
	}
	}
