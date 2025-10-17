package controlstatements;

public class Nestedif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=20;
		int weight=60;
		if(age>=18)
		{
			if(weight>50)
			{
				System.out.println("Eligible");
			}
			else
			{
				System.out.println("Ineligible:under weight");
			}
		}
		else
		{
			System.out.println("Not Eligible");
		}

	}

}
