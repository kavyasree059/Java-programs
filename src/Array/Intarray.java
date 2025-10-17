package Array;

import java.util.Scanner;

public class Intarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Numbers");
		for(int i=0;i<5;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Entered Numbers are:");
		for(int i=0;i<5;i++)
		{
			System.out.println(a[i]);
		}

	}

}
