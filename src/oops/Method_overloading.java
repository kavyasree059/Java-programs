package oops;

public class Method_overloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_overloading ov=new Method_overloading();
		ov.add(2,3);
		ov.add(1,2,3);

	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println(d);
	}

}

