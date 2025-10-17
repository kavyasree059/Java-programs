package StringFunctions;

public class Split_sentence_check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s3="Selenium webdriver is used for webapplication testing";
		String s[]=s3.split(" ");
		for(String s1:s)
		{
			System.out.println(s1);
		
			
           if(s1.contains("webapplication"))
        {
		
		break;
		
		
	}

}}}
