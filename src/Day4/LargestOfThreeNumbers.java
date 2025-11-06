package Day4;

public class LargestOfThreeNumbers {

	public static void main(String[] args) 
	{
		int a = 40, b=20, c=70;
		if(a>b && a>c)
		{
			System.out.println("A is greater number = "+a);
		}
		else if (b>a && b>c)
		{
			System.out.println("B is greater number = "+b);
			
		}
		else
		{
			System.out.println("C is greater number = "+c);
		}

				//Multiple ways to put conditions in If
				// if (true)  if(1==1) OR if(1==2); because they all return boolean value so we can directly put the in condition. 
	}

}
