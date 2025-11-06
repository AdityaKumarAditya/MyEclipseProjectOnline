package day3;

import java.util.Scanner;


public class AsignmentOnTernaryOperator {

	public static void main(String[] args) 
	{
		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
				
		String result = (num > 0)? "Positive" : (num < 0) ? "Negative" : "Zero";
		System.out.println(result);
		
		sc.close(); */
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of a, b, c");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		String result = (a >= b && a >= c)? "A is greater" : (b >= a && b >= c)? "b is greater" : "c is greater";
		System.out.println(result);
		
		sc.close();
		

	}

}
