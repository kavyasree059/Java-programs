package javaAssignment;

import java.util.Scanner;

public class Check_PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n=sc.nextInt();
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count++;
			}	
		}
		if(count==2)
		{
			System.out.println("The Number is Prime");
		}
		else
		{
			System.out.println("The Number is not Prime");
		}

	}

}
