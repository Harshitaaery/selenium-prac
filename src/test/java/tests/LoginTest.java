package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testValidLogin() {
		LoginPage lp = new LoginPage(driver);

		lp.enterUsername("vibe coded UI");
		lp.enterPassword("givemethejob");
		lp.clickLogin();
		System.out.println("Title of the page is: "+driver.getTitle());	
	    Assert.assertTrue(lp.isLoggedIn(), "Login did not reach the dashboard");
	}
	
	@Test
	public void testInvalidLogin() {
		LoginPage lp = new LoginPage(driver);

		lp.enterUsername("vibe coded UI");
		lp.enterPassword("hey");
		lp.clickLogin();	
		Assert.assertEquals(lp.getErrorMessage(), "Invalid user ID or password.");	
		}	
}
