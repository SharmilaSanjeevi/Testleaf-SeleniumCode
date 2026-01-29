package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SalesForceLogin {
	
	public ChromeOptions options;
	public ChromeDriver driver;
	
	//Login to https://login.salesforce.com
	@Given("Launch browser")
	public void launch_browser() {
		options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
	    driver.manage().window().maximize();
	}

	@And("Load url")
	public void load_url() {
		driver.get("https://login.salesforce.com");
	    
	}
	@Given("Enter the usernamr as vidyar@testleaf.com")
	public void enter_the_usernamr_as_vidyar_testleaf_com() {
		driver.findElement(By.id("username")).sendKeys("vidyar@testleaf.com");
	    
	}

	@Given("Enter the password as Sales@{int}")
	public void enter_the_password_as_sales(Integer int1) {
		driver.findElement(By.id("password")).sendKeys("Sales@123");
	}
	
	@When("Click on the Login button")
	public void click_on_the_login_button() {
		driver.findElement(By.id("Login")).click();
	}

	@Then("It should navigate to the next page")
	public void it_should_navigate_to_the_next_page() {
	    System.out.println("Login successful");
	}
	
	//Click on toggle menu button from the left corner 
	@When("Click on toggle menu button from the left corner ")
	public void click_on_toggle_menu_button_from_the_left_corner() {
		driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
	}
	
	@Then("Menu button expanded successfully")
	public void menu_button_expanded_successfully() {
		System.out.println("Menu button expanded successfully");
	}
	
	// Click view All and 
	@When("Click on View All")
	public void click_on_view_all() {
		driver.findElement(By.xpath("//button[text()='View All']")).click();
	}
	
	@Then("App Launcher popup displayed")
	public void app_launcher_popup_displayed() {
		System.out.println("App Launcher popup displayed");
	}
	
	//click Sales from App Launcher
	@When("Click on Sales")
	public void click_on_sales() {
		driver.findElement(By.xpath("//p[text()='Sales']")).click();
	}
	
	@Then("Sales home screen loaded successfully")
	public void sales_home_screen_loaded_successfully() {
		System.out.println("Sales home screen loaded successfully");
	}

	//Click on Accounts tab 
	@When("Click on Account tab")
	public void account_tab() throws InterruptedException {
		Thread.sleep(8000);
		driver.findElement(By.xpath("(//*[local-name()='svg'])[13]")).click();
	}
	
	@Then("New Account opened sucessfully")
	public void new_account_opened_sucessfully() {
		System.out.println("New Account opened sucessfully");
	}
	
	//Click on New button
	@When("Click on New Account button")
	public void click_on_new_account_button() throws InterruptedException {
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[text()='New Account']")).click();
	}
	
	@Then("New Account popup opened sucessfully")
	public void new_account_popup_opened_sucessfully() {
		System.out.println("New Account popup opened sucessfully");
	}
	
	// Enter 'your name' as account name
	@And("Enter the account name as Muthu")
	public void enter_the_account_name_as_muthu(String name) {
		driver.findElement(By.name("Name")).sendKeys("Muthu");
	}
	
	// Select Ownership as Public   
	@And("Click on the Ownership dropdown")
	public void click_on_the_ownership_dropdown() {
		driver.findElement(By.xpath("(//button[contains(@class,'slds-combobox__input')])[4]")).click();
	}
	
	@And("Select Ownership as Public")
	public void select_ownership_as_muthu() {
		driver.findElement(By.xpath("//span[text()='Public']")).click();
	}
	
	//Click save and   
	@When("Click on Save button")
	public void click_on_save_button() throws InterruptedException {
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//button[text()='Save'])[2]")).click();
	}
	
	//verify Account name
	@Then("Account name verified successfully")
	public void account_name_verified_sucessfully() {
		String text = driver.findElement(By.name("Name")).getText();
		System.out.println("Account name verified successfully "+text);
	}
	
}
