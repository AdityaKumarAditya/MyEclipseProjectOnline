package day11;

public class Strudent {
	int sid;				//class variables.  
	String sname;
	char grade;
	
	//Appproach 3
	Strudent(int id, String name, char gr)  		// created a constructor of a class and passed the parameters in that. 
	{
		sid = id;									
		sname = name;
		grade = gr;
	}

	//Approach 1
	void printStudentData()
	{
		System.out.println("Received data");
		System.out.println(sid+"  " + sname+"  "+grade);
	}
	
	//Approach 2
	/*void setStudentData(int id, String name, char gr) // to store the passed data we need local variables.
	{
		sid = id;									// to store the value of local variables into class variables. 
		sname = name;
		grade = gr;
		System.out.println("Returning data");	
	}*/
	

	
	

}
