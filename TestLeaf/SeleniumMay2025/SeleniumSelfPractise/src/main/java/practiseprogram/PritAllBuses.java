package practiseprogram;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PritAllBuses {

	public static void main(String[] args) throws InterruptedException {
		// Intialize the driver
		ChromeDriver driver = new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Load the URL
		driver.get("https://www.makemytrip.com/");
		
		Thread.sleep(3000);
		//close the popup
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		
		//Click on Buses
		driver.findElement(By.xpath("//span[text()='Buses']")).click();
		
		Thread.sleep(3000);
		//Click on respective place name at the bottom
		WebElement element = driver.findElement(By.xpath("//a[@class='blackText']"));
		driver.executeScript("arguments[0].click();", element);
		
		//print all the list of bus name
		List<WebElement> buses = driver.findElements(By.xpath("//p[@class='BusCard_listName__Lhdv5']"));
		System.out.println("Number of buses available: "+buses.size());
		List<String> allBuses = new ArrayList<String>();
		for (WebElement eachBus : buses) {
			String text = eachBus.getText();
			allBuses.add(text);
		}
		System.out.println(allBuses);
	}

}
