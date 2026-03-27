package selenium_package;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args){
		// Step 1 Launch the Browser
		WebDriver driver = new ChromeDriver();
		// Step 2 navigate to web page
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(3000);																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																											"Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);     
//		Thread.sleep(4000);
//		//verification
//		WebElement homepage = driver.findElement(By.xpath("//h6"));
//		if(homepage.isDisplayed()) {
//			System.out.println("The home page is displayed:Status - PASS");
//		}
//		else {
//			System.out.println("The home page is not displayed: Status - Failed");
//		}
	
		
	}
}
