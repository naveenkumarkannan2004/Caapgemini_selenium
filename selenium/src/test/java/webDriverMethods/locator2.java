package webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://leetcode.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Explore")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Premium")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("lc-footer")).click();
		
	}

}
