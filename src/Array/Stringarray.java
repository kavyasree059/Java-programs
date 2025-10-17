package Array;

import java.util.Scanner;

public class Stringarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a[]=new String[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Names");
		for(int i=0;i<5;i++)
		{
			a[i]=sc.next();
		}
		System.out.println("The Entered Names are as Follows:");
		for(int i=0;i<5;i++)
		{
			System.out.println(a[i]);
		}

	}

}
