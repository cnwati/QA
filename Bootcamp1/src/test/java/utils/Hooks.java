package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	public static WebDriver driver;
	
	@Before
	public void setup() {
		if(driver==null) { //Pastikan driver hanya dibuat sekali
			String driverPath = System.getProperty("user.dir") + "/src/test/resources/drivers/chromedriver.exe";
			System.setProperty("webdriver.chrome.driver", driverPath);
			
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
	}
	
	@After
	public void teardown() {
		if(driver != null) {
			driver.quit();
			driver = null; //Reset driver setelah test selesai
		}
	}
}
