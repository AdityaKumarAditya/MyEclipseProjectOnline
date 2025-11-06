package Day4;

import java.util.Scanner;

public class AssignmentTwo {

	public static void main(String[] args) 
	{
	System.out.println("Enter 3 numbers of your choice"); 		//finding smallest number possible. 
	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	int c = sc.nextInt();
	
			/*if(a == b && a == c)
			{
				System.out.println("All numbers are equal");
			}
			else if(a <= b && a <= c)
			{
				System.out.println("A is a smaller number");
			}
			else if(b <= c && b <= a)
			{
				System.out.println("b is smaller number");
			}
			else if(c <= a && c <= b)
			{
				System.out.println("C is smaller");
			}*/
			
			String result = (a == b && a == c && b == c)? "All are equal" : (a <= b && a <= c )? "A is smaller" : (b <= a && b <= c)? "B is smaller" :  "C is smaller";                             
			System.out.println(result);
			sc.close();
			}
		
		}
