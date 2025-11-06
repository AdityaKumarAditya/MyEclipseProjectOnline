package Day4;

import java.util.Scanner;

public class AssignmentOnStatement {

	public static void main(String[] args) 
	{
		System.out.println("Enter 2 numbers of your choice");
		Scanner sc =  new Scanner(System.in);
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();						//check 2 number is greater or equal using if else condition.
		/*if (num1 > num2)
		{
			System.out.println("Number 1 is greater");
		}
		else if (num1 < num2)
		{
			System.out.println("Number 2 is greater");
		}
		else
		{
			System.out.println("Number is equal");
		}*/
		
		
		// checking it using ternary operator. 
		
		String result = (num1 > num2)? "number 1 is greater" : (num1 < num2)? "number 2 is greater" : "Both numbers are equal";
		System.out.println(result);
		sc.close();
		
		
		

	}

}
