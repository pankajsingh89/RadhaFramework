package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.TestBase;
import pages.LoginPage;

public class LoginTest extends TestBase {

	@DataProvider(name = "loginData")
	public Object[][] getData() {

		return new Object[][] {

				{ "student", "Password123" },
				{ "Pankaj", "admin" }

		};
	}

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.executeAllMethod(username, password);
	}

}


