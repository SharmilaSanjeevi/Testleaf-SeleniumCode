package interviewprogram;

import java.util.Arrays;

public class ConvertUpperCaseToLowerCaseAndViceVersa {

	public static void main(String[] args) {
		
	String str1="HexAwarE";
		StringBuffer newStr = new StringBuffer(str1);
		
		for(int i=0; i<str1.length();i++) {
			//check for lowercase character
			if(Character.isLowerCase(str1.charAt(i))) {
				//convert it into uppercase to lowercase function
				newStr.setCharAt(i, Character.toUpperCase(str1.charAt(i)));
			}
			
			//check for Uppercase character
			else if(Character.isUpperCase(str1.charAt(i))) {
				//convert it intp lowercase to uppercase function
				newStr.setCharAt(i, Character.toLowerCase(str1.charAt(i)));	
			}		
		}
		System.out.println("String after case conversion "+newStr);
	}
		
		

}
