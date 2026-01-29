package week4.day1homeassignments;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplementingListInterface {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
     	driver.get("https://www.myntra.com/");
        driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.findElement(By.className("desktop-searchBar")).sendKeys("bags"+Keys.ENTER);
	    
	    //To the left of the screen under "Gender" click on "Men" 
		Thread.sleep(3000);
	    WebElement menFilter = driver.findElement(By.xpath("//label[text()='Men']"));
        menFilter.click();
        Thread.sleep(2000);

        // Filter by Category → Handbags
        WebElement handbagsFilter = driver.findElement(By.xpath("//label[contains(text(),'Handbags')]"));
        handbagsFilter.click();
        Thread.sleep(3000);
        
        // Print total count of items
        WebElement countElement = driver.findElement(By.className("title-count"));
        System.out.println("Total items found: " + countElement.getText());

        // Get brand names
        List<WebElement> brandElements = driver.findElements(By.className("brand-list"));
        List<String> brands = new ArrayList<>();
        for (WebElement brand : brandElements) {
          brands.add(brand.getText());
        }

        System.out.println("\nBrands:");
        for (String brand : brands) {
            System.out.println(brand);
        }

        // Get bag names
        List<WebElement> nameElements = driver.findElements(By.className("product-product"));
        List<String> bagNames = new ArrayList<>();
        for (WebElement name : nameElements) {
            bagNames.add(name.getText());
        }

        System.out.println("\nBag Names:");
        for (String name : bagNames) {
            System.out.println(name);
        }

        // Close browser
        driver.quit();
	}

}
