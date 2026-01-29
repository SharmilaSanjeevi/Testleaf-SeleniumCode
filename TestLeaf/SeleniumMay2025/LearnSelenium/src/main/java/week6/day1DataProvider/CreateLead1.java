package week6.day1DataProvider;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateLead1 extends BaseClass1 {
	
	
	@DataProvider(name="fetch")
	public String[][] setDatas() throws IOException{
	String[][] readData = ReadExcel.readData();
	return readData;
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
