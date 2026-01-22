package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeMethod
	public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	String url="https://www.saucedemo.com/";
	driver.get(url);
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver !=null) {
			driver.quit();
			
		}
		
	}

}
