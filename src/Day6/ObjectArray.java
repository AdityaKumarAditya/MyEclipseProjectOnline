package Day6;

public class ObjectArray {

	public static void main(String[] args) 
	{
		//if storing heterogeneous type of data the data type should not be specific. that is why we use Object data type
		//Object allow all kind of data so array type should be Object. 
		
		Object a[] = {100, 34.5, 'A', "Aditya", true};
		
		/*for (Object x:a)					//Enhanced for loop
		{
			System.out.println(x);
		}*/
		
		for (int i=0; i<=a.length-1; i++)			//classic for loop
		{
			System.out.println(a[i]);
		}
		

	}

}

//Assigned
//Sum of elements in array				//done
//a=[1,2,3,4,5]
//sum = 15

// Print even and odd numbers from array  // done
// a= {1,2,3,4,5,6}
// even=3
// odd=3