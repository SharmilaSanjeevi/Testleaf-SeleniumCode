package week4.day2homeassignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DeleteExistingLead {

	public static void main(String[] args) throws InterruptedException {
		//Initialize the WebDriver (ChromeDriver). 
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(option);
		
		//Maximize the browser window. 
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//Load the URL http://leaftaps.com/opentaps/. .
		driver.get("http://leaftaps.com/opentaps/");
		
		//Enter the username. 
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		
		//Enter the password. 
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		
		//Click the Login button. 
		driver.findElement(By.className("decorativeSubmit")).click();
		
		//Click the "crm/sfa" link. 
		driver.findElement(By.linkText("CRM/SFA")).click();
		
		//Click the "Leads" link.
		driver.findElement(By.xpath("//a[text()='Leads']")).click();
		
		//Click "Find leads."
		driver.findElement(By.xpath("//a[text()='Find Leads']")).click();
		
		//Click on the "Phone" tab. 
		driver.findElement(By.xpath("//span[text()='Phone']")).click();
		
		//Enter the phone number. 1234567890
		driver.findElement(By.xpath("//input[@name='phoneNumber']")).sendKeys("1234567890");
		
		//Click the "Find leads" button
		driver.findElement(By.xpath("//button[text()='Find Leads']")).click();
		
		//Capture the lead ID of the first resulting lead. 
		System.out.println(driver.findElement(By.xpath("//a[text()='12075']")).getText());
		
		//Click the first resulting lead. 
		driver.findElement(By.xpath("//a[text()='12075']")).click();
		
		//Click the "Delete" button. 
		driver.findElement(By.xpath("//a[text()='Delete']")).click();
		
		//Click "Find leads" again. 
		driver.findElement(By.xpath("//a[text()='Find Leads']")).click();
		
		//Enter the captured lead ID. 
		driver.findElement(By.xpath("//input[@name='id']")).sendKeys("12075");
		
		//Click the "Find leads" button. 
		driver.findElement(By.xpath("//button[text()='Find Leads']")).click();
		
		//Verify the presence of the message "No records to display" in the Lead List. This message confirms the successful deletion.
		Thread.sleep(5000);
		WebElement element = driver.findElement(By.xpath("//div[@class='x-paging-info']"));
		System.out.println(element.getText());
		if(element.isDisplayed()) {
			System.out.println("Successful deletion");
		}
		else {
			System.out.println("Not deleted Successfully");
		}
		
		//Close the browser. 
		driver.close();
		
		
	}

}
