package dataProvider;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class orangeHrmLoginUsingdataprovider {
	WebDriver driver;
	@DataProvider(name="Logindata")
	Object[][] getCred(){
		return new Object[][] {
			{"Admin","admin123"}
		};
	}
	
	@Test(dataProvider  ="Logindata")
	public void login(String user,String pass) {
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Orange_pom.login l=new Orange_pom.login(driver);
		l.entercred(user, pass);
	}
	
}
