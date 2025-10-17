package StringFunctions;

public class Area_triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Area_triangle m=new Area_triangle();
		m.triangle(10, 5);

	}
	public void triangle(double b,double h)
	{
		double area=0.5*b*h;
		System.out.println("The area of triangle is"+area);
		
	}

}
