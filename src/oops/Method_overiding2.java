package oops;

public class Method_overiding2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c=new Child();
		c.phone();

	}

}
class Parent
{
	String name="Abc";
	public void phone()
	{
		System.out.println("nokia");
	}
}
class Child extends Parent
{
	public void phone()
	{
		System.out.println(super.name);
		super.phone();
		System.out.println("iphone");
	}
}
