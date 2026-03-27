package webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
//		driver.get("https://google.com");
//		Thread.sleep(2000);
//		driver.findElement(By.id("APjFqb")).sendKeys("selenium",Keys.ENTER);
//		Thread.sleep(2000);
		//driver.findElement(By.className("recaptcha-checkbox-border")).sendKeys(keys.CLI)
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("search_query")).sendKeys("selenium",Keys.ENTER);
		Thread.sleep(2000);
		//driver.findElement(By.name("search_query")).sendKeys("selenium",Keys.ENTER);
		driver.findElement(By.linkText("Sign in")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("identifier")).sendKeys("naveenkumarkannan2004",Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.linkText("Help")).click();
		
		
		
	}

}
