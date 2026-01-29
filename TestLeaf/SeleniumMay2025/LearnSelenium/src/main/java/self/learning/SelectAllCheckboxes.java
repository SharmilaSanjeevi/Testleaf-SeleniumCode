package self.learning;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectAllCheckboxes {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		List<WebElement> allCheckBoxes = driver.findElements(By.id("//input[@id='ohrmList_chkSelectAll']"));
		for (WebElement webElement : allCheckBoxes) {
			webElement.click();
		}

	}

}
