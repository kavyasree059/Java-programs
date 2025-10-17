package practice;

public class Enp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encaps e= new Encaps();
		e.setName("Anu");
		e.getName();
		e.setId(2);
		e.getId();

	}

}
class Encaps
{
	private String name;
	private int id;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
}

