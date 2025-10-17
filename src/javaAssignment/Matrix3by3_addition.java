package javaAssignment;

public class Matrix3by3_addition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{1,2,3},{0,2,3},{4,2,1}};
		int b[][]= {{1,0,3},{4,5,2},{3,2,4}};
		int c[][]=new int [3][3];
		for (int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				 c[i][j]=a[i][j]+b[i][j];
			}
		}
		System.out.println("The new Matrix after Addition is:");
		for (int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(" "+c[i][j]+" ");
			}
		
			System.out.println();
		}		
		
	}

}
