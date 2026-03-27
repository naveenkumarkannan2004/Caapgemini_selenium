package webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class orangeHRM {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		Thread.sleep(3000);
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		Thread.sleep(3000);
//		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
		
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("search_query")).sendKeys("hukum",Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a[id='video-title']")).click();

	}

}
