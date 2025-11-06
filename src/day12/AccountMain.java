package day12;

public class AccountMain {

	public static void main(String[] x) 
	{
		Account Acc = new Account();
		
		Acc.setAccno(101);    				// setting 101 to variable Accno
		Acc.setName("Aditya");
		Acc.setAmount(12.5);
		
		
		int prnt = Acc.getAccno();			// Getting the set value from Accno to print and storing it into a local variable and printing that local variable. . 
		System.out.println(prnt);
		
		System.out.println(Acc.getName());
		
		
		System.out.println(Acc.getAmount());
		
		

	}

}
