package day3;

public class TernaryOperator {

	public static void main(String[] args) {
		
		//  Ternary Operators    =    var = expression? result1 : result2;
		
		//Example1
		int a=100, b=200; 		//if expression is true then a value will be returend; if expression is false then b value will be returned
		
		int x = (a<b)? a : b;
		System.out.println(x);
		
		
		int y = (1==2)? 500 : 600;     //comparison operator
		System.out.println(y);
		
		
		int person_age = 15;
		String res = (person_age >= 18)? "Eligible" : "Not Eligible";
		System.out.println(res);
		
		
		
		
		// Unary operator can be applied only on single variable ---  {++   --  +=  -=  *=   %=   = !}
		// Binary operator can be applied atleast 2 variables we must have  ---  {all Relational operators, relational operators, Logical operators
		// Ternary Operators -- {3 Operators are required}
		
		
		
		
	}

}

