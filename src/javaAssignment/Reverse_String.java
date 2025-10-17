package javaAssignment;

import java.util.Scanner;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.next();
		int l=s.length();
		String r="";
		for(int i=0;i<l;i++)
		{
		char c=s.charAt(i);
		 r=c+r;
		
		}
		System.out.println(r);

	}

}
