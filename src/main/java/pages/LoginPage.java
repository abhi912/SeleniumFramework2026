package pages;

import java.security.PrivateKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;

	private By userNameTextBox = By.xpath("//input[@id='Email']");
	private By passwordTextBox = By.xpath("//input[@id='Password']");
	private By submitCTAButton = By.xpath("//button[normalize-space()='Log in']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUserName(String userName) {

		driver.findElement(userNameTextBox).clear();
		driver.findElement(userNameTextBox).sendKeys(userName);
	}

	public void enterPasseord(String password) {
		
		driver.findElement(passwordTextBox).clear();
		driver.findElement(passwordTextBox).sendKeys(password);

	}

	public void submit() {
		
		driver.findElement(submitCTAButton).click();

	}
}
