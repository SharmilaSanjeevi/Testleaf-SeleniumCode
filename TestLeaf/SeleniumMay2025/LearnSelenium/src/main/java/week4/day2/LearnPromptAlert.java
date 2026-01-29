package week4.day2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnPromptAlert {

	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		ChromeDriver driver = new ChromeDriver();
				
		//Load the URL
		driver.get("https://www.leafground.com/alert.xhtml");
				
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Click the Simple alert
		//driver.findElement(By.xpath("(//span[text()='Show'])")).click();
		
		//Click the prompt Alert //UnhandledAlertException
		driver.findElement(By.xpath("(//span[text()='Show'])[5]")).click();
		
		Alert promptAlert = driver.switchTo().alert();
		
		//getText
		String text = promptAlert.getText();
		System.out.println("The alert text is: "+text);
		
		//sendKeys
		promptAlert.sendKeys("Selenium"); //value is not printing in the text box
		Thread.sleep(3000);
		
		//accept
		promptAlert.accept();
		

	}

}
