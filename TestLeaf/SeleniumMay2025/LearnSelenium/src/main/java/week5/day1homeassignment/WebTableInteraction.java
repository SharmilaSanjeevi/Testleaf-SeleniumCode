package week5.day1homeassignment;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableInteraction {

	public static void main(String[] args) {
		//  Initialize ChromeDriver 
		ChromeDriver driver = new ChromeDriver();
		
		// Load the URL (https://erail.in/) 
		driver.get("https://erail.in/");
		
		//Maximize the browser window 
		driver.manage().window().maximize();
		
		// Add an implicit wait to ensure the webpage elements are fully loaded
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// Enter "MAS" as the "From" station.
		driver.findElement(By.id("txtStationFrom")).clear();
		driver.findElement(By.id("txtStationFrom")).sendKeys("MAS"+Keys.ENTER);
		
		//Enter "MDU" as the "To" station. 
		driver.findElement(By.id("txtStationTo")).clear();
		driver.findElement(By.id("txtStationTo")).sendKeys("MDU"+Keys.ENTER);
		
		// Uncheck the "Sort on Date" checkbox. 
		driver.findElement(By.id("chkSelectDateOnly")).click();
		
		//Retrieve the train names from the web table. 
		List<WebElement> allTrainCount = driver.findElements(By.xpath("//div[@id='divTrainsList']/table/tbody/tr/td[2]"));
		System.out.println("The Train names are: ");
		
		// Verify if there are any duplicate train names in the web table
		Set<String> uniqueTrainNames = new HashSet<>();
		Set<String> duplicatesTrainNames = new HashSet<>();
        
		for (int i = 0; i < allTrainCount.size(); i++) {
			String allTrainNames = allTrainCount.get(i).getText();
			System.out.println(allTrainNames);
		
		if (!uniqueTrainNames.add(allTrainNames)) {
            // If add returns false, it's a duplicate
         
            duplicatesTrainNames.add(allTrainNames);
        }
    }

    if (!duplicatesTrainNames.isEmpty()) {
        System.out.println("Duplicates train names: "+duplicatesTrainNames);
    }
    else {
    	System.out.println("No Duplicates train names found");
    }

	}

}
