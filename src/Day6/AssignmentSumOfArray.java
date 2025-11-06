package Day6;

import java.util.Arrays;
import java.util.Scanner;

public class AssignmentSumOfArray {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		int count=0;
		
		
		for (int i=a.length-1; i>=0; i--)
		{
			System.out.println("Enter values of element " +i+ ":");
			a[i] = sc.nextInt();
		}
		
		System.out.println(Arrays.toString(a));
		System.out.println("Print sum of arrays elements...");
		/*
		for(int r=0; r<=a.length-1; r++)
		{
			count = count + a[r];
			
		}
		System.out.println(count);
		*/
		
		for(int x:a)
		{
			count = count + x;
		}
		System.out.println(count);
		sc.close(); 
		
		
		
	}

}
