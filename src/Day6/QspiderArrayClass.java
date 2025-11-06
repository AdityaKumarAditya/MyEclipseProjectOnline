package Day6;

public class QspiderArrayClass {

	public static void main(String[] args) 
	{
		// 10, 20, 30, 40, 50
		
		//declaration of an array
		int[] arr1;
		
		//initialization of an array
		arr1 = new int[5];
		
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;
		arr1[3] = 40;
		arr1[4] = 50;
		
		System.out.println("Printing arr1: - "+arr1); 							// array address is stored not the elements.
		System.out.println("printing arr1[1]: - " +arr1[1]);					// getting value of array element 1 which is 20. 
		System.out.println("Printing length of an array 1:- " +arr1.length);		// print length of an array.
		
		
		// to print all the values we need to use loop
		System.out.println("Printing all elements of an array 1: -");
		for (int x : arr1)
		{
			System.out.println(x);					// print elements of an array. 
		}
		
		
		//OR
		
		int[] arr2 = {10, 20, 30, 40, 50};
		System.out.println("Printin all the elements of an array 2:");
		for (int x = 0; x < arr2.length; x++)
		{
			System.out.print(arr1[x] + " "); 		// print elements of an array
			System.out.println(x);					// print index number. 
		}
		
		
		
	}

}
