package Day7;

import java.util.Scanner;

public class SortingValuesInArray 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a [][] = new int[3][3];
		
		for (int r=0; r<=a.length-1; r++)
		{
			for (int c=0; c<=a[r].length-1; c++)
			{
			System.out.println("Enter the value of an array inder " +r+ " and row " +c+ ":");
			a[r][c] = sc.nextInt();
			}
		}
		System.out.println("Array before sorting.......");
		
		 for (int x[]:a) 
		 {
			 for (int y :x) 
			 {
				 System.out.print(y + " ");
			 }
			 System.out.println();
		 }
		 
	//sorting array here
		 
		for(int s=0; s<=a.length-1; s++)
		 {
			 for (int t=0; t<=a[s].length-1; t++)
			 {
				 for (int u=0; u<=a.length-1; u++)
				 {
					 for(int v=0; v<=a[u].length-1; v++)
					 {
						 if(a[s][t] > a[u][v])
						 {
							 int temp = a[s][t];
							 a[s][t] = a[u][v];
							 a[u][v]=temp;
						 }
					 }
				}
			}
		 }
		 
		 System.out.println("Array after sorting.......");
			
		for (int w[]:a)
	  	 {
			for (int z :w) 
		  	 {
				 System.out.print(z + " ");
			 }
			 System.out.println();
		 }
		 
		 sc.close();
		
		
	}
}
