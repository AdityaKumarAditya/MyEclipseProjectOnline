package Day2;

public class DatatypesDemo {

	public static void main(String[] args) 
	{
		//Numeric Data types
		int a=100, b=200;
		System.out.println("Value of a is:"+a);				// + is used for concatenation - interconnecting 2 values  
		System.out.println("Value of b is:"+b);
		System.out.println("The sum of a and b is:"+(a+b));
		
		long l=123456543234234L; //(L or l is required to show literal this will not be printed. we will have to use it for long and double)
		System.out.println(l);
		
		//Decimal numbers - float, double
		float item_price=16.67F;          //trying to convert decimal number to float this require literal F/f
		System.out.println(item_price);
		
		double dbl=2123.43543634545;
		System.out.println(dbl);
		
		char ch='A';
		System.out.println(ch);
		
		String name="Aditya";
		System.out.println(name);
		
		boolean bl= false;   	//allow only true and false
		System.out.println(bl);
	}

}
