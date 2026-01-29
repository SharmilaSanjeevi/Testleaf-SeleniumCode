package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateLeafFunction {

	public static void main(String[] args) {
		
		//Launch the Browser
		EdgeDriver driver = new EdgeDriver();
		
		//Load the URL
		driver.get("http://leaftaps.com/opentaps/control/main");
		
		//Enter the username
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		
		//Enter the password
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		
		//Click on the Login button - click()
		driver.findElement(By.className("decorativeSubmit")).click();
		
		//Click the crm/sfa link
		driver.findElement(By.linkText("CRM/SFA")).click();
		
		//Click on the Leads
		driver.findElement(By.linkText("Leads")).click();
		
		//Click on the CreateLead link
		driver.findElement(By.linkText("Create Lead")).click();
		
		//Enter the companyname
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys("ABC");
		
		//Enter the Firstname
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys("Raj");
		
		//Enter the LastName
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys("M");
		
		//Step1: Find the element
		WebElement sourceDropDown = driver.findElement(By.id("createLeadForm_dataSourceId"));
		
		//Step2: Create an Object Select
		Select dropdown = new Select(sourceDropDown);
		
		//Step3: Use the method to select the options
		//selectByIndex
		//dropdown.selectByIndex(3);
		
		//SelectByValue
		//dropdown.selectByValue("LEAD_EMPLOYEE");
		
		//select by the text
		dropdown.selectByVisibleText("Existing Customer");
		
		//Click on the CreateLead button
		driver.findElement(By.name("submitButton")).click();
		
	}

}
