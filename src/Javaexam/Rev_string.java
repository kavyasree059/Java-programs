package Javaexam;

import java.util.Scanner;

public class Rev_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a String");
		String s=sc.next();
		String a=" ";
		int l=s.length();
		for(int i=0;i<l;i++)
		{
			char c=s.charAt(i);
			 a=c+a;
			
			}
			System.out.println(a);

	}

}
