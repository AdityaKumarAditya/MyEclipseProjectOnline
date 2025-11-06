package day3;

public class AssignmentSwappingNumbers {

	public static void main(String[] args) {
		// Swapping of 2 numbers with all possible ways
		
		
		//Using third variable
		int a = 10;
		int b = 20;
	/*	System.out.println("Before Swapping: a = " +a+ ", b = "+b);
		int temp = a;
		a = b;
		b = temp;
		System.out.println("After Swapping: a = " +a+ ", b = "+b); */
		
		
		//Using Arithmatic Operators
	System.out.println("Before Swapping: a = " +a+ ", b = "+b);
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("After Swapping: a = " +a+ ", b = "+b); 
		
		
		//Using multiplication
		/*System.out.println("Before Swapping: a = " +a+ ", b = "+b);
		a = a * b;
		b = a / b;
		a = a / b;
		System.out.println("Before Swapping: a = " +a+ ", b = "+b);
		*/
	}

}
