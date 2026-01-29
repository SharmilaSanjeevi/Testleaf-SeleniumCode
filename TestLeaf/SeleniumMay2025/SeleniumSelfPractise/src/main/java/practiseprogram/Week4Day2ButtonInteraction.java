package practiseprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Week4Day2ButtonInteraction {

	public static void main(String[] args) throws InterruptedException {
		// Initialize the WebDriver (ChromeDriver). 
		ChromeDriver driver = new ChromeDriver();
		
		//Maximize the browser window.
		driver.manage().window().maximize();
		
		//Load the URL https://leafground.com/button.xhtml .
		driver.get("https://leafground.com/button.xhtml");
		
		//Click on the button with the text ‘Click and Confirm title.’ 
		driver.findElement(By.xpath("//span[text()='Click']")).click();
		
		//Verify that the title of the page is ‘dashboard.’ 
		if(driver.getTitle().equals("Dashboard")) {
			System.out.println("The title of the Page is dashboard");
		}else {
			System.out.println("The title of the page is not a dashboard");
		}
		
		//Navigate to the previous page
		driver.navigate().back();

		Thread.sleep(3000);
		//Check if the button with the text ‘Confirm if the button is disabled’ is disabled.  
		WebElement element = driver.findElement(By.xpath("(//button[contains(@class,'ui-button ui-widget')])[2]"));
		if(!element.isEnabled()) {
			System.out.println("The button is disabled");
		}else {
			System.out.println("The button is not disabled");
		}
		
		//Find and print the position of the button with the text ‘Submit.’
		WebElement getPositionButton = driver.findElement(By.xpath("//span[@class='ui-button-icon-left ui-icon ui-c pi pi-bookmark']"));
		Point xypoint = getPositionButton.getLocation();
		int xValue = xypoint.getX();
		int yValue = xypoint.getY();
		System.out.println("X value is: "+xValue + "Y Value is: "+yValue);
		
		
		//doubt need to check with output of this section
		//Find and print the background color of the button with the text ‘Find the Save button color.’ 
		WebElement colorButton = driver.findElement(By.xpath("//span[@class='ui-button-icon-left ui-icon ui-c pi pi-save']"));
		String color = colorButton.getCssValue("background");
		System.out.println("The Save button color is: "+color);
		
		//Find and print the height and width of the button with the text ‘Find the height and width of this button.
		WebElement sizeButton = driver.findElement(By.xpath("//span[@class='ui-button-icon-right ui-icon ui-c pi pi-bookmark']"));
		int height = sizeButton.getSize().getHeight();
		int width = sizeButton.getSize().getWidth();
		System.out.println("Height is: "+height+ "Width is: "+width);
		
		//Close the browser window
		driver.close();
	}

}
