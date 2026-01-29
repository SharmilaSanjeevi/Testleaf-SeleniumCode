package testleaf.maraton3;

import org.openqa.selenium.By;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.time.Duration;

public class DeleteAccount {


    public static void main(String[] args) throws InterruptedException {
    	
    	//Launch the browser.
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
        //Load the URL: https://login.salesforce.com.
        driver.get("https://login.salesforce.com/");
        
        //Enter the username as vidyar@testleaf.com
        driver.findElement(By.id("username")).sendKeys("vidyar@testleaf.com");
        
        //Enter the password as Sales@123.
        driver.findElement(By.id("password")).sendKeys("Sales@123");
        
        //Click on the Login button.
        driver.findElement(By.id("Login")).click();
        
        Thread.sleep(6000);
        //Click on the toggle menu button in the left corner.
        driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
        
        Thread.sleep(2000);
        //Click on "View All" and 
        driver.findElement(By.xpath("//button[text()='View All']")).click();
        
        Thread.sleep(1000);
        //select "Sales" from the App Launcher.
        driver.findElement(By.xpath("//p[text()='Sales']")).click();
        
        Thread.sleep(3000);
        //Click on the "Opportunity" tab.
        driver.findElement(By.xpath("(//*[local-name()='svg'])[9]")).click();
        
        Thread.sleep(3000);
        
        //Search for the Opportunity 'Salesforce Automation by Your Name'.
        WebElement element = driver.findElement(By.xpath("(//span[@class='slds-truncate'])[6]"));
		driver.executeScript("arguments[0].click();", element);
		
		Thread.sleep(3000);
		
		//Click on the Dropdown icon and 
		driver.findElement(By.xpath("(//button[contains(@class,'slds-button slds-button_icon-border-filled')])[1]")).click();
		
		//select 'Delete'
		driver.findElement(By.xpath("//span[text()='Delete']")).click();
		
		driver.findElement(By.xpath("(//span[text()='Delete'])[2]")).click();
		
		//Verify whether the Opportunity is deleted using the Opportunity Name.
		String text = driver.findElement(By.xpath("//span[@class='toastMessage slds-text-heading--small forceActionsText']")).getText();
		System.out.println("text");
		
		if(text.contains("Muthu")) {
		System.out.println("Opportunity name is deleted");	
		}
		else {
			System.out.println("Opportunity name is not deleted");
		}
        
    }


}
