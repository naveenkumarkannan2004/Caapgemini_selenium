package testng;

import java.lang.reflect.Method;

import org.testng.annotations.Test;

import genericUtility.baseClass;

public class demoTest extends baseClass{
	@Test(priority = 0)
	public void login(Method m1) {
		System.out.println("executing "+m1);
	}
	@Test(dependsOnMethods = "login")
	public void addemp(Method m2) {
		System.out.println("executing "+m2);
	}
	@Test(dependsOnMethods = "login")
	public void logout(Method m3) {
		System.out.println("executing "+m3);
	}
}
