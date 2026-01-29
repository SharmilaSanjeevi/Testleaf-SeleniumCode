package week4.day2homeassignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ButtonInteraction {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/button.xhtml");
		driver.manage().window().maximize();
		
		//Click on the button with the text ‘Click and Confirm title.’ 
		driver.findElement(By.xpath("//span[text()='Click']")).click();
		
		//Verify that the title of the page is ‘dashboard.
		String title = driver.getTitle();
		System.out.println("Page title is: "+title);
		driver.navigate().back();
		
		//Check if the button with the text ‘Confirm if the button is disabled’ is disabled. 
		WebElement buttonDisabled = driver.findElement(By.xpath("//span[text()='Disabled']"));
		boolean isEnabled=buttonDisabled.isEnabled();
		System.out.println("Confirm if the button is disabled: "+isEnabled);
		
		//Find and print the position of the button with the text ‘Submit.’ 
		WebElement getPositionButton = driver.findElement(By.xpath("//span[text()='Submit'][1]"));
		Point xypoint=getPositionButton.getLocation();
		int xValue=xypoint.getX();
		int yValue=xypoint.getY();
		System.out.println("X value is: "+xValue+"Y value is: "+yValue);
		
		//Find and print the background color of the button with the text ‘Find the Save button color.’ 
		WebElement colorButton = driver.findElement(By.xpath("//span[text()='Save']"));
		String color = colorButton.getCssValue("color");
		System.out.println("Button color is: "+color);
		
		//Find and print the height and width of the button with the text ‘Find the height and width of this button.’
		WebElement sizeButton = driver.findElement(By.xpath("//span[text()='Submit'][2]"));
		int height = sizeButton.getSize().getHeight();
		int width = sizeButton.getSize().getWidth();
		System.out.println("Height is: "+height+"Width is: "+width);
		
		driver.close();

	}

}
