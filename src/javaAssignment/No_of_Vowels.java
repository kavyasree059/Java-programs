package javaAssignment;

import java.util.Scanner;

public class No_of_Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.next();
		int l=s.length();
		s.toLowerCase();
		int count=0;
		for(int i=0;i<l;i++)
		{
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			{
				count++;
			}
	
		}
		System.out.println("No.of Vowels in the String is:"+count);
	}

}
