package oops;

public class StaticFinal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(SchoolDetails.department);
		System.out.println(SchoolDetails.department="malayalam");
		System.out.println(SchoolDetails.department);
		SchoolDetails ob=new SchoolDetails();
		System.out.println(ob.schoolname);

	}

}
class SchoolDetails
{
	static String department="English";
	final String schoolname="Luminar";
}
