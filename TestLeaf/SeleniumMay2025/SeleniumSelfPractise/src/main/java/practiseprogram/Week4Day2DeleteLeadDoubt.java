package practiseprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Week4Day2DeleteLeadDoubt {

	public static void main(String[] args) throws InterruptedException {
		// Initialize the WebDriver (ChromeDriver). 
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		
		//Maximize the browser window. 
		driver.manage().window().maximize();
		
		//Load the URL http://leaftaps.com/opentaps/.
		driver.get("http://leaftaps.com/opentaps");
		
		//Enter a username and password.
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
				
		//Click the "Login" button. 
		driver.findElement(By.className("decorativeSubmit")).click();
				
		//Click on the "CRM/SFA" link.
		driver.findElement(By.linkText("CRM/SFA")).click();
		
		//Click the "Leads" link.
		driver.findElement(By.linkText("Leads")).click();
		
		//Click "Find leads."
		driver.findElement(By.xpath("//a[text()='Find Leads']")).click();
		
		//Click on the "Phone" tab. 
		driver.findElement(By.xpath("//span[text()='Phone']")).click();
		
		//Enter the phone number. 
		driver.findElement(By.xpath("//input[@name='phoneNumber']")).sendKeys("9876543210");
		
		//Click the "Find leads" button.
		driver.findElement(By.xpath("//button[text()='Find Leads']")).click();
		
		//doubt
		//Capture the lead ID of the first resulting lead. 
		String text = driver.findElement(By.xpath("(//a[@class='linktext'])[4]")).getText();
		System.out.println("Lead ID: "+text);
		
		Thread.sleep(3000);
		
		//Click the first resulting lead.
		driver.findElement(By.xpath("//a[text()='10290']")).click();
		
		Thread.sleep(3000);
		
		//Click the "Delete" button. 
		driver.findElement(By.xpath("//a[text()='Delete']")).click();
		
		//Click "Find leads" again. 
		driver.findElement(By.xpath("//a[text()='Find Leads']")).click();
		
		//Enter the captured lead ID.
		driver.findElement(By.xpath("//input[@name='id']")).sendKeys(text);
		
		//Click the "Find leads" button. 
		driver.findElement(By.xpath("//button[text()='Find Leads']")).click();
		
		//Verify the presence of the message "No records to display" in the Lead List. This message confirms the successful deletion. 
		String text2 = driver.findElement(By.xpath("//div[@class='x-paging-info']")).getText();
		if(text2.equals("No records to display")) {
			System.out.println("Successful Deletion");
		}else {
			System.out.println("Not Deleted successfully");
		}
		
		//Close the browser. 
		//driver.close();
		
		
		
		
		
		
		

	}

}
