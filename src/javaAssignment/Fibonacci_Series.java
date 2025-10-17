package javaAssignment;

public class Fibonacci_Series {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int f=0;
		int s=1;
		int n=8;
		System.out.println("Fibonacci Series up to "+n +":");
		System.out.print(" "+f);
		System.out.print(" "+s);
		for(int i=2;i<n;i++)
		{
		int fib=f+s;
		f=s;
		s=fib;
		System.out.print(" "+fib);
		}

	}

}
