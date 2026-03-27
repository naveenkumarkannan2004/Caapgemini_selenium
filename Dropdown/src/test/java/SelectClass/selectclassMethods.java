package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectclassMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(3000);
		WebElement dd=driver.findElement(By.id("Skills"));
		Select slc=new Select(dd);
		//by Index
		slc.selectByIndex(9);
		Thread.sleep(2000);
		//by value
		slc.selectByValue("Adobe InDesign");
		Thread.sleep(2000);
		//by visible text
		slc.selectByVisibleText("Adobe Photoshop");
		Thread.sleep(2000);
		
		//by contains visible text
		slc.selectByContainsVisibleText("Analy");
		
		Thread.sleep(3000);
		driver.quit();

	}

}
