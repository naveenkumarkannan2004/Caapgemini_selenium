package json;


import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Map;
import java.util.Properties;

import javax.swing.plaf.basic.BasicPasswordFieldUI;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginUsingJson {
	WebDriver driver;
	@Test
	public void login() throws IOException {
		String data=new String(Files.readAllBytes(Paths.get("./src/main/resources/JSON/loginjson.json")));
		JSONObject obj=new JSONObject(data);
		JSONObject loginpage=obj.getJSONObject("login");
		String userTextField = loginpage.getString("un");
		String passwordField=loginpage.getString("pass");
		String loginButton=loginpage.getString("loginbtn");
		
		String[] userloc=userTextField.split(":");
		String[] passloc=passwordField.split(":");
		String[] loginbtn=loginButton.split(":");
		
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		if(userloc[0].equals("name")) {
			driver.findElement(By.name(userloc[1])).sendKeys("Admin");
			
		}
		if(passloc[0].equals("name")) {
			driver.findElement(By.name(passloc[1])).sendKeys("admin123");
			
		}
		if(loginbtn[0].equals("cssSelector")) {
			driver.findElement(By.cssSelector(loginbtn[1])).click();
			
		}
		
		
	}
	
}
