package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	private By usernameTextBox = By.id("username");
	private By passwordTextBox = By.id("password");
	private By loginButton = By.xpath("//*[@id=\"submit\"]");
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUsername() {
		driver.findElement(usernameTextBox).clear();
		driver.findElement(usernameTextBox).sendKeys("student");
	}

	public void enterPassword() {
		driver.findElement(passwordTextBox).clear();
		driver.findElement(passwordTextBox).sendKeys("Password123");
	}

	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
}
