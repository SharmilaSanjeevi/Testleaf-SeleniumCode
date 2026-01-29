package week4.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LearnList {

	public static void main(String[] args) {
		// Declaring a List
		List<String> learnersList = new ArrayList<String>();
		System.out.println("The empty list is: "+learnersList);
		
		//add an element
		learnersList.add("Venkatesh");
		System.out.println("List after adding 1 element: "+learnersList);
		
		//add
		learnersList.add("Rajesh");
		learnersList.add("Bharat");
		learnersList.add("Arun");
		System.out.println("List after adding multiple elements: "+learnersList);
		
		 //   0           1     2       3
		// [Venkatesh, Rajesh, Bharat, Arun]
		learnersList.add(1, "Sanjai");
		System.out.println("The list after adding by index: "+learnersList);
		
		// Add the duplicate values
		learnersList.add("Bharat");
		System.out.println("List after adding duplicates: "+learnersList);
		
		//   0         1       2       3        4     5
		//[Venkatesh, Sanjai, Rajesh, Bharat, Arun, Bharat]
		//Remove an element
		learnersList.remove(3);
		//learnersList.remove("Bharat");
		System.out.println("List after removing element: "+learnersList);
		
		//  0             1      2       3     4
		// [Venkatesh, Sanjai, Rajesh, Arun, Bharat]
		//To get  a particular - get
		String elementAtIndex2 = learnersList.get(2);
		System.out.println("The element is: "+elementAtIndex2);
		
		
		//sort Ascii order
		Collections.sort(learnersList);
		System.out.println("The List after sorting: "+learnersList);
		
		
		// [Arun, Bharat, Rajesh, Sanjai, Venkatesh]
		//Add all the element for one list to another
		List<String> employees = new ArrayList<String>();
		System.out.println("The list is: "+employees);
		employees.addAll(learnersList);
		System.out.println("The current employees list is "+employees);
		
		//Clear all the elements from learners
		learnersList.clear();
		System.out.println("The list is: "+learnersList);

	}

}
