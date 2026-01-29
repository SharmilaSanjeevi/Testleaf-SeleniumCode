package week4.day2homeassignments;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InteractionsWithCheckboxes {

	public static void main(String[] args) {
		//  Initialize ChromeDriver 
		ChromeDriver driver = new ChromeDriver();
		
		//Load the URL https://leafground.com/checkbox.xhtml 
		driver.get("https://leafground.com/checkbox.xhtml");
		
		//Maximize the browser window
		driver.manage().window().maximize();
		
		//Add an implicit wait to ensure the web page elements are fully loaded
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		
		//Click on the "Basic Checkbox.” 
		driver.findElement(By.xpath("//div[@id='j_idt87:j_idt89']/div[2]")).click();
		
		//Click on the "Notification Checkbox."
		driver.findElement(By.xpath("//div[@id='j_idt87:j_idt91']/div[2]")).click();
		
		// Verify that the expected message is displayed. 
		WebElement element = driver.findElement(By.xpath("//span[@class='ui-growl-title']"));
		if(element.isDisplayed()) {
			System.out.println("Expected message is displayed");
		}
		else {
			System.out.println("Expected message is not displayed");
		}
		
		//Click on your favorite language (assuming it's related to checkboxes).
		driver.findElement(By.xpath("(//div[@class='ui-chkbox ui-widget'])[1]")).click();
		
		//Click on the "Tri-State Checkbox."
		//WebElement element = driver.findElement(By.xpath("//div[@id='j_idt87:ajaxTriState']/div[2]"));
		WebElement element2 = driver.findElement(By.xpath("(//div[@class='col-12']//div)[24]"));
		element2.click();
		
		//Verify which tri-state option has been chosen.
		
		
		
		// Click on the "Toggle Switch."
		driver.findElement(By.xpath("//div[@id='j_idt87:j_idt100']/div[2]")).click();
		
		//Verify that the expected message is displayed
		WebElement element3 = driver.findElement(By.xpath("//span[@class='ui-growl-title']"));
		if(element3.isDisplayed()) {
			System.out.println("Expected message is displayed");
		}
		else {
			System.out.println("Expected message is not displayed");
		}
		
		
		// Verify if the Checkbox is disabled. 
		WebElement clickDisabledCheckbox = driver.findElement(By.xpath("//input[@name='j_idt87:j_idt102_input']"));
		boolean selected = clickDisabledCheckbox.isEnabled();
		System.out.println("The checkbox is disabled: "+selected);	
		
		// Select multiple options on the page (details may be needed)
		driver.findElement(By.id("j_idt87:multiple")).click();
		
		driver.findElement(By.xpath("(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[7]")).click();
		driver.findElement(By.xpath("(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[8]")).click();
		driver.findElement(By.xpath("(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[10]")).click();
		
		//Perform any additional actions or verifications required.
		driver.findElement(By.xpath("//a[@class='ui-selectcheckboxmenu-close ui-corner-all']")).click();
		
		
		//Close the web browser when done. 
		driver.quit();
		
	
		
		
	}
	
	


}
