package oops;

public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat c= new Cat();
		c.barking();
		c.sleeping();

	}

}
class Dog
{
	public void barking()
	{
		System.out.println("Dog is barking");
		}
}
class Cat extends Dog
{
	public void sleeping()
	{
		System.out.println("Cat is Sleeping");
	}
}