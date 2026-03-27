package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOptions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(3000);
		//locating listbox
		WebElement lb=driver.findElement(By.id("cars"));
		Select slc=new Select(lb);
		slc.selectByVisibleText("Audi");
		Thread.sleep(1000);
		slc.selectByVisibleText("Saab");
		Thread.sleep(1000);
		slc.selectByVisibleText("Volvo");
		slc.selectByVisibleText("Opel");
		System.out.println(slc.getFirstSelectedOption().getText());
		
		//all selected options
		
		List<WebElement> allops=slc.getAllSelectedOptions(); 
		for(WebElement we:allops) {
			System.out.println(we.getText());
		}
		
		Thread.sleep(3000);
		driver.quit();
		
		
		

	}

}
