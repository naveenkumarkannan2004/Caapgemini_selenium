package webDriverMethods;

import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class linktext {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Orders")).click();
//		driver.get("https://www.google.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Gmail")).click();
//		Thread.sleep(2000);
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(3000);
//		driver.findElement(By.partialLinkText("")).click();
//		
//		driver.get("https://www.flipkart.com/");
//		Thread.sleep(2000);
//		
//		driver.findElement(By.className("b3wTlE")).click();
//		Thread.sleep(2000);
//		
//		driver.findElement(By.partialLinkText("Login")).click();
		
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.className("ico-register")).click();
		
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		List<WebElement> links=driver.findElements(By.tagName("a"));
		for(WebElement l:links) {
			String n=l.getText();
			System.out.println(n);
			l.click();
			Thread.sleep(3000);
			driver.get("https://www.google.com/");
		    Thread.sleep(3000);
			
			
		    
		}
		

	}

}
