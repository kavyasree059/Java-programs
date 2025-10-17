package javaAssignment;

import java.util.Scanner;

public class Reverse_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int a[]= new int[5];
		System.out.println("Enter the Numbers:");
		for(int i=0;i<5;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("The Reverse array is:");
		for(int i=4;i>=0;i--)
		{
			System.out.print(a[i] +" ");
		}

	}

}
