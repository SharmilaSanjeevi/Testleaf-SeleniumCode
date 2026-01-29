package week5.day2homeassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestNGAssignment extends ProjectSpecificMethod{
	
	
	@Test
	public void testngAssignments() throws InterruptedException {
		
		//Click on the toggle menu button from the left corner 
				driver.findElement(By.xpath("//button[@class='slds-button slds-context-bar__button slds-icon-waffle_container slds-show']")).click();
				Thread.sleep(5000);
				
				//Click View All and click Legal Entities from App Launcher 
				driver.findElement(By.xpath("//button[text()='View All']")).click();
				
				
				Thread.sleep(5000);
				 Actions action = new Actions(driver);
				 WebElement scrollEle = driver.findElement(By.xpath("//p[text()='Legal Entities']"));
				 action.scrollToElement(scrollEle).perform();
				 scrollEle.click();
				 
				 Thread.sleep(9000);
			
				  //Click on the Dropdown icon in the legal Entities tab  
				  driver.findElement(By.xpath("(//*[local-name()='svg'])[22]")).click();
				
				  Thread.sleep(3000);
				  //Click on New Legal Entity  
				  WebElement clickNewLegalEntity = driver.findElement(By.xpath("//span[text()='New Legal Entity']"));
				  driver.executeScript("arguments[0].click();", clickNewLegalEntity);
					
				  Thread.sleep(3000);
				  //Enter the Company name as 'TestLeaf'. 
				  driver.findElement(By.xpath("(//input[@class='slds-input'])[3]")).sendKeys("TestLeaf");
				  
				  //Enter Description as 'Salesforces'. 
				  driver.findElement(By.xpath("(//textarea[@class='slds-textarea'])[2]")).sendKeys("Salesforces");
				  
				  Thread.sleep(3000);
				  WebElement element = driver.findElement(By.xpath("(//div[contains(@class,'slds-combobox')])[2]"));
				  driver.executeScript("arguments[0].click();", element);
				  driver.findElement(By.xpath("//span[text()='Active']")).click();
					
				  //Click on Save
				  driver.findElement(By.xpath("//button[text()='Save']")).click();
				  
				  //Verify the Alert message (Complete this field) displayed for Name.
				 String text = driver.findElement(By.xpath("(//div[contains(@class,'slds-form-element__help')])[2]")).getText();
				 System.out.println("Alert message is: "+text);
	}


}
