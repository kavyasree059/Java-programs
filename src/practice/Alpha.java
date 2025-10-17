package practice;

import java.util.Scanner;

public class Alpha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Character");
		char c=sc.next().charAt(0);
		
		//char c='[';
		if((c>='A'&& c<='Z')||(c>='a' && c<='z'))
		{
			System.out.println(c +" Is a Character");
		}
		else
		{
			System.out.println(c +"Is not a Character");
		}*/
		
		//largest in array
		//int n[]= {10,5,60,50};
		Scanner sc=new Scanner(System.in);
		int n[]= new int[5];
		System.out.println("Enter the numbers:");
		for(int i=0;i<5;i++)
		{
			n[i]=sc.nextInt();
		}
		int larg=n[0];
		for(int num:n)
		{
			if(larg<num)
			{
				larg=num;
			}
		}
		System.out.println("largest is "+larg); 			

	}

}
