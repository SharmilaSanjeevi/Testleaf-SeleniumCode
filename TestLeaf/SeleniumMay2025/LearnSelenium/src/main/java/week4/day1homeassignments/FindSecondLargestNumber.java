package week4.day1homeassignments;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class FindSecondLargestNumber {

	public static void main(String[] args) {
		// Declare and initialize the array
        int[] array = {3, 2, 11, 4, 6, 7};

        // Sort the array in ascending order
        Arrays.sort(array);
       
        // Print the second last element (second largest number)
        int secondLargest = array[array.length - 2];
        System.out.println("Second largest number: " + secondLargest);
 
      
        }
	}
