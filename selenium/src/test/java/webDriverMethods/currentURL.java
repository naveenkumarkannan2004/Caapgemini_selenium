package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class currentURL {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://student.qspiders.com/");
		Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl());
		driver.get("https://amazon.com");
		Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(6000);
		System.out.println(driver.getPageSource());
		driver.close();

	}

}
