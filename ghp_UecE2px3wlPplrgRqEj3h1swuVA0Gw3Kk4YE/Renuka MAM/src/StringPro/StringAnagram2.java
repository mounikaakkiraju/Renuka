package StringPro;

import java.util.Arrays;

public class StringAnagram2 
{
	public static void main(String[] args) 
	{
		String s1="hello";
		String s2="lloeh";
		
		char x[]=s1.toCharArray();
		char y[]=s2.toCharArray();
		
		Arrays.sort(x);
		Arrays.sort(y);
		
		String s3=new String(x);
		String s4=new String(y);
		
		if(s3.equalsIgnoreCase(s4))
		{
			System.out.println("ita an anagram");
		}
		else
		{
			System.out.println("its not an anagram");
		}
		
	}

}
