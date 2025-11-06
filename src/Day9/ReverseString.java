package Day9;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) 
	{
		
	/*	//Approach 1		-length()  - charAt() 
		System.out.println("Enter the name you want to reverse: ");
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String rev = "";
		
		for(int i = s.length()-1; i>=0; i--)
		{
			rev = rev + s.charAt(i);
		}
		System.out.println("Reverse String is: "+rev);
		
		sc.close();
	}
	*/
		
		
		//Approach 2		without - charAt() but using toCharArray - convert string to an array
			/*	System.out.println("Enter the name you want to recerse: ");
				Scanner sc = new Scanner(System.in);
				String s = sc.next();
				
				char a[]=s.toCharArray();   				// converting String into an array
				String rev = "";
				
				
				for(int i=s.length()-1; i>=0; i--)		// length of an array starts with 1 as string - array starts from 0 that;s why -1
				{
					rev = rev+a[i];						// storing the string in rev type variable
				}
				System.out.println(rev);
				sc.close();
			*/
		
		
			
				//String can be stored in several ways
				//String s = new String("Welcome");
				
				//StringBuffer sb = new StringBuffer("Welcome"); 
				
				//StringBuilder sbe = new StringBuilder("Welcome");
				
		
		//Approach 3  using String buffer class to reverse a string.
					
				System.out.println("Enter the name you want to recerse: ");
				Scanner sc = new Scanner(System.in);
				String s = sc.next();
				StringBuffer sb = new StringBuffer(s); 				//StringBuffer is a class which has reverse function.
				
				//StringBuffer sb = new StringBuffer("Welcome");
				System.out.println(sb.reverse());
				
				
				StringBuilder st = new StringBuilder("Welcome");	// reverse method is available in StringBuilder class
				System.out.println(st.reverse());
				
				sc.close();
		
	}
				
}
