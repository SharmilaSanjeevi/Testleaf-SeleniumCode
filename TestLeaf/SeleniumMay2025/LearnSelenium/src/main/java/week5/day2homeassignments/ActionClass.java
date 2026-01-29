package week5.day2homeassignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) throws IOException, InterruptedException {
		//  Initialize ChromeDriver 
		ChromeDriver driver = new ChromeDriver();
		
		// Load the URL (https://www.amazon.in/) 
		driver.get("https://www.amazon.in/");
		
		//Maximize the browser window 
		driver.manage().window().maximize();
		
		// Add an implicit wait to ensure the webpage elements are fully loaded 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		//Search for "oneplus 9 pro". 
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("oneplue 9 pro"+Keys.ENTER);
		
		//Get the price of the first product. 
		WebElement firstProductPrice = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[2]"));
		String text = firstProductPrice.getText();
		System.out.println("The first product price is: "+text);
		
		//Print the number of customer ratings for the first displayed product. 
		WebElement rating = driver.findElement(By.xpath("(//span[@class='a-size-base s-underline-text'])[2]"));
		String ratingOfFirstProduct = rating.getText();
	    System.out.println("The first product rating is: "+ratingOfFirstProduct);
	    
	    //Click the first text link of the first image. 
	    driver.findElement(By.xpath("(//img[@class='s-image'])[2]")).click();
	    
	    Thread.sleep(7000);
	    //Click on the image
	    driver.findElement(By.xpath("//div[@id='imgTagWrapperId']")).click();
	   
		WebElement element = driver.findElement(By.xpath("//div[@id='ivLargeImage']"));
	    File source = driver.getScreenshotAs(OutputType.FILE);
	    File destination = new File("./Snaps/image3.png");
	    FileUtils.copyFile(source, destination);
	    
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//i[@class='a-icon a-icon-close']")).click();
	    
	    Thread.sleep(3000);
	    
	    //Click the 'Add to Cart' button. 
	    WebElement scrollEle = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
	    scrollEle.click();
	    
	    //Get the cart subtotal and verify if it is correct.
	    WebElement cartTotal = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]"));
	    String cartSubtotal = cartTotal.getText();
	    System.out.println("Cart Subtotal: "+cartSubtotal);
	    if(cartSubtotal.equals(text)) {
	    	System.out.println("The Cart Subtotal is correct");
	    }
	    else {
	    	System.out.println("The Cart Subtotal is not correct");
	    }
	    
	    driver.quit();
	}

}
