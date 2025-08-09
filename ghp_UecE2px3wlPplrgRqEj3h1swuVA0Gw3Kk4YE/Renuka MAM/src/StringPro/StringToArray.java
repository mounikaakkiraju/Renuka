package StringPro;

import java.util.Arrays;

public class StringToArray 
{
	public static void main(String[] args)
	{
		String s="mouni";
		char a[]=new char[s.length()];
		int count=0;
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			a[i]=ch;
			count++;
		}
		
		System.out.println(Arrays.toString(a));
		
		System.out.println(count);
		
	}
	
	
	

}
