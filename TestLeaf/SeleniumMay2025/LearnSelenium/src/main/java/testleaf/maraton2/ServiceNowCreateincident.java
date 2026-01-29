package testleaf.maraton2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.ui.Select;

public class ServiceNowCreateincident {

	public static void main(String[] args) {
		//1. Launch Servicenow application
		//WebDriverManager.chromedriver().setup();
		//WebDriverDecorator driver = new ChromeDriver();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://dev95553.service-now.com/navpage.do");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//2. Login with valid crendentials username as admin and password
		driver.findElement(By.id("user_name")).sendKeys("admin");
		driver.findElement(By.id("user_password")).sendKeys("Welcome@123");
		driver.findElement(By.id("sysverb_login")).click();
		
		//3. Click All
		/*Shadow shadow = new Shadow(driver);
		shadow.setImplicitWait(10);
		shadow.findElementByXpath("//div[@id='all']").click();
		
		//4. Click Incidents in Filter navigator
		shadow.findElementByXpath("//span[text()='Incidents']").click();
		
		//5. Click on create new option and fill the mandatory fields
		WebElement eleFrame = shadow.findElementByXpath(("//iframe[@title='Main Content']"));
		driver.switchTo().frame(eleFrame);
		driver.findElement(By.xpath("//button[text()='New']")).click();
		String text2 = driver.findElement(By.xpath("//input[@id='incident-number']")).getAttribute("value");
		
		System.out.println("Incident Number"+text2);
		driver.findElement(By.id("incident.short_description")).sendKeys("Created via Automation");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		driver.switchTo().defaultContent();
		
		//6. Verify teh newly created incident
		//(copy the incident number and paste it in search field and
		//enter then verify the instance number created or not)
		
		WebElement eleFrame2=shadow.findElementByXpath("//iframe[@id='gsft_main']");
		driver.switchTo().frame(eleFrame2);
		WebElement numberDropDown = driver.findElement(By.xpath("//select[@class='form-control default-focus-outline']"));
		Select numberDD=new Select(numberDropDown);
		numberDD.selectByVisibleText("Number");
		driver.findElement(By.xpath("(//input[@class='form-control'])[1]")).sendKeys(text2,Keys.ENTER);
		driver.switchTo().defaultContent();
		
		// Verify exists!
		WebElement eleFrame3=shadow.findElementByXpath("//iframe[@id='gsft_main']");
		driver.switchTo().frame(eleFrame3);
		
		Thread.sleep(6000);
		String text = driver.findElement(By.xpath("//a[text()='Number']/following::a[@class='linked formlink]")).getText();
		System.out.println("The verified incident is "+text+ "and both matches");*/
		
		
		

	}

}
