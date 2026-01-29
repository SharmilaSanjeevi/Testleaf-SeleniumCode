package interviewprogram;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;

public class FindSecondLargestNumberInArray {

	public static void main(String[] args) {
		int[] numbers = {1, 4, 10, 34, 22, 7};
		
		Arrays.sort(numbers);
		System.out.println(Arrays.toString(numbers));
		System.out.println(numbers[numbers.length-2]);
		
	}

}
