package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginFunctionality {

	public static void main(String[] args) {
		// Launch the browser
		EdgeDriver driver = new EdgeDriver();
		
		// Load the URL
		driver.get("http://leaftaps.com/opentaps/control/main");
		
		// Maximize the browser
		driver.manage().window().maximize();
		
		// Enter the username
		// Find the element - findElement()
		// Enter the value in as text field - sendKeys()
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		
		// Enter the password
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		
		// click on the Login button
		driver.findElement(By.className("decorativeSubmit")).click();
		
		// if the element is mismatch NoSuchElementException will throw - interview question

	}

}
