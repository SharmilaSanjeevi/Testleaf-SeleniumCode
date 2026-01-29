package testleaf.maraton3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import week6.day1DataProvider.ReadExcel;

import java.io.IOException;
import java.time.Duration;

public class CreateAccount extends BaseClass{
	
	
	@BeforeTest
	public void setValues() {
		filename="SalesAppLogin";
	}
	
	
	@Test(dataProvider="fetch")
    public void createAccount() throws InterruptedException {
    	
    	
        //Click on the "New" button.
        WebElement element = driver.findElement(By.xpath("//span[text()='New Opportunity']"));
		driver.executeScript("arguments[0].click();", element);
		
		Thread.sleep(3000);
        
        //Enter the Opportunity name as 'Salesforce Automation by Your Name.
        driver.findElement(By.xpath("//input[@name='Name']")).sendKeys("Salesforce Automation by Muthu");
        
        //Enter Amount as 75,000
        driver.findElement(By.xpath("//input[@name='Amount']")).sendKeys("75,000");
        
        //Choose the close date as Today.
        driver.findElement(By.xpath("//input[@name='CloseDate']")).click();
        driver.findElement(By.xpath("(//span[@class='slds-day'])[5]")).click();
        
        //Select 'Stage' as 'Need Analysis'
        driver.findElement(By.xpath("(//button[contains(@class,'slds-combobox__input')])[2]")).click();
        driver.findElement(By.xpath("//span[text()='Needs Analysis']")).click();
        
        //Click on the 'Save' button and 
        driver.findElement(By.xpath("(//button[text()='Save'])[2]")).click();
        
        //verify the Opportunity Name.
        String toastMessage = driver.findElement(By.xpath("//span[@class='toastMessage slds-text-heading--small forceActionsText']")).getText();
        System.out.println(toastMessage);
     
        if(toastMessage.contains("Muthu")) {
        	System.out.println("The Opportunity name is verified");
        }
        else {
        	System.out.println("The Opportunity name is not matched");
        }
   
        //Assert.assertTrue(toastMessage.contains(accountName),"Verify the Account name");*/
    }

}
