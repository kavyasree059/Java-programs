package basics;

public class LogicalOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String username="abc";
		String password="abc123";
		System.out.println(username=="abc" && password=="abc123");
		System.out.println(username=="abc" || password=="abc1");
		System.out.println(username=="ab" || password=="abc12");
		System.out.println(!(username=="abc"));

	}

}
