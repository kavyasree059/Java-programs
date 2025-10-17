package oops;

public class Method_overloading1 {
	int roll_no;
	String name;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_overloading1 a=new Method_overloading1();
		System.out.println("Details of 1st student");
		a.student(1, "dev");
		System.out.println("Details of 2nd student");
		a.student("diya", 2);

	}
	
	public void student(int roll_no,String name)
	{
		this.roll_no=roll_no;
		this.name=name;
		System.out.println(roll_no);
		System.out.println(name);
		
	}
	public void student(String name,int roll_no)
	{
		this.name=name;
		this.roll_no=roll_no;
		System.out.println(name);
		System.out.println(roll_no);


	}

}
