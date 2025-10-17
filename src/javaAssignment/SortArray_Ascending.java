package javaAssignment;

import java.util.Arrays;

public class SortArray_Ascending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,40,20,60,30};
		System.out.println("The Sorted Array is:");
		Arrays.sort(a);
		for(int i=0;i<5;i++)
		{
		System.out.print(" " +a[i]);
		}
	}

}
