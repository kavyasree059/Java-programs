package oops;

public class Method_overloading3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_overloading3 ob=new Method_overloading3();
		ob.add(5, 2.3);
		ob.add(1.3, 5);

	}
	public void add(int a,double b)
	{
		double value=a+b;
		System.out.println(value);
	}
	public void add(double a,int b)
	{
		double value=a+b;
		System.out.println(value);
	}

}
