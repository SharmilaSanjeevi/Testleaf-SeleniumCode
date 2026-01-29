package self.learning;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintTheGoogleSuggestions {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.google.co.in");
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("Game of Thrones");
		List<WebElement> searchSuggestions = 
				driver.findElements(By.xpath("//ul[@role='listbox']//following::li"));
		for (WebElement webElement : searchSuggestions) {
			System.out.println(webElement.getText());
			
		}

	}

}
