package StringFunctions;

public class Area_rectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Area_rectangle m=new Area_rectangle();	
		int r=m.rectangle(4, 5);
		System.out.println("Area of rectangle is"+r);

	}
	public int rectangle(int l,int b)
	{
		int area=l*b;
		return area;
	}

}
