package Object_repo_orangeHRM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class testcase3 {
	public WebDriver driver;
	public testcase3(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(name="username")
	WebElement username;
	@FindBy(name="password")
	WebElement password;
	@FindBy(xpath="//button[.=' Login ']")
	WebElement login;
	
	public void entrUrl(String url) {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
	}
	public void login(String un,String pass) {
		username.sendKeys(un);
		password.sendKeys(pass);
		login.click();
	}
	
	
	

}
