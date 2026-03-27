package webDriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class hrm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(6000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
		
		Thread.sleep(6000);
		driver.findElement(By.xpath("//span[.='Recruitment']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("md");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@name='middleName']")).sendKeys("afreeth");
		Thread.sleep(5000);
		driver.findElement(By.name("lastName")).sendKeys("afreeth");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@placeholder='Type here']")).sendKeys("af@gmail.com");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[.='Recruitment']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-check oxd-checkbox-input-icon']/../..//input")).click();
		
		
		
		
		//driver.close();
		

	}

}
