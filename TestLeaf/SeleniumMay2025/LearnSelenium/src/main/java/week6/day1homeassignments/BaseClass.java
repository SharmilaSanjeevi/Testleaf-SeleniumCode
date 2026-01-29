package week6.day1homeassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;


public class BaseClass {

	public ChromeOptions options;
	public ChromeDriver driver;
	
	@Parameters({"URL", "username", "password"})
	@BeforeMethod
	public void preConditions(String url, String uName, String pass ) throws InterruptedException {
	 options = new ChromeOptions();
	 options.addArguments("--disable-notifications");
	 driver = new ChromeDriver(options);
		
		//Login to https://login.salesforce.com
		driver.get(url);
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Enter the credentials and login
		driver.findElement(By.id("username")).sendKeys(uName);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.id("Login")).click();
		Thread.sleep(6000);
		
		//Click on the toggle menu button from the left corner 
		driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
				
		Thread.sleep(5000);
		//Click View All and click Legal Entities from App Launcher 
		driver.findElement(By.xpath("(//button[@class='slds-button'])[2]")).click();
			
				
		Thread.sleep(5000);
		//To scroll down
		Actions act = new Actions(driver);
		WebElement scrollEle = driver.findElement(By.xpath("//p[text()='Legal Entities']"));
		act.scrollToElement(scrollEle).perform();
		scrollEle.click();
				
	    Thread.sleep(10000);
	    //Click on the Dropdown icon in the legal Entities tab
	    driver.findElement(By.xpath("(//*[local-name()='svg'])[22]")).click();
			    
		Thread.sleep(6000);
		//Click on New Legal Entity
		WebElement clickNewLegalEntity = driver.findElement(By.xpath("//span[text()='New Legal Entity']"));
		driver.executeScript("arguments[0].click();", clickNewLegalEntity);
			    
		Thread.sleep(9000);
	}
	
	@AfterMethod
	public void postCondition() {
		driver.quit();
		}
}
