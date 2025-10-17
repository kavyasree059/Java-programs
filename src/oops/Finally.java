package oops;

public class Finally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("started");
		try
		{
			int i=10;
			System.out.println(i/0);
		}
		catch (Exception e)
		{
			System.out.println("Arithmetic Exception");
			System.out.println(e.getMessage());
			System.out.println("Completed");
		}
		finally
		{
			System.out.println("this is finally");
		}
		System.out.println("Stopped");

	}

}
