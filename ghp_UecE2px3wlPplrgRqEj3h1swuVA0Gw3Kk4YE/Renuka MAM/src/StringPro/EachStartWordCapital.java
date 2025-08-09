package StringPro;

import java.util.Arrays;

public class EachStartWordCapital 
{
	public static void main(String[] args)
	{
		String s="my name is smith";
		String a[]=s.split(" ");
		
		for(int i=0;i<=a.length;i++)
		{
			
			String st=a[i];	
		    char c=st.charAt(0);
			int n=c-32;
			char x=(char)n;
		
			System.out.println(x);
			
		}
		
		
			
			
			
	
		
	}

}
