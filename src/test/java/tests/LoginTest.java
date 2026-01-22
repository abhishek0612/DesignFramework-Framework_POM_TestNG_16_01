package tests;

import org.testng.annotations.Test;

import Pages.LoginPage;
import base.BaseTest;

public class LoginTest extends BaseTest{
	
	@Test
	public void testvalidlogin() {
		
		LoginPage loginpage =new LoginPage(driver);
		
		loginpage.enterusername("standard_user");
		loginpage.enterpassword("secret_sauce");
		loginpage.loginbutton();
		String pageTitle = driver.getTitle();
		System.out.println(pageTitle);
		
	}

} 
