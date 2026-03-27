package webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getMeth {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://amazon.com/");
		Thread.sleep(3000);
		String s=driver.getTitle();
		System.out.println(s);

	}

}
