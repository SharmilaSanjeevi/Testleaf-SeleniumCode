package testleaf.maraton2;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ServiceNowTestCase2 {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		// Launch ServiceNow application
		driver.get("https://dev209663.service-now.com");
		driver.manage().window().maximize();

		//Login with valid credentials username as admin and password 
		driver.findElement(By.id("user_name")).sendKeys("admin");
		driver.findElement(By.id("user_password")).sendKeys("qy/Q6A=vOM3x");
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
		//Click-All Enter Service catalog in filter navigator and press enter or Click the ServiceCatalog
		//Shadow shadow = new Shadow(driver);
		//shadow.setImplicitWait(10);
	}

}
