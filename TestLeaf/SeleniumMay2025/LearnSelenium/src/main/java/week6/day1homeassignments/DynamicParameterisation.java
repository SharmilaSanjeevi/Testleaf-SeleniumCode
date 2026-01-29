package week6.day1homeassignments;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DynamicParameterisation extends BaseClass{
	
	@DataProvider(name="fetch")
	public String[][] setDatas(){
		String[][] data = new String[1][1];
		data[0][0]="Sales Automation by Muthu";
		return data;
	}
	
	@Test(dataProvider="fetch")
	public void createEntityName(String legalEntityName) throws InterruptedException {
		System.out.println(legalEntityName);
		//Enter Name as 'Salesforce Automation by *Your Name*'(Parameterized value)
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@name='Name']")).sendKeys(legalEntityName);
		
		Thread.sleep(5000);
		//Click save and 
		driver.findElement(By.xpath("//button[@name='SaveEdit']")).click();
		
		Thread.sleep(5000);
		//verify Legal Entity Name 
		String text2 = driver.findElement(By.xpath("//span[@class='toastMessage slds-text-heading--small forceActionsText']")).getText();
		System.out.println("Legal Entity Name is: "+text2);
		
	
		
}

}
