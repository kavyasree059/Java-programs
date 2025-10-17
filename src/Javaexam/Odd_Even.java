package Javaexam;

public class Odd_Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,3};
		for(int i=0;i<3;i++)
		{
			if(a[i]%2==0)
			{
				
				System.out.println("The even numbers are:"+a[i]);
			}
			else if(a[i]%2!=0)
			{
				System.out.println("The odd numbers are:"+a[i]);
			}
		}

	}

}
