package oops;

public class Default_const {
	
	int empid;
	int salary;
	String designation;
	
	public Default_const()
	{
		empid=101;
		salary=80000;
		designation="Developer";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Default_const m=new Default_const();
		System.out.println(m.empid);
		System.out.println(m.salary);
		System.out.println(m.designation);
		
		

	}

}
