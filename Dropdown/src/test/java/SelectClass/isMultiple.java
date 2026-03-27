package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class isMultiple {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(3000);
		Select slc1=new Select(driver.findElement(By.id("oldSelectMenu")));
		System.out.println(slc1.isMultiple());
		Select slc2=new Select(driver.findElement(By.id("cars")));
		System.out.println(slc2.isMultiple());
		
		
	}

}
