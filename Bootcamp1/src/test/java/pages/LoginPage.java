package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver){
		this.driver = driver;
	}
	
	private By usernameField = By.xpath("//input[@data-test='username']");
//			id("user-name");
	private By passwordField = By.xpath("//input[@data-test='password']");
//	id("password");
	private By loginButton = By.cssSelector("[data-test='login-button']");
//			id("login-button");
	private By errorMassage = By.xpath("//h3[@data-test='error']");
	
	public void enterUsername(String username){
		driver.findElement(usernameField).sendKeys(username);
	}
	
	public void enterPassword(String password){
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void clickLogin(){
		driver.findElement(loginButton).click();
	}
	
	public String getErrorMassage(){
		return driver.findElement(errorMassage).getText();
	}
	
	
}
