package Javaexam;

public class Clas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		classroom c=new classroom();
		c.store(1, 200);
		c.display();

	}

}
class classroom
{
	int rollno;
	int mark;
	public void store(int roll,int mar)
	{
		rollno=roll;
		mark=mar;
	}
	public void display()
	{
		System.out.println("Rollno is:" +rollno);
		System.out.println("Mark is:"+mark);
	}
}
