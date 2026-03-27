package SelectClass;

import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class deselectMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(3000);
		Select slc=new Select(driver.findElement(By.id("select-multiple-native")));
		slc.selectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(1000);
		slc.selectByVisibleText("John Hardy Women's L...");
		Thread.sleep(1000);
		slc.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(1000);
		slc.selectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(3000);
		
		//de select
		slc.deselectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(1000);
		//by index
		slc.deselectByIndex(3);
		Thread.sleep(1000);
		//by value
		slc.deselectByValue("Mens Cotton Jacket");
		Thread.sleep(1000);
		slc.deselectByVisibleText("Mens Casual Slim Fit...");
		
		
		//all options
		List<WebElement> allOpt=slc.getOptions();
		for(WebElement we:allOpt) {
			System.out.println(we.getText());
		}
		
		slc.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(1000);
		slc.selectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(3000);
		
		
		//first selected option
		
		System.out.println(slc.getFirstSelectedOption().getText());
		
		//all selected option
		List<WebElement> sopt=slc.getAllSelectedOptions();
		for(WebElement we:sopt) {
			System.out.println(we.getText());
		}
		slc.deselectAll();
		
		System.out.println();
		System.out.println(slc.isMultiple());
		

		
		Thread.sleep(5000);
		driver.quit();
	}

}
