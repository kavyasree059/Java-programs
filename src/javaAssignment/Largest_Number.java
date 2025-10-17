package javaAssignment;

import java.util.Scanner;

public class Largest_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Numbers:");
		for(int i=0;i<5;i++)
		{
			a[i]=sc.nextInt();
		} 
		int larg=a[0];
		   
			for(int s:a)
			{
			if(larg<s)
			{
				larg=s;
			}
			
		}
		System.out.println("Largest Number is:"+larg);
		

	}

}
