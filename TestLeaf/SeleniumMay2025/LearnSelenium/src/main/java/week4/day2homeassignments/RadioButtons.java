package week4.day2homeassignments;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtons {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.leafground.com/radio.xhtml");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		
		//Select 'Your most favourite browser' from the radio buttons 
		WebElement chromeBrowser = driver.findElement(By.xpath("(//input[@name='j_idt87:console1']/following::span)[1]"));
		chromeBrowser.click();
		chromeBrowser.click();
		
		//Click on a radio button, then click on the same radio button again to verify that it becomes ‘unselected’. 
		 Thread.sleep(5000);
		 WebElement clickAgainChromeBrowser = driver.findElement(By.xpath("//input[@name='j_idt87:console1']"));
		 boolean selected = clickAgainChromeBrowser.isSelected();
		 System.out.println("The same radio button is: "+selected);
		 
		 
		//Identify the radio button that is initially selected by default. 
		WebElement checkedRadioBrowser = driver.findElement(By.xpath("(//input[@name='j_idt87:console2'])[3]"));
		boolean status = checkedRadioBrowser.isSelected();
		System.out.println("Find the default select radio button: Safari "+status);
		
		//Check and select the age group (21-40 Years) if not already selected.
		WebElement element = driver.findElement(By.xpath("(//input[@name='j_idt87:age'])[2]"));
		//System.out.println(element.isSelected());
		if(!element.isSelected()) {
			driver.findElement(By.xpath("//input[@name='j_idt87:age']/following::span[2]")).click();
		}
		else {
			System.out.println("The age 21-40 is already selected");
		}
	}

}
