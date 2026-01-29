package week4.day1homeassignments;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LowestMobilePhonePrice {
      public static void main(String[] args) {
    	  ChromeDriver driver = new ChromeDriver();
    	  //Navigate to amazon.in
    	  driver.get("https://www.amazon.in/");
    	  driver.manage().window().maximize();
    	  // Search phones in the search field 
    	  driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Phones"+Keys.ENTER);
    	  List<WebElement> priceList = driver.findElements(By.tagName("form"));
    	  //System.out.println(allPrice);
    	  int allPrice = priceList.size();
  		  System.out.println(allPrice);
  		 
  		  
  		List<Integer> allPrices = new ArrayList<Integer>();
		for(WebElement eachPrice:priceList) {
			String price=eachPrice.getText().replace(",", "");
			allPrices.add(Integer.parseInt(price));
			
  	
  		
	
    }
      }}
