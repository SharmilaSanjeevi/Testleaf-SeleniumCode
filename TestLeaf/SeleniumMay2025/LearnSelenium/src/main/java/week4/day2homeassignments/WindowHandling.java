package week4.day2homeassignments;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(option);
		driver.get("http://leaftaps.com/opentaps/control/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		driver.findElement(By.className("decorativeSubmit")).click();
		driver.findElement(By.linkText("CRM/SFA")).click();
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.linkText("Merge Contacts")).click();
		driver.findElement(By.xpath("//img[@alt='Lookup'][1]")).click();
		Thread.sleep(5000);
		Set<String> setWindowHandles = driver.getWindowHandles();
        List<String> listWindowHandles = new ArrayList<String> (setWindowHandles);
        driver.switchTo().window(listWindowHandles.get(1));
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//a[text()='janani']")).click();
		Thread.sleep(5000);
		driver.switchTo().window(listWindowHandles.get(0));
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//img[@alt='Lookup'])[2]")).click();
		Set<String> setWindowHandles1 = driver.getWindowHandles();
        List<String> listWindowHandles1 = new ArrayList<String> (setWindowHandles1);
        driver.switchTo().window(listWindowHandles1.get(1));
		driver.findElement(By.xpath("//a[text()='janani']")).click();
		driver.switchTo().window(listWindowHandles.get(0));
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Merge']")).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		System.out.println(driver.getTitle());
		

	}

}
