package XML;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

public class LoginUsingXML {
	@Test
	public void login() throws SAXException, IOException, ParserConfigurationException {
		Document file=DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new File("./src/main/resources/XML/loginxml.xml"));
		String username=file.getElementsByTagName("UsernameField").item(0).getTextContent();
		String password=file.getElementsByTagName("passwordField").item(0).getTextContent();
		String loginbtn=file.getElementsByTagName("loginButton").item(0).getTextContent();
		String userLoc=username.split(":")[0];
		String userLocValue=username.split(":")[1];
		String passLoc=password.split(":")[0];
		String passLocValue=password.split(":")[1];
		String loginLoc=loginbtn.split(":")[0];
		String loginLocValue=loginbtn.split(":")[1];

		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		if(userLoc.equals("name")) {
			driver.findElement(By.name(userLocValue)).sendKeys("Admin");
			
		}
		if(passLoc.equals("name")) {
			driver.findElement(By.name(passLocValue)).sendKeys("admin123");
			
		}
		if(loginLoc.equals("css")) {
			driver.findElement(By.cssSelector(loginLocValue)).click();
		}

	}
}
