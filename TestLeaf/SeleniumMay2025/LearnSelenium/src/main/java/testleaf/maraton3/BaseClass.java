package testleaf.maraton3;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

public class BaseClass {

	public ChromeOptions option;
	public ChromeDriver driver;
	public String filename;
	
	@Parameters({"URL","username","password"})
	@BeforeMethod
	public void preConditions(String url, String uName, String pWord) throws InterruptedException {
		option = new ChromeOptions();
		option.addArguments("guest");
		driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//Load the URL: https://login.salesforce.com.
        driver.get("https://login.salesforce.com/");
        
        //Enter the username as vidyar@testleaf.com
        driver.findElement(By.id("username")).sendKeys(uName);
        
        //Enter the password as Sales@123
        driver.findElement(By.id("password")).sendKeys(pWord);
        
        //Click on the Login button.
        driver.findElement(By.id("Login")).click();
 
        Thread.sleep(6000);
        
        //Click on the toggle menu button in the left corner.
        driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
        
        Thread.sleep(2000);
        
        //Click on "View All" and
        driver.findElement(By.xpath("//button[text()='View All']")).click();
        
        //select "Sales" from the App Launcher.
        driver.findElement(By.xpath("//p[text()='Sales']")).click();
        
        Thread.sleep(8000);
        //Click on the "Opportunity" tab
        driver.findElement(By.xpath("(//*[local-name()='svg'])[9]")).click();
        
        Thread.sleep(3000);

	}
	
	@AfterMethod
	public void postConditions() {
		driver.quit();

	}
	
	@DataProvider(name="fetch")
	public String[][] setDatas() throws IOException{
		String[][] readData = ReadExcelHA.readData(filename);
		return readData;
	}
}
