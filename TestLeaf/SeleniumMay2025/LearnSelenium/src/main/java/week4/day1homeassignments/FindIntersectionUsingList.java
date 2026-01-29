package week4.day1homeassignments;

import java.util.ArrayList;

public class FindIntersectionUsingList {

	public static void main(String[] args) {
		// Declare and initialize the arrays
        int[] array1 = {3, 2, 11, 4, 6, 7};
        int[] array2 = {1, 2, 8, 4, 9, 7};

        // Add array1 elements to a list
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i : array1) {
            list1.add(i);
        }

        // Add array2 elements to a list
        ArrayList<Integer> list2 = new ArrayList<>();
        for (int i : array2) {
            list2.add(i);
        }

        // Compare both lists and print the common values
        System.out.println("Common values:");
        for (int i = 0; i < list1.size(); i++) {
            if (list2.contains(list1.get(i))) {
                System.out.println(list1.get(i));
            }
        }

	}

}
