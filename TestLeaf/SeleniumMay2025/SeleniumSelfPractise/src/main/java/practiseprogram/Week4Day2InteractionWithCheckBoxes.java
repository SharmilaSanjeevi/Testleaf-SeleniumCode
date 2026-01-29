package practiseprogram;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Week4Day2InteractionWithCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		// Initialize ChromeDriver
		ChromeDriver driver = new ChromeDriver();
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		//Load the URL https://leafground.com/checkbox.xhtml 
		driver.get("https://leafground.com/checkbox.xhtml");
		
		//Add an implicit wait to ensure the web page elements are fully loaded 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// Click on the "Basic Checkbox.” 
		driver.findElement(By.xpath("//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default']")).click();
		
		//Click on the "Notification Checkbox." 
		driver.findElement(By.xpath("//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default']")).click();
		
		//Verify that the expected message is displayed. 
		String text = driver.findElement(By.xpath("//span[@class='ui-growl-title']")).getText();
		System.out.println("Notification Checkbox: "+text);
		if(text.equals("Checked")) {
			System.out.println("Expected message Checked is displayed");
		}
		else {
			System.out.println("Expected message Checked is not displayed");
		}
		
		Thread.sleep(5000);
		
		//Click on your favorite language (assuming it's related to checkboxes).
		driver.findElement(By.xpath("//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default']")).click();
		
		//Click on the "Tri-State Checkbox.
		driver.findElement(By.xpath("(//div[@class='ui-chkbox-box ui-widget ui-corner-all ui-state-default'])[5]")).click();
		
		//doubt needs to be checked
		//Verify which tri-state option has been chosen.
		//String text2 = driver.findElement(By.xpath("//div[@class='ui-growl-message']")).getText();
		String text2=driver.findElement(By.xpath("//span[@class='ui-growl-title']")).getText();
		System.out.println("Chosen Tri State option is: " + text2);
		
		// Click on the "Toggle Switch."
		driver.findElement(By.xpath("//div[@class='ui-toggleswitch-slider']")).click();
		String text3 = driver.findElement(By.xpath("//span[@class='ui-growl-title']")).getText();
		System.out.println("Toogle Switch: "+text3);
		
		//Verify that the expected message is displayed. 
		if(text3.equals("Checked")) {
			System.out.println("Expected messaged Checked is displayed");
		}
		else {
			System.out.println("Expected message checked is not displayed");
		}
		
		// Verify if the Checkbox is disabled.
		WebElement element = driver.findElement(By.xpath("//input[@name='j_idt87:j_idt102_input']"));
		if(!element.isEnabled()) {
			System.out.println("Checkbox is disabled");
		}
		else {
			System.out.println("Checkbox is enabled");
		}
		
		
	}

}
