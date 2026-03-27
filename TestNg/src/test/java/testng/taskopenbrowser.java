package testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class taskopenbrowser {
	WebDriver driver=null;
	@Parameters("browser")
	@Test
	@BeforeClass
	public void beforeclass(String browser) {
//		ChromeOptions copt=new ChromeOptions();
//		copt.addArguments("--incognito");
//		copt.addArguments("--headless");
//		EdgeOptions eopt=new EdgeOptions();
//		eopt.addArguments("--inprivate");
//		eopt.addArguments("--headless"); 
//		FirefoxOptions fopt=new FirefoxOptions();
//		fopt.addArguments("--private");
//		fopt.addArguments("--headless");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new OperaDriver(copt);
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver(fopt);
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver(eopt);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
	}
}
