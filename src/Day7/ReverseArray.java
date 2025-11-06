package Day7;

public class ReverseArray {

	public static void main(String[] args) 
	{
		int a[] = {100, 200, 300, 400, 500, 600};
		
		for(int i = a.length-1; i >=0; i--) 			// i=a.length-1 says.. check the length of array (starting with 1, then use -1 because index number is 5 as array starts with 0)
		{
			System.out.println(a[i]);
		}

	}

}
