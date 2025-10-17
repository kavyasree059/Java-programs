package StringFunctions;

public class Stringfun {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Length of String
		String s="welcome";
		System.out.println(s.length());
		
		//Concatenates strings
		String s1="hello";
		String s2="luminar";
		System.out.println(s1.concat(s2));
		
		//Concatenates string using operator
		System.out.println(s1+s2);
		System.out.println(s1+1+2);
		System.out.println(1+2+s1);
		
		//change case
		String d="WELcome";
		System.out.println(d.toLowerCase());
		System.out.println(d.toUpperCase());
		System.out.println(d.startsWith("h"));
		System.out.println(d.endsWith("m"));
		System.out.println(d.startsWith("W"));
		
		//Compare two Strings
		String h="Abc";
		String j="abc";
		System.out.println(h.equals(j));
		System.out.println(h.equalsIgnoreCase(j));
		
		String f="flower";
		System.out.println(f.contains("Fl"));
		System.out.println(f.replace("fl","yd"));
		
		String y="   Kavya";
		System.out.println(y);
		System.out.println(y.trim());
		
		String g="Abcde";
		System.out.println(g.charAt(0));
		
		String z="welcome";
		System.out.println(z.substring(3));
		System.out.println(z.substring(0,4));
		
		//split words
		String v="Welcome to Luminar";
		String words[]=v.split(" ");
		for(String o:words)
		{
			System.out.println(o);
		}
		
		
		//split characters
		String r="hello";
		char ch[]=r.toCharArray();
		for(char cr:ch)
		{
			System.out.println(cr);
		}
	
		System.out.println();
	}

}
