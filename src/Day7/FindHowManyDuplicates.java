package Day7;

import java.util.Scanner;

public class FindHowManyDuplicates 
{
	public static void main(String[] args) 
	{
	/*	System.out.println("Enter the value to want to check the repeation");
		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int a[] = {10, 20, 20, 40, 30, 40, 10, 50, 40, 60, 10, 70, 20 ,10};
		int count =0;
		
		for(int x:a)
		{
			if(x==num)
			{
				count++;
			}
		}
		System.out.println(count);
		sc.close(); 
	*/
		
//========================================= 2D ==============================================

		System.out.println("Enter the value you want to check the repeation");
		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int a[][] = { {10, 20, 20}, {40, 30, 40}, {10, 50, 40}, {60, 10, 70}, {20 ,10, 20}};
		int count =0;
		
		for(int r[]:a)
		{
			for(int c:r)
			{
				if(c==num)
					{
						count++;
					}
			}
		}
		System.out.println("Number of repeation = "+count);
		sc.close();
	}
	
}
