package StringPro;

import java.util.Arrays;

public class String1 
{
	public static void main(String[] args)
	{
		
		String s="mouni";
		System.out.println(s.length());
		
		System.out.println("------------------------");
		
		System.out.println(s.charAt(3));
		
		System.out.println("--------------------------");
		
		for(int i=0;i<=s.length()-1;i++)
		{
			System.out.println(s.charAt(i));
		}
		
		System.out.println("-------------------------------");
		
		System.out.println(s.toUpperCase());
		
		System.out.println(s.toLowerCase());
		
		System.out.println("-------------------------------");
		
		char ch[]=s.toCharArray();
		System.out.println(Arrays.toString(ch));
		
		
		
		
	}

}
