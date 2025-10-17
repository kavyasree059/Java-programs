package oops;

public class Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Searchall a = new Searchall();
		a.message();
		a.search();
		searchimage i =new searchimage();
		i.search();
		i.message();
		
	}

}

abstract class Google
{
	abstract void search();
	public void message()
	{
		System.out.println("Google messages");
	}
}
class Searchall extends Google
{

	@Override
	void search() {
		// TODO Auto-generated method stub
		System.out.println("Search Results");
		
	}
	
}
class searchimage extends Google
{

	@Override
	void search() {
		// TODO Auto-generated method stub
		System.out.println("Image search Result");
		
	}
	
}
