package Day2;

public class VariableDemo {

	public static void main(String[] args) 
	{
		/*int a;                               //declared the data type just
		a=100; 								// Assigned the data to data type
		System.out.println(a);
		
		a=200;
		System.out.println(a); */
		
		//Approach 1            If all the variables belongs to diff data types.  
		/*int a=1;
		int b=2;
		int c=3;
		*/
		
		//Approach 2             if all the variables belongs to same data type
		/*int a,b,c;
		a=5;
		b=6;
		c=7;*/
		
		//Approach 3            if all the variables belongs to same data type
		int a=100, b=200, c=400;
		System.out.println("value of a is: " +a);
		System.out.println("value of b is: " +b);
		System.out.println("value of c is: " +c);  //100 200 400
		
		
		System.out.println(a+" "+b+" "+c);   //concatenate the result of a,b, and c
	}

}
	