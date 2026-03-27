package webDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class manage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//1.window()-> Window<I>
		Window win= driver.manage().window();
		win.maximize();
		Thread.sleep(2000);
		win.minimize();
		Thread.sleep(2000);
		win.fullscreen();
		System.out.println(win.getSize());
		Dimension d=new Dimension(1500,500);
		win.setSize(d);
		Thread.sleep(2000);
		System.out.println(win.getPosition());
		Thread.sleep(2000);
		win.setPosition(new Point(400,200));
		Thread.sleep(2000);
		System.out.println(win.getPosition());
		
		
		//2.
		

	}

}
