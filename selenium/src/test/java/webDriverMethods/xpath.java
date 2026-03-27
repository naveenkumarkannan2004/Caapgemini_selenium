package webDriverMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@placeholder='Username:']")).sendKeys("sent");
//		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("pass");
//		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		
//		driver.get("https://github.com/");
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[@class='flex-1']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@id='query-builder-test']")).sendKeys("selinium");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[@class='ActionListContent ActionListContent--visual16 QueryBuilder-ListItem']")).click();
//		
//		
//		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//section[.='X Path']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//section[.='Login 3.0']")).click();
//		
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		List<WebElement> radio=driver.findElements(By.xpath("//input[@type='radio']"));
//		for(WebElement r:radio) {
//			r.click();
//			Thread.sleep(2000);
//		}
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[contains(.,'Shopping')]")).click();
		
		
		//by starts with
//		driver.get("https://www.ebay.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[starts-with(@role,'combob')]")).sendKeys("toys");
//		
//		//by ends-with
//		driver.get("https://www.ebay.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[ends-with(@role,'box')]")).sendKeys("toysend");
		
		//by multi att.
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("DIGITAL DOWNLOADS")).click();
		
		//by surrondings
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//a[.='Build your own computer']/../..//input")).click();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[.='14.1-inch Laptop']/parent::h2/following::div[@class='add-info']/child::div[@class='buttons']/child::input")).click();
		
		
		
		
//		driver.close();
		
		
	}

}
