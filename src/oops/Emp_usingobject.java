package oops;

public class Emp_usingobject {
	
	String empname;
	int empid;
	int empsalary;
	String empdesignation;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp_usingobject emp=new Emp_usingobject();
		emp.empname="Anu";
		emp.empid=100;
		emp.empsalary=5000;
		emp.empdesignation="Tester";
		emp.display();	

	}
	public void display()
	{
		System.out.println(empname);
		System.out.println(empid);
		System.out.println(empsalary);
		System.out.println(empdesignation);
	}

}
