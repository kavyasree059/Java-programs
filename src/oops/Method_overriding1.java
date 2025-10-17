package oops;

public class Method_overriding1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bmw b=new Bmw();
		b.speed();
		b.power();

	}

}
class car
{
	public void speed()
	{
		System.out.println("car speed");
	}
	public void power()
	{
		System.out.println("Car power");
	}
}
class Bmw extends car
{

	@Override
	public void speed() {
		System.out.println("Bmw speed");
		super.speed();
	}

	@Override
	public void power() {
		System.out.println("Bmw power");
		super.power();
	}
	
}
