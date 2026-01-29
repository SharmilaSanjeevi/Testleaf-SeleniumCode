package practiseprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Week4Day2EditLead {

	public static void main(String[] args) throws InterruptedException {
		// Initialize the WebDriver (ChromeDriver).
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		
		//Maximize the browser window. 
		driver.manage().window().maximize();
		
		//Load the URL http://leaftaps.com/opentaps/. 
		driver.get("http://leaftaps.com/opentaps/");
		
		//Enter a username and password.
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
						
		//Click the "Login" button. 
		driver.findElement(By.className("decorativeSubmit")).click();
						
		//Click on the "CRM/SFA" link.
		driver.findElement(By.linkText("CRM/SFA")).click();
		
		//Click on the Leads Button. 
		driver.findElement(By.linkText("Leads")).click();
		
		//Click on Create Lead.
		driver.findElement(By.linkText("Create Lead")).click();
		
		//Enter the CompanyName Field Using Xpath.
		driver.findElement(By.xpath("(//input[@name='companyName'])[2]")).sendKeys("TestLeaf");
		
		//Enter the FirstName Field Using Xpath.
		driver.findElement(By.xpath("(//input[@name='firstName'])[3]")).sendKeys("Test");
		
		//Enter the LastName Field Using Xpath. 
		driver.findElement(By.xpath("(//input[@name='lastName'])[3]")).sendKeys("Leaf");
		
		//Enter the FirstName (Local) Field Using Xpath. 
		driver.findElement(By.xpath("//input[@name='firstNameLocal']")).sendKeys("LeafTest");
		
		//Enter the Department Field Using any Locator of Your Choice. 
		driver.findElement(By.xpath("//input[@id='createLeadForm_departmentName']")).sendKeys("CSE");
		
		//Enter the Description Field Using any Locator of your choice.
		driver.findElement(By.xpath("//textarea[@id='createLeadForm_description']")).sendKeys("Selenium");
		
		//Enter your email in the E-mail address Field using the locator of your choice. 
		driver.findElement(By.xpath("//input[@id='createLeadForm_primaryEmail']")).sendKeys("abc@gmail.com");
		
		//Select State/Province as NewYork Using Visible Text. 
		WebElement stateDropDown = driver.findElement(By.id("createLeadForm_generalStateProvinceGeoId"));
		Select valueFromSateDrop = new Select(stateDropDown);
		valueFromSateDrop.selectByVisibleText("New York");
		
		//Click on the Create Button. 
		driver.findElement(By.xpath("//input[@value='Create Lead']")).click();
		
		Thread.sleep(3000);
		
		//Click on the edit button. 
		driver.findElement(By.xpath("//a[text()='Edit']")).click();
		
		Thread.sleep(4000);
		
		//Clear the Description Field. 
		driver.findElement(By.xpath("//textarea[@id='updateLeadForm_description']")).clear();
		
		//Fill the Important Note Field with Any text. 
		driver.findElement(By.xpath("//textarea[@id='updateLeadForm_importantNote']")).sendKeys("Learn Selenium");
		
		//Click on the update button. 
		driver.findElement(By.xpath("//input[@value='Update']")).click();
		
		//Get the Title of the Resulting Page.  
		System.out.println("Title of the resultiong page is: "+driver.getTitle());
		
		//Close the browser window. 
		//driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
