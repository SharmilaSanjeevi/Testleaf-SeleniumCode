package week4.day1;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintNumberOfLinks {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		//System.out.println(allLinks);
		
		//To Count the number of links
		int numberOfLinks = allLinks.size();
		System.out.println(numberOfLinks);
		
		//Declare a list of string type
		List<String> allText = new ArrayList<String>();
		/*for(int i=0;i<numberOfLinks;i++) {
			String text = allLinks.get(i).getText();
			System.out.println(text);
		}*/
		for (WebElement eachLinks : allLinks) {
			String text = eachLinks.getText();
			allText.add(text);
		}
		System.out.println(allText);

	}

}
