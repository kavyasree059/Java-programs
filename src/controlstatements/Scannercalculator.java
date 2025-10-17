package controlstatements;

import java.util.Scanner;

public class Scannercalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int a=sc.nextInt();
		System.out.println("Enter Second number:");
		int b=sc.nextInt();
		System.out.println("Enter the operation to perform:");
		char c=sc.next().charAt(0);
		
		int d;
		switch(c)
		{
		case '+':
			d=a+b;
			System.out.println("Sum is" +d);
			break;
			
		case '-':
			d=a-b;
			System.out.println("Subtraction is" +d);
			break;
				
		case '*':
			d=a*b;
			System.out.println("Sum is" +d);
			break;
			
		case '/':
			d=a/b;
			System.out.println("Quotient is" +d);
			break;
		
		case '%':
			d=a%b;
			System.out.println("Remainder is" +d);
			break;
			
		default:
			System.out.println("Invalid");
		}
		

	}

}
