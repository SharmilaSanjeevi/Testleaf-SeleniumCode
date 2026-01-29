package testleaf.maraton3;

import org.openqa.selenium.By;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class EditAccount extends BaseClass{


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
        
        //Thread.sleep(1000);
        //select "Sales" from the App Launcher.
        driver.findElement(By.xpath("//p[text()='Sales']")).click();
        
        Thread.sleep(3000);
        //Click on the "Opportunity" tab.
        driver.findElement(By.xpath("(//*[local-name()='svg'])[9]")).click();
        
        Thread.sleep(3000);
      
        //Search for the Opportunity 'Salesforce Automation by Your Name'.
        WebElement element = driver.findElement(By.xpath("(//span[@class='slds-truncate'])[7]"));
		driver.executeScript("arguments[0].click();", element);
		
		Thread.sleep(3000);
		//.Click on the Dropdown icon and
		driver.findElement(By.xpath("(//button[contains(@class,'slds-button slds-button_icon-border-filled')])[1]")).click();
		
		//select 'Edit'
		driver.findElement(By.xpath("//span[text()='Edit']")).click();
		
		//Click on the Close Date calender icon
		driver.findElement(By.xpath("//input[@name='CloseDate']")).click();
		
		//Choose the close date as Tomorrow's date.
		driver.findElement(By.xpath("(//span[@class='slds-day'])[7]")).click();
		
		//Issue
		//Select 'Stage' as 'Perception Analysis'.
		driver.findElement(By.xpath("(//button[@class='slds-combobox__input slds-input_faux fix-slds-input_faux slds-combobox__input-value'])[2]")).click();
		driver.findElement(By.xpath("(//span[text()='Perception Analysis'])[3]")).click();
		
		Thread.sleep(3000);
		
		//Select 'Delivery/Installation Status' as 'In Progress'.
		// Scroll to 'Delivery/Installation Status' and click dropdown
		Actions act = new Actions(driver);
		WebElement scrollEle = driver.findElement(By.xpath("//label[text()='Delivery/Installation Status']/following::button[1]"));
		act.scrollToElement(scrollEle).perform();
		scrollEle.click();
		
		driver.findElement(By.xpath("//span[text()='In progress']")).click();
		
		//Enter Description as 'SalesForce'.
		driver.findElement(By.xpath("//textarea[@class='slds-textarea']")).sendKeys("SalesForce");
		
		//Click on 'Save' and
		driver.findElement(By.xpath("(//button[text()='Save'])[2]")).click();
		
		//verify the Stage as 'Perception Analysis'.
		/*String stageValue = driver.findElement(By.xpath("//span[@class='uiOutputText']")).getText();

		if(stageValue.equals("Perception Analysis")) {
		    System.out.println(" Stage is correctly set to: " + stageValue);
		} else {
		    System.out.println(" Stage is NOT set correctly. Found: " + stageValue);
		}*/
    }

}
