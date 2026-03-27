package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assign2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//by attribute
		driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Username:']")).sendKeys("sent");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("pass");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.get("https://github.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='flex-1']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='query-builder-test']")).sendKeys("selinium");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='ActionListContent ActionListContent--visual16 QueryBuilder-ListItem']")).click();
		
		
		//by text()
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[.='X Path']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[.='Login 3.0']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Javascript']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		Thread.sleep(2000);
		
		
		
		
		
		//by contains()
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(text(),'Shopping')]")).click();
		

	}

}
