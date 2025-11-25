package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public By username = By.id("username");
	public By password = By.id("password");
	public By loginBtn = By.id("submit");

	public void enterUserName(String user) {

		driver.findElement(username).sendKeys(user);
	}

	public void enterPassword(String pass) {

		driver.findElement(password).sendKeys(pass);
	}

	public void clickLogin() {
		driver.findElement(loginBtn).click();
	}

	public void executeAllMethod(String uName, String pWord) {

		enterUserName(uName);
		enterPassword(pWord);
		clickLogin();
	}

}
