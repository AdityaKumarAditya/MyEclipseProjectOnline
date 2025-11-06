package Day4;

public class PrintWeekNames {

	public static void main(String[] args) 
	{
		int weekno = 3;									//Multiple condition takes the memory, better to use Switch statement to reduce the line of code.  
		
		if(weekno ==1)
		{
			System.out.println("This is Sunday");
		}
		else if(weekno ==2)
		{
			System.out.println("This is Monday");
		}
		else if(weekno ==3)
		{
			System.out.println("This is Tuesday");
		}
		else
		{
			System.out.println("Invalid");
		}
	
	}

}
