package swagLabs;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import objectrepository.baseClass;
import objectrepository.loginpage;

public class loginTest extends baseClass{
	@Test
	public void login() throws InterruptedException {
		//navigating
		driver.get("https://www.saucedemo.com/");
		
		//assigning driver to loginpage
		loginpage lp=new loginpage(driver);
		
		//login action
		lp.enterdetails("standard_user","secret_sauce");
		lp.clicklogin();
		//driver.quit();
}

}
