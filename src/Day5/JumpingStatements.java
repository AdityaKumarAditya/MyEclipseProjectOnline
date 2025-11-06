package Day5;

public class JumpingStatements {

	public static void main(String[] args) {
		for (int i=1; i<=10; i++)
		{
			if (i == 5)							// run the loop until i==5 and break it there. 
			{
				break;
			}
			System.out.println(i);
			
		}

		
		
		for (int i=1; i<=10; i++)
		{
			if (i == 2 || i == 5 || i ==9)  //output - 1,  3, 4, 6, 7, 8, 10--- continues the loop in case of these condition. 
			{
				continue;
			}
			System.out.println(i);
			
		}
	}

}

