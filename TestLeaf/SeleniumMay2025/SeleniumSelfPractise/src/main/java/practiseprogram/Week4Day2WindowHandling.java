package practiseprogram;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Week4Day2WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		//  Initialize ChromeDriver 
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		
		// Maximize the browser window
		driver.manage().window().maximize();
		
		//Load the URL (http://leaftaps.com/opentaps/control/login) 
		driver.get("http://leaftaps.com/opentaps/");
		
		//Add an implicit wait to ensure the webpage elements are fully loaded
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//Enter a username and password.
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
				
		//Click the "Login" button. 
		driver.findElement(By.className("decorativeSubmit")).click();
				
		//Click on the "CRM/SFA" link.
		driver.findElement(By.linkText("CRM/SFA")).click();
		
		//Click on the Contacts button.
		driver.findElement(By.linkText("Contacts")).click();
		
		// Click on Merge Contacts.
		driver.findElement(By.linkText("Merge Contacts")).click();
		
		// Click on the widget of the "From Contact". 
		driver.findElement(By.xpath("//img[@alt='Lookup']")).click();
		
		Thread.sleep(3000);
		Set<String> allWindows = driver.getWindowHandles();
		List<String> listOfWindow = new ArrayList<String>(allWindows);
		driver.switchTo().window(listOfWindow.get(1));
		System.out.println(driver.getTitle());
		
		//Click on the first resulting contact. 
		driver.findElement(By.xpath("(//a[@class='linktext'])[1]")).click();
		
		Thread.sleep(2000);
		driver.switchTo().window(listOfWindow.get(0));
		System.out.println(driver.getTitle());
		
		Thread.sleep(3000);
		
		//Click on the widget of the "To Contact". 
		driver.findElement(By.xpath("(//img[@alt='Lookup'])[2]")).click();
		
		Thread.sleep(3000);
		Set<String> allWindows1 = driver.getWindowHandles();
		List<String> listOfWindow1 = new ArrayList<String>(allWindows1);
		driver.switchTo().window(listOfWindow1.get(1));
		
		//Click on the second resulting contact. 
		driver.findElement(By.xpath("(//a[@class='linktext'])[6]")).click();
		
		Thread.sleep(2000);
		driver.switchTo().window(listOfWindow.get(0));
		
		// Click on the Merge button. 
		driver.findElement(By.linkText("Merge")).click();
		
		// Accept the alert.
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		//Verify the title of the page.
		String title = driver.getTitle();
		System.out.println("The title of the page is: "+title);
		
		
		
		
		
		
		
		
		
		

	}

}
