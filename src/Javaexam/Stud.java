package Javaexam;

public class Stud {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		teacher t=new teacher();
		t.department();
		t.rejoin();
		t.resign();
		t.mark();
		t.showdetails();

	}

}
interface principle
{
	 void resign();
	 void rejoin();
}
class student
{
	public void mark()
	{
		System.out.println("Student mark");
	}
	public void showdetails()
	{
		System.out.println("Student details");
	}
}
class teacher extends student implements principle
{
	public void department()
	{
		System.out.println("deparment details");
	}

	@Override
	public void resign() {
		System.out.println("resig details");
		
	}

	@Override
	public void rejoin() {
		System.out.println("rejoin details");
		
	}
}
