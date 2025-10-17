package oops;

public class Member {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		worker w=new worker();
		System.out.println("Worker Details");
		w.name="Anu";
		w.age=24;
		w.address="kalady";
		w.salary=30000;
		w.specialization="Java";
		System.out.println("Specialization is "+ w.specialization);
		w.printdetails();
		System.out.println();
		manager mn=new manager();
		System.out.println("Manager Details");
		mn.name="anju";
		mn.age=30;
		mn.address="Aluva";
		mn.salary=230000;
		mn.department="dev";
		System.out.println("Department is "+ mn.department);
		mn.printdetails();
				

	}

}
class Member1
{
	String name;

	
	int age;
	String address;
	int salary;
	public void printdetails()
	{
		
		System.out.println("Name is "+name);
		System.out.println("age is "+age);
		System.out.println("Address is "+address);
		System.out.println("Salary is "+salary);
		
		
	}
}
class worker extends Member1
{
	String specialization;
	
}
class manager extends Member1
{
	String department;
	
}
