package controlstatements;

import java.util.Scanner;

public class Scannerpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		System.out.println("Enter your Name:");
		String name=sc.next();
		System.out.println("Enter a Character:");
		char c=sc.next().charAt(0);
		System.out.println("Enter a Decimal number");
		float f=sc.nextFloat();
	}

	
}
