package self.learning;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickGoogleSuggestion {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://www.google.co.in");
		WebElement searchBox=driver.findElement(By.name("q"));
		searchBox.sendKeys("Games of Thrones");
		Thread.sleep(5000);
		List<WebElement> searchSuggestions = driver.findElements(By.xpath("//ul[@role='listbox']//following::li"));
		int position=0;
		for(WebElement webElement:searchSuggestions) {
			System.out.println(webElement.getText());
			position++;
			if(position==3) {
				webElement.click();
				break;
			}
		}

	}

}
