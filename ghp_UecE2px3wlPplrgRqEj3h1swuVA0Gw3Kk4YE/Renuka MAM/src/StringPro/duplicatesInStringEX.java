package StringPro;

import java.util.Arrays;

public class duplicatesInStringEX 
{
	public static void main(String[] args)
	{
		String s="javampp";
		char c[]=s.toCharArray();
		
		
		for(int i=0;i<=s.length()-1;i++)
		{
			char x=s.charAt(i);
			
			int count=0;
			
			for(int j=0;j<=s.length()-1;j++)
			{
				char y=s.charAt(j);
				
				if(x==y)
				{
					count++;
				}
				
			}
			if(count==1)
			{
				System.out.println(x);
			}
		}
		
		
	}

}
