package StringPro;

public class StringReverse 
{
	public static void main(String[] args) 
	{
		String name="mom is good";
		String rev="";
		for(int i=name.length()-1;i>=0;i--)
		{
			rev=rev+name.charAt(i);
		}
		System.out.println(rev);
		
		if(name.equals(rev))
		{
			System.out.println("its an Polindrome");
		}
		else
		{
			System.out.println("its not a polindrome");
		}
	
	
	}
	
	

}
