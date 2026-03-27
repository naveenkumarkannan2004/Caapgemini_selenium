package Package_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class launchPackage {
	public static void main(String[] args) {
		//RemoteWebDriver driver=new ChromeDriver();
		
		//WebDriver driver1=new FirefoxDriver();
		
		String v="firefox";
		WebDriver driver;
		if(v.contains("chrome")) {
			driver=new ChromeDriver();
		}
		else if(v.contains("edge")) {
			driver=new EdgeDriver();
		}
		else if(v.contains("firefox")){
			driver=new FirefoxDriver();     
		}
		
	}
}
