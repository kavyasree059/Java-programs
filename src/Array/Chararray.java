package Array;

import java.util.Scanner;

public class Chararray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char a[]=new char[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Characters");
		for(int i=0;i<5;i++)
		{
			a[i]=sc.next().charAt(0);
		}
		System.out.println("Entered Characters are as follows:");
		for(int i=0;i<5;i++)
		{
			System.out.println(a[i]);
		}

	}

}
