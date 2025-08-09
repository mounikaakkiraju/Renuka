package StringPro;

import java.util.Arrays;

public class StartLetterCap
{
	public static void main(String[] args) 
	{
		String s="mounika";
		
		char a[]=new char[s.length()];
		
		for(int i=0;i<=s.length()-1;i++)
		{
			
			int n=s.charAt(0);
			int st = n-32;	
			a[0]=(char)st;
			
			char ch=s.charAt(i);
			a[i]=ch;
			
		}
		System.out.println(Arrays.toString(a));
		
	}

}
