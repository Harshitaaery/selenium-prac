package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testValidLogin() {T
		LoginPage lp = new LoginPage(driver);

		lp.enterUsername("student");
		lp.enterPassword("Password123");
		lp.clickLogin();
		System.out.println("Title of the page is: "+driver.getTitle());	
		Assert.assertEquals(driver.getTitle(), "Logged In Successfully | Practice Test Automation");
	}
}
