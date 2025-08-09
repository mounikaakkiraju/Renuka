package StringPro;

import java.util.Arrays;

public class AssciValueOfArray
{
	public static void main(String[] args) 
	{
		String s="appleMou";
		int  a[]=new int[s.length()];
		
		for(int i=0;i<=s.length()-1;i++)
		{
			int ch=s.charAt(i);
			a[i]=ch;
		}
		
		System.out.println(Arrays.toString(a));
		
		
		
	}

}
