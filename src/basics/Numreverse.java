package basics;

public class Numreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=12321;
	    int temp=n;
		int rev=0;
		while(n>0)
		{
		int r=n%10;
	     rev=rev*10+r;
		 n=n/10;
		}
		System.out.println(rev);
		if(temp==rev)
		{
			System.out.println("Pallindrome Number");
		}
		else
		{
			System.out.println("Not a Pallindrome Number");
		}
		
	}
}
	
		