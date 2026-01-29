package week4.day2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowHandlingClassAssignment {

	public static void main(String[] args) {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.irctc.co.in/");
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		driver.findElement(By.xpath("//a[contains(text(),'FLIGHTS')]")).click();
		Set<String> allWindows = driver.getWindowHandles();
		List<String> newWindow = new ArrayList<String>(allWindows);
		driver.switchTo().window(newWindow.get(1));
		String childWindowName = driver.getTitle();
		System.out.println("Child Window name is: "+childWindowName);
		driver.switchTo().window(newWindow.get(0));
		driver.close();
		System.out.println("Parent window closed successfully");
	}

}
