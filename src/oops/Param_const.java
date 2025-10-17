package oops;

public class Param_const {
	
	int empid;
	int salary;
	String designation;
	
	public Param_const(int id,int sal,String desig)
	{
		empid=id;
		salary=sal;
		designation=desig;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Param_const m=new Param_const(102,9000,"dev");
		System.out.println("empid="+m.empid);
		System.out.println("Salary="+m.salary);
		System.out.println("Designation="+m.designation);
		

	}

}
