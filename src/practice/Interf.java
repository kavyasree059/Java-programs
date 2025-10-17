package practice;

public class Interf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Area r=new Area();
		r.area1(1, 2);
		r.arear(3, 4);

	}

}
interface Poly
{
	void arear(int l,int b);
}
interface Rect
{
	void area1(int l,int b);
}
class Area implements Poly,Rect
{

	@Override
	public void area1(int l, int b) {
		// TODO Auto-generated method stub
		int a=l*b;
		System.out.println("Arear of Rect is:"+a);
		
		
	}

	@Override
	public void arear(int l, int b) {
		// TODO Auto-generated method stub
		int a=l*b;
		System.out.println("Arear of Poly is:"+a);
		
	}
	
}