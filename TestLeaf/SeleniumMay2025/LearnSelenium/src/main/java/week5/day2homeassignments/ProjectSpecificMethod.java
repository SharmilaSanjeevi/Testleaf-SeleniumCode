package week5.day2homeassignments;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ProjectSpecificMethod {
	
	public ChromeOptions options;
	public ChromeDriver driver;
	
	@BeforeMethod
	public void preCondition() throws InterruptedException {
		options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);
	    driver.manage().window().maximize();
		
		//Login to https://login.salesforce.com  
		driver.get("https://login.salesforce.com");
		
		//Username: dilip@testleaf.com 
		driver.findElement(By.id("username")).sendKeys("vidyar@testleaf.com");
		
		//Password: testleaf@2024 
		driver.findElement(By.id("password")).sendKeys("Sales@123");
		driver.findElement(By.id("Login")).click();
		
		Thread.sleep(10000);	 	
   }
	
	@AfterMethod
	public void postCondition() {
		driver.quit();
	}
}
