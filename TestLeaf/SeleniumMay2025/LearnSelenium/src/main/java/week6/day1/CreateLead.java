package week6.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class CreateLead extends BaseClass {

	@DataProvider(name="fetch")
	public String[][] setDatas(){
		String[][] data = new String[2][3];
		data[0][0]="Amazon";
		data[0][1]="Sanjeevi";
		data[0][2]="P";
		
		data[1][0]="Zoho";
		data[1][1]="Sanjai";
		data[1][2]="M";
		return data;
	}
	
	@Test(dataProvider="fetch")
	public void createLead(String company, String firstName, String lastName) {
		
		
		driver.findElement(By.linkText("Create Lead")).click();
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys(company);
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys(firstName);
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys(lastName);
		driver.findElement(By.name("submitButton")).click();
		
}
}






