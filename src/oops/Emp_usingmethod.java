package oops;

public class Emp_usingmethod {
	
	int empid;
	int salary;
	String designation;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp_usingmethod m=new Emp_usingmethod();
		m.setvalues(100, 7000, "designer");
		m.display();
		
		
	}
/*	public void setvalues(int id,int sal,String desig)
	{
		empid=id;
		salary=sal;
		designation=desig;
	}*/
	public void setvalues(int empid,int salary,String designation)
	{
		this.empid=empid;
		this.salary=salary;
		this.designation=designation;
	}
	public void display()
	{
		System.out.println("Employee id"+empid);
		System.out.println("Employee salary is"+salary);
		System.out.println("Employee designation is"+designation);
	}


}
