package oops;

public class MultipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		hdfc bn=new hdfc();
		bn.balancedetails();
		bn.deposite();
		bn.interestrate();
		bn.withdraw();

	}

}
interface Bank1
{
	void withdraw();
	void deposite();
}
interface Bank2
{
	void interestrate();
	void balancedetails();
	
}
class hdfc implements Bank1,Bank2
{

	@Override
	public void interestrate() {
		System.out.println("Interest Rate");		
	}

	@Override
	public void balancedetails() {
		System.out.println("Balance Details");
		
	}

	@Override
	public void withdraw() {
		System.out.println("Withdrawal");
	
		
	}

	@Override
	public void deposite() {
		System.out.println("deposite Amount");
		
	}
}