package controlstatements;

public class Calculator_usingswitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char a='*';
		int b=10;
		int c=5;
		int d;
		switch(a)
		{
		case '+':
			d=b+c;
			System.out.println("Sum is" +d);
			break;
			
		case '-':
			d=b-c;
			System.out.println("Subtraction is" +d);
			break;
				
		case '*':
			d=b*c;
			System.out.println("Sum is" +d);
			break;
			
		case '/':
			d=b/c;
			System.out.println("Quotient is" +d);
			break;
		
		case '%':
			d=b%c;
			System.out.println("Remainder is" +d);
			break;
			
		default:
			System.out.println("Invalid");
		}
				
				
			
		}

	}


