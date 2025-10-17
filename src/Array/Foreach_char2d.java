package Array;

import java.util.Scanner;

public class Foreach_char2d {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char a[][]=new char[2][3];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Characters:");
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<3;j++)
			{
				a[i][j]=sc.next().charAt(0);
			}
		}
		System.out.println("Entered Characters   are:");
		for(char s[]:a)
		{
			for(char k:s)
			{
				System.out.print(k+" ");
			}
			System.out.println();
		}

	}

}
