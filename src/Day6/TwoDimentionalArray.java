package Day6;

public class TwoDimentionalArray {

	public static void main(String[] args) 
	{
		//Approach 1
		int a[][] = new int[3][2];
		a[0][0] = 100;
		a[0][1] = 200;
		a[1][0] = 300;
		a[1][1] = 400;
		a[2][0] = 500;
		a[2][1] = 600;

		//Approach 2
		int b[][] = {	
						{100, 200}, 
						{300, 400}, 
						{500, 600}	
					};
		System.out.println("length of rows = " +b.length);        			//Length of a row
		System.out.println("length of a column = " +b[0].length);			//Length of a column
		System.out.println("Value of 2nd row and 1st column = " +b[2][1]);	//Value of 2nd row, 1st column

		
/*	
 Lets assume there is a single array of 5 value (100, 200, 300, 400, 500) and index is (0, 1, 2, 3, 4)
 if we are using " < " then b.length is fine because it will check the length of an array not index which starts with 0 because length 
 of an array is 5 and when we use " < " then it will check the condition until 5 and on 5th value there is nothing because array so it will exit from the loop	
 
 When we use " r<=b.length-1 "; here we are checking condition until 5 and there is no location for 5th as it will be an extra memory but 
 the condition is right our array index is until 4 so we have to use -1 to subtract one number
 */
		
		
		 for(int r=0; r<=b.length-1; r++)									
		 {																	
			for(int c=0; c<=b[r].length-1; c++)
			{
				System.out.print(b[r][c] + " ");  							//Read data from 2 dimensional array
			}
			System.out.println();
		}
		
			System.out.println("Another loop..........."); 			//Enhanced nested for loop
		for(int arr[]:b)							//b is the entire array; int arr[] single dimensional array capture the first row of an array and													
		{											// store it because single array can store multiple values, normal integer variable is not enough to store multiple values
			for(int x:arr)							//here captured values by arr variable is assigned to x row by row.   so first row captured both values by arr[] and stored
			{										//once first row is finised and values are assigned to x then arr[] will capture the values from 2nd row.
				System.out.print(x + " ");
			}
			System.out.println();
			
		}

	}
}