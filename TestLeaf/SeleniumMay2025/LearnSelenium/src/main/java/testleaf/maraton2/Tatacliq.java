package testleaf.maraton2;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Tatacliq {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Load the url as https://www.tatacliq.com/
		driver.get("https://www.tatacliq.com/");
		Actions act = new Actions(driver);
		
		//MouseHover on 'Brands'
		WebElement mouseHoverBrand = driver.findElement(By.xpath("(//div[@class='DesktopHeader__arrow'])[2]"));
		act.moveToElement(mouseHoverBrand).perform();
		
		//MouseHover on 'Watches & Accessories'
		WebElement mouseHoverWatchesAndAccessories = driver.findElement(By.xpath("//div[text()='Watches & Accessories']"));
		act.moveToElement(mouseHoverWatchesAndAccessories).perform();
		
		//Choose the first option from the 'Featured brands'.
		driver.findElement(By.xpath("(//div[@class='DesktopHeader__brandsDetails'])[1]")).click();
		
		Thread.sleep(5000);
		//Select sortby: New Arrivals
		WebElement sortBy = driver.findElement(By.xpath("//select[@class='SelectBoxDesktop__hideSelect']"));
		Select selectValueFromSortBy = new Select(sortBy);
		selectValueFromSortBy.selectByVisibleText("New Arrivals");
		
		Thread.sleep(2000)
;		//choose men from catagories filter.
		driver.findElement(By.xpath("(//div[@class='CheckBox__base'])[1]")).click();
		
		
		Thread.sleep(5000);
		//print all price of watches
	   List<WebElement> prices = driver.findElements(By.xpath("//div[@class='ProductDescription__priceHolder']"));
	    //List<WebElement> prices = driver.findElements(By.xpath("//h3[@class='ProductDescription__boldText']/preceding::div[@class='ProductDescription__priceHolder']"));
	    
	    System.out.println("Price list of Mens watch:");
	    System.out.println("Found price elements: " + prices.size());
		    for (WebElement priceList : prices) {
		    	String allWatchPrices = priceList.getText();
				System.out.println(allWatchPrices);
			}  
		    
		    
		    
		    /*for (WebElement priceList : prices) {
		        String allWatchPrices = priceList.getText().trim();
		        if (!allWatchPrices.isEmpty()) {
		            System.out.println(allWatchPrices);
		        }
		    }*/
		    
		    
		    
		    
	     /*//click on the first resulting watch.
	     driver.findElement(By.xpath("(//div[@class='ProductModule__dummyDiv'])[1]")).click();
	     Set<String> allWindows = driver.getWindowHandles();
		 List<String> addressList = new ArrayList<String>();
		 driver.switchTo().window(addressList.get(1));
			
	     WebElement watchPrice = driver.findElement(By.xpath("(//div[@class='ProductDescription__priceHolder'])[1]"));
	     watchPrice.getText();
	     
	     //compare two price are similar 
	     if(watchPrice.equals(prices.get(1))) {
	    	 
	    	 System.out.println("list of watch price to get 1st watch price" +prices.get(1));
	    	 System.out.println("The fiest watch price is" + watchPrice);
	    	 System.out.println("The compared two watch prices are same");
	    	 }
	     else {
	    	 System.out.println("list of watch price to get 1st watch price" +prices.get(1));
	    	 System.out.println("The fiest watch price is" + watchPrice);
	    	 System.out.println("The compared two watch prices are not the same");
	     }
	    
		    
	     //click Add to cart and get count from the cart icon.
	     Actions act1 = new Actions(driver);
		 WebElement scrollEle = driver.findElement(By.xpath("//span[text()='ADD TO BAG']"));
		 act1.scrollToElement(scrollEle).perform();
		 scrollEle.click();
		 
		 
		//get count from the cart icon.
		 driver.findElement(By.xpath("//span[text()='GO TO BAG']")).click();
		 WebElement element = driver.findElement(By.xpath("(//span[@class='SizeQuantitySelectBox__text'])[2]"));
		 String text = element.getText();
		 System.out.println("The cart count is: "+text);
		 
		 // Click on the cart*/
		 
		 
		 
	}

}
