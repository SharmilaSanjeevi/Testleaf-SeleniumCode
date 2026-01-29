package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition extends BaseClass{
	
	
	@And("Load the url")
	public void load_the_url() {
		driver.get("http://leaftaps.com/opentaps/control/main");
	    
	}
	
	@Given("Enter the usernamr as {string}")
	public void enter_the_usernamr_as_demosalesmanager(String username) {
	    driver.findElement(By.id("username")).sendKeys(username);
	}

	@Given("Enter the password as {string}")
	public void enter_the_password_as_crmsfa(String password) {
	   driver.findElement(By.id("password")).sendKeys(password);
	}
	

	@When("Click on the Login button")
	public void click_on_the_login_button() {
	   driver.findElement(By.className("decorativeSubmit")).click(); 
	}

	@Then("It should navigate to the next page")
	public void it_should_navigate_to_the_next_page() {
	    System.out.println("Login successful");
	}

}
