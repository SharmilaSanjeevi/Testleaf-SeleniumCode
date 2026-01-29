package self.learning;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllBusNames {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		WebElement activeElement = driver.switchTo().activeElement();
		activeElement.findElement(By.className("commonModal__close")).click();
		driver.findElement(By.xpath("//span[text()='Buses'][1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='View All']")).click();
		Set<String> allwindows = driver.getWindowHandles();
		List<String> newWindow = new ArrayList<String>(allwindows);
		Thread.sleep(2000);
		driver.switchTo().window(newWindow.get(1));
		driver.findElement(By.xpath("//span[contains(text(),'Bus')]")).click();
		
	}

}

