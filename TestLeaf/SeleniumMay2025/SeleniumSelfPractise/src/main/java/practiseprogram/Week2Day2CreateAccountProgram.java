package practiseprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Week2Day2CreateAccountProgram {

	public static void main(String[] args) throws InterruptedException {
		// Initialize the WebDriver (ChromeDriver).
				/*ChromeOptions option = new ChromeOptions();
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
				
				//Click on the "Accounts" tab. 
				driver.findElement(By.linkText("Accounts")).click();
				
				//Click on the "Create Account" button. 
				driver.findElement(By.linkText("Create Account")).click();
				
				//Enter an account name.
				driver.findElement(By.id("accountName")).sendKeys("PrakashMuthu");
				
				//Enter a description as "Selenium Automation Tester." 
				driver.findElement(By.name("description")).sendKeys("Selenium Automation Tester");
				
				//Select "ComputerSoftware" as the industry. 
				WebElement industryDropdown = driver.findElement(By.name("industryEnumId"));
				Select valueFromIndustryDrop = new Select(industryDropdown);
				valueFromIndustryDrop.selectByVisibleText("Computer Software");
				
				//Select "S-Corporation" as ownership using SelectByVisibleText.
				WebElement ownershipDropDown = driver.findElement(By.name("ownershipEnumId"));
				Select valueFromOwnerShipDrop = new Select(ownershipDropDown);
				valueFromOwnerShipDrop.selectByVisibleText("S-Corporation");
				
				//Select "Employee" as the source using SelectByValue.
				WebElement sourceDrop = driver.findElement(By.name("dataSourceId"));
				Select valueFromSourceDrop = new Select(sourceDrop);
				valueFromSourceDrop.selectByValue("LEAD_EMPLOYEE");
				
				//Select "eCommerce Site Internal Campaign" as the marketing campaign using SelectByIndex. 
				WebElement marketingDrop = driver.findElement(By.name("marketingCampaignId"));
				Select valueFromMarketingDrop = new Select(marketingDrop);
				valueFromMarketingDrop.selectByIndex(5);
				
				//Select "Texas" as the state/province using SelectByValue. 
				WebElement stateDrop = driver.findElement(By.name("generalStateProvinceGeoId"));
				Select valueFromStateDrop = new Select(stateDrop);
				valueFromStateDrop.selectByValue("TX");
				
				//Click the "Create Account" button. 
				driver.findElement(By.className("smallSubmit")).click();
				
				Thread.sleep(3000);
				//Verify that the account name is displayed correctly. 
				String text = driver.findElement(By.xpath("(//span[@class='tabletext'])[3]")).getText();
				System.out.println(text);
				if(text.contains("Prakash")) {
					System.out.println("Account name is correct");
				}
				else {
					System.out.println("Account name is not correct");
				}
				
				//Close the browser window.
				//driver.close();
				*/
				
		
		//-------------------------------------------------------------------------------------
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(option);
		driver.get("http://leaftaps.com/opentaps/");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("crmsfa");
		driver.findElement(By.className("decorativeSubmit")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("CRM/SFA")).click();
		driver.findElement(By.linkText("Accounts")).click();
		driver.findElement(By.linkText("Create Account")).click();
		driver.findElement(By.id("accountName")).sendKeys("XYZ");
		driver.findElement(By.name("description")).sendKeys("Selenium Automation Tester.");
		WebElement element = driver.findElement(By.name("industryEnumId"));
		Select industryDropdown = new Select(element);
		industryDropdown.selectByVisibleText("Computer Software");
		WebElement element2 = driver.findElement(By.name("ownershipEnumId"));
		Select ownershipDropdown = new Select(element2);
		ownershipDropdown.selectByVisibleText("Corporation");
		WebElement element3 = driver.findElement(By.name("dataSourceId"));
		Select sourceDropdown = new Select(element3);
		sourceDropdown.selectByValue("LEAD_EMPLOYEE");
		WebElement element4 = driver.findElement(By.id("marketingCampaignId"));
		Select marketCampaign = new Select(element4);
		marketCampaign.selectByIndex(5);
		WebElement element5 = driver.findElement(By.id("generalStateProvinceGeoId"));
		Select generateState = new Select(element5);
		generateState.selectByValue("TX");
		WebElement element6 = driver.findElement(By.className("smallSubmit"));
		element6.click();
		String text = driver.findElement(By.xpath("(//span[@class='tabletext'])[3]")).getText();
		System.out.println(text);
		if(text.contains("XYZ")) {
			System.out.println("Account name is correct"+text);
		}
		else {
			System.out.println("Account name is not correct");
		}
		
		
		
		
		
		
		
		
		

	}

}
