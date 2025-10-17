package oops;

public class Herarchical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.read();
		s.study();
		Student1 s1=new Student1();
		s1.write();
		s1.study();
		

	}

}
class Teach
{
	public void study()
	{
		System.out.println("Student is studying");
	}
}
class Student extends Teach
{
	public void read()
	{
		System.out.println("Student is reading");
	}
}
class Student1 extends Teach
{
	public void write()
	{
		System.out.println("Student is writing");
	}
}