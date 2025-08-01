package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.InventoryPage;
import pages.LoginPage;
import utils.Hooks;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {
	WebDriver driver; //WebDriver tidak langsung diinisialisasi
	LoginPage loginPage;
	InventoryPage inventoryPage;

	public LoginSteps() {
		this.driver = Hooks.driver; //Mengambil driver dari Hooks
	}

	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
		driver.get("https://www.saucedemo.com/");
		loginPage = new LoginPage(driver); //inisialisasi setelah driver siap
		inventoryPage = new InventoryPage(driver);
	}

	@When("I enter username {string} and password {string}")
	public void i_enter_username_and_password(String username, String password) {
		
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
	}

	@When("I click the login button")
	public void i_click_the_login_button() {
		loginPage.clickLogin();
	}

	@Then("I should be redirected to the inventory page")
	public void i_should_be_redirected_to_the_inventory_page() {
		Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());
	}

	@Then("I should see an error message {string}")
	public void i_should_see_an_error_message(String errorMessage) {
		Assert.assertEquals(errorMessage, loginPage.getErrorMassage());
	}
}