package StringPro;

import java.util.Arrays;

public class po
{
	public static void main(String[] args) 
	{
		String s="java is pro lang";
		
		String a[]=s.split(" ");
		
		for(int i=0;i<=a.length;i++)
		{
			System.out.println(a[i]);
			
			for(int j=i+1;j<=a.length;j++)
			{
				System.out.println(a[j]);
			}
		}
		
	}

}
