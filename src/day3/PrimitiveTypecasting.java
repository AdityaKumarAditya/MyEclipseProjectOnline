package day3;

public class PrimitiveTypecasting {

	public static void main(String[] args) 
	{
		byte b = 10;
		System.out.println("Value of a before typecasting: " +b);
		
		int a = b;															//widening - byte to int
		System.out.println("Value of a after typecasting to int: "+a);
		
		
		//Narrowing typecasting
		
		double d1 = 10.5;
		System.out.println("Value of before typecasting: " +d1);
		
		int k = (int) d1;													// statement for typecasting
		System.out.println("Value of after typecasting: " +k);
	}

}
