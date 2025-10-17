package Array;

import java.util.Scanner;

public class Foreach_2darray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]=new int[2][3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Values");
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<3;j++)
			{
			a[i][j]=sc.nextInt();
			}
		}
		System.out.println("The Numbers are:");
		for(int s[]:a)
		{
			for(int k:s)
			{
				System.out.print(k+" ");
			}
			System.out.println();
		}

	}

}
