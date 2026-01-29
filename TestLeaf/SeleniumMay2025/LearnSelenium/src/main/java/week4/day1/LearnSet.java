package week4.day1;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class LearnSet {

	public static void main(String[] args) {
		// Declare a set
		//Set<String> mentors = new HashSet<String>(); // Random Order
		
		//LinkedHashSet 
		//Set<String> mentors = new LinkedHashSet<String>(); // insertion order
		
		//Treeset
		Set<String> mentors = new TreeSet<String>(); // ascii order
		
		System.out.println("The empty set: "+mentors);
		
		//add elements
		mentors.add("Vinoth");
		mentors.add("Bhuvanesh");
		mentors.add("Harrish");
		mentors.add("Muthu");
		System.out.println("the set is: "+mentors);
		
		//Add duplicate - duplicate not allowed
		mentors.add("Harish");
		System.out.println("The set after adding duplicate: "+mentors);
		
		//Remove an element
		mentors.remove("Harish");
		System.out.println("The set after removing: "+mentors);
		
		//To count the number of elements
		int setSize = mentors.size();
		System.out.println("The size of the set: "+setSize);
		
		//retrieve an element

	}

}
