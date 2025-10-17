package oops;

public class Method_overloading2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_overloading2 ob=new Method_overloading2();
		ob.add(3, 4);
		ob.add(2, 2.3);

	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,double b)
	{
		double value=a+b;
		System.out.println(value);
	}

}
