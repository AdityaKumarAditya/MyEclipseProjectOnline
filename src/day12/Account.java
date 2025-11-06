package day12;

public class Account 
{
	private int Accno;
	private String name;
	private double amount;
	
	// Creating setter and getter for al the variable is a tedious task... so eclipse provide a shortcut.... go to Source -> Generate Setter & Getters.
	
	 	
	public int getAccno() {					//created get method to return the Accno value to print.
		return Accno;
	}
	public void setAccno(int Accno) {   	// Created set method to set the Account number and storing the passed value in a local variable. 
		this.Accno = Accno;					// if we do not want to store the passed value in a local variable but in the class variable. We need to use  keyword "this" - it represent the current class. 
	}										// assigning local variable value to class variable. 
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	

	
	

}
