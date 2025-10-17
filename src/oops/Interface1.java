package oops;

public class Interface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		human h=new human();
		h.cat();
		h.sleep();
		h.jump();
		h.bite();
		h.speak();

	}

}
interface Basicanimal
{
	void cat();
	void sleep();
}
class monkey implements Basicanimal
{

	@Override
	public void cat() {
		System.out.println("Animal is cat");
		
	}

	@Override
	public void sleep() {
		System.out.println("Cat is sleeping");
		
	}
	public void jump()
	{
		System.out.println("Monkey is Jumping");
	}
	public void bite()
	{
		System.out.println("Monkey is Biting");
	}
}
class human extends monkey
{
	public void speak()
	{
	System.out.println("Human Beings will Speak");
	}
}