package oops;

public class Multilevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tiger t=new Tiger();
		t.barking();
		t.sleeping();
		t.running();

	}

}

class dog
{
	public void barking()
	{
		System.out.println("Dog is barking");
	}
}
class cat extends dog
{
	public void sleeping()
	{
		System.out.println("Cat is Sleeping");
	}
}
class Tiger extends cat
{
	public void running()
	{
		System.out.println("Tiger is running");
	}
}
