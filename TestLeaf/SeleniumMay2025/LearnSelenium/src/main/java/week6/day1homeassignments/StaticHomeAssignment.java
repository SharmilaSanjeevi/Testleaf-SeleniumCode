package week6.day1homeassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class StaticHomeAssignment extends BaseClass {
	
	@Parameters({"companyName", "description"})
	@Test
	public void staticHomeAssignement(String CName, String desc ) throws InterruptedException {
	  
	    //Enter the Company name as 'TestLeaf'. 
	    driver.findElement(By.xpath("(//input[@class='slds-input'])[3]")).sendKeys(CName);
	    
	    //Enter Description as 'Salesforces'. 
	    driver.findElement(By.xpath("(//textarea[@class='slds-textarea'])[2]")).sendKeys(desc);
	    
	    Thread.sleep(3000);
	    //Select Status as 'Active' 
	    WebElement element = driver.findElement(By.xpath("(//div[contains(@class,'slds-combobox')])[2]"));
		driver.executeScript("arguments[0].click();", element);
		driver.findElement(By.xpath("//span[text()='Active']")).click();
	    
	    //Click on Save 
	    driver.findElement(By.xpath("//button[text()='Save']")).click();
	    
	    //Verify the Alert message (Complete this field) displayed for Name 
	     //String text2 = driver.findElement(By.xpath("//div[@class='slds-form-element__help']//span")).getText();
	     
	     String text2 = driver.findElement(By.xpath("(//div[contains(@class,'slds-form-element__help')])[2]")).getText();
	    System.out.println(text2);
	   
		
		
	}

	    
			
	
}
