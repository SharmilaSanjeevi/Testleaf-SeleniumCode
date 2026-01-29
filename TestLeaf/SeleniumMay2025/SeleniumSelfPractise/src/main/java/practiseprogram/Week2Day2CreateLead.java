package practiseprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Week2Day2CreateLead {

	public static void main(String[] args) {
		// Initialize the WebDriver (ChromeDriver). 
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		
		ChromeDriver driver = new ChromeDriver(option);
		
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
		
		//Click on the "Leads" tab.
		driver.findElement(By.linkText("Leads")).click();
		
		//Click on the "Create Lead" button. 
		driver.findElement(By.linkText("Create Lead")).click();
		
		//Enter a FirstName. 
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys("Muthu");
		
		//Enter a LastName. 
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys("S");
		
		//Enter a CompanyName. 
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys("TestLeaf");
		
		//Enter a Title 
		driver.findElement(By.id("createLeadForm_generalProfTitle")).sendKeys("Selenium");
		
		//Click the "Create Lead" button. 
		driver.findElement(By.name("submitButton")).click();
		
		//Verify that the Title is displayed correctly. 
		String text = driver.findElement(By.id("viewLead_generalProfTitle_sp")).getText();
		System.out.println(text);
		if(text.equals("Selenium")) {
			System.out.println("Title is correct: "+text);
		}
		else {
			System.out.println("Title is incorrect");
		}
		
		//Close the browser window. 
		//driver.close();
		
	

	}

}
