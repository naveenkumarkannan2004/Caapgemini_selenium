package swagLabs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import ObjectRepo_pagefactory.loginpage;

public class loginPageFactory {
	WebDriver driver;
	@Test
	public void login() {
		driver=new ChromeDriver();
		loginpage lp=new loginpage(driver);
		lp.enterUrl("https://www.saucedemo.com/");
		lp.enterCredentials("standard_user", "secret_sauce");
		lp.clickloginbtn();
	}

}
