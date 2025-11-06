package day3;

public class IncrementOperator {

	public static void main(String[] args) {
		//++ is increment operator
		
		//case 1
		int a=10;
		System.out.println(a);		// 10 output
		a++;						// increment by 1
		System.out.println(a);		// output - 11
		
		// case 2  Post increment
		int b=10;
		int res = b++; 				//first assigned the value of b to rest, then increment = Post increment
		System.out.println(res);
				

		// Pre increment     		// first increment happen then assign the value to rest.
		int c=30;
		int rest = ++c;				// pre-increment -- 31
		System.out.println(rest);
		
		
		// Post decrement
				int d = 100;
				int restt = --d; 				//decrement operator works same as increment operator
				System.out.println(restt);
				
	//Limitation = we can only increment and decrement the value by 1
		
	}

}
