package week4.day2homeassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class InteractionFieldsButtonsDropDowns {

	public static void main(String[] args) {
		
		//Initialize the WebDriver (ChromeDriver). 
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(option);
		
		//Load the URL http://leaftaps.com/opentaps/.
		driver.get("http://leaftaps.com/opentaps/");
		
		//Maximize the browser window. 
		driver.manage().window().maximize();
		
		//Enter the Username as "DemoSalesManager" and the Password as "crmsfa".
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		
		//Click on the Login Button. 
		driver.findElement(By.className("decorativeSubmit")).click();
		
		//Click on the CRM/SFA Link. 
		driver.findElement(By.linkText("CRM/SFA")).click();
		
		//Click on the Leads Button.
		driver.findElement(By.xpath("//a[text()='Leads']")).click();
		
		//Click on Create Lead.
		driver.findElement(By.xpath("//a[text()='Create Lead']")).click();
		
		//Enter the CompanyName Field Using Xpath.
		driver.findElement(By.xpath("//input[@id='createLeadForm_companyName']")).sendKeys("TestLeaf");
		
		//Enter the FirstName Field Using Xpath.
		driver.findElement(By.xpath("(//input[@name='firstName'])[3]")).sendKeys("Muthu Prakash");
		
		//Enter the LastName Field Using Xpath.
		driver.findElement(By.xpath("(//input[@name='lastName'])[3]")).sendKeys("S");
		
		//Enter the FirstName (Local) Field Using Xpath. 
		driver.findElement(By.xpath("//input[@name='firstNameLocal']")).sendKeys("Muthu");
		
		//Enter the Department Field Using any Locator of Your Choice. 
		driver.findElement(By.xpath("//input[@name='departmentName']")).sendKeys("Computer Science");
		
		//Enter the Description Field Using any Locator of your choice. 
		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys("Selenium");
		
		//Enter your email in the E-mail address Field using the locator of your choice. 
		driver.findElement(By.xpath("(//input[@name='primaryEmail'])[4]")).sendKeys("muthu123@gmail.com");
		
		//Select State/Province as NewYork Using Visible Text. 
		WebElement stateDropDown = driver.findElement(By.xpath("//select[@name='generalStateProvinceGeoId']"));
		Select dropdown = new Select(stateDropDown);
		dropdown.selectByVisibleText("New York");
		
		//Click on the Create Button. 
		driver.findElement(By.xpath("//input[@value='Create Lead']")).click();
		
		//Click on the edit button. 
		driver.findElement(By.xpath("//a[text()='Edit']")).click();
		
		//Clear the Description Field. 
		driver.findElement(By.xpath("//textarea[@name='description']")).clear();
		
		//Fill the Important Note Field with Any text. 
		driver.findElement(By.xpath("//textarea[@name='importantNote']")).sendKeys("Selenium Web Automation");
		
		//Click on the update button. 
		driver.findElement(By.xpath("//input[@value='Update']")).click();
		
		//Get the Title of the Resulting Page. 
		System.out.println(driver.getTitle());
		
		//Close the browser window. 
		driver.close();
		
		
	}

}
