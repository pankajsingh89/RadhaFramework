package base;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;


public class TestBase {

	// hooks
	// config file

	public WebDriver driver;

	public TestBase(){
		ConfigReader.loadConfig();
	}

	
	@BeforeMethod()
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ConfigReader.getProperty("url"));
		
	}
	
	@AfterMethod()
	public void tearDown() {
		driver.quit();
	}


}
