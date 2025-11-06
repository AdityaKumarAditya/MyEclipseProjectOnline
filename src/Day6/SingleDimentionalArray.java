package Day6;

public class SingleDimentionalArray {

	/*Declare an array
	Add values into array
	find length of an array
	read single value from an array
	read multiple values from an array */
	
	public static void main(String[] args) 
	{
		//Approach 1
		/*int a[] = new int[5];   // when the array size is fixed and there will not be any plan to add more values
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 400;*/
		
		
		
		//Approach 2
		int a[]= {100,200,300,400,500};  						 // if you want to add more values in the future go for this approach
		
		
		System.out.println("Length of an array = " +a.length); 	//find length of an array
		
		
		System.out.println(a[3]);								//how to read data/value from an array
		
		
		/*for(int i=0; i<a.length; i++)							//print multiple times in single print statement
			{													// i<=4  i<5  i<=a.length-1   i<a.length
			System.out.println(a[i]);
		
			}*/
		
		for (int x:a)											//enhanced for loop / for each loop
			System.out.println(x);
		

	}

}
