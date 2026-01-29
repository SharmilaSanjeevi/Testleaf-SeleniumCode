package week1.day1;

public class LearnJavaOperators {

	public static void main(String[] args) {
		// It is used to perform a function-symbol
		
		//Assignment operator
		//Arithmetic operator
		//Logical operator
		//Increment/Decrement Operator
		
		//Assignment - Assigning a value to variable =
		int number = 6;
		String name = "MayBatch";
		
		//Arithmetic Operators - add, sub, mul, div
		//add (+)
		int a=10;
		int b=3;
		System.out.println(a+b);
		
		//sub
		System.out.println(a-b);
		
		//mul
		System.out.println(a*b);
		
		//division
		//To get the Quotient /
		System.out.println("The quotient is "+a/b);
		
		//To get he remainder %
		System.out.println(a%b);
		
		//Comparasion operator - Comparing the 2 different value
		//Comparision is correct -> true
		//Comparision is false -> false
		
		int c=4;
		int d=5;
		
		//equalTo (==)
		System.out.println(c==d);
		
		//lessThan <
		System.out.println(c<d);
		
		//greaterThan
		System.out.println(c>d);
		
		//lessThanOrEqualTo - check 2 conditions - c<d  c=d
		System.out.println(c<=d);
		
		//greaterThanOrEqualTo - check 2 conditions - c>d  c=d
		System.out.println(c>=d);
		
		 //notEqualTo
		System.out.println(c!=d);
		
		System.out.println("-------------------");
		int s=7;
		int t=8;
		
		//Logical Operators

		//And -2 Conditions - Both Conditions should be satisfied -> True &&
		//OR - 2 Conditions - Either of the conditions satisfied -> false ||
		
		System.out.println(s<t&&s==t); //s<t  s==t
		
		System.out.println(s<t||s==t); //s<t  s==t
		
		//Increment and Decrement Operator
		//Increment - preIncrement and post Increment
		//decrement - preDecrement and post Decrement
		
		//Increment - PostIncreemnt - Increase the value by 1 - m++
		int m=7;
		System.out.println(m++);
		System.out.println(m);
		
		//Increment - preIncrement - Increase teh value by 1 - ++m
		System.out.println(++m);
		
		//Decrement - postDecrement - decrease the value by 1 m--
		System.out.println(m--);
		System.out.println(m);
		
		//Decrement - preDecrement - decrease the value by 1 --m
		System.out.println(--m);
		
		
	}

}
