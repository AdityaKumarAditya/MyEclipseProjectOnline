package Day5;

public class WhileLoopDemo {

	public static void main(String[] args) 
	{
		//Example 1
		
		/*int i = 1;									//print 1 to 10 numbers
		while (i<=10)								//condition to check i value until 10
		{
			System.out.println("Value of i = "+i); 	//print i value
			i++;									// increment i value
			
		} */
		
		//Example 2
		/*int i = 2;
		while (i <= 10)
			{
				
				System.out.println("Even number = " +i);
				i+=2;										//i=i+2
			}  */
		
		
		//Example 3		
		
		int b = 1;
		while(b <=10)
		{
			if (b%2==0)
			{
				System.out.println("Number is even = "+b);
			}
			else
			{
				System.out.println("Number is odd = "+b);
			}
			b++;
		}
		
		//Example 4
		 
		int a = 10;
		while (a>=1)
		{
			System.out.println("number is = " +a);
			--a;
			
		}
		
		
	}
}
	