package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.TestBase;
import pages.LoginPage;
import utils.ExcelUtil;

public class LoginTest extends TestBase {

	@DataProvider(name = "loginData")
	public Object[][] getData() {
		
		 String filePath = System.getProperty("user.dir") +
	                "\\src\\test\\resources\\testdata\\LoginData.xlsx";

		return ExcelUtil.getExcelData(filePath, "Login");

		};
	

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {

		LoginPage loginPage = new LoginPage(driver);
		loginPage.executeAllMethod(username, password);
	}

}


