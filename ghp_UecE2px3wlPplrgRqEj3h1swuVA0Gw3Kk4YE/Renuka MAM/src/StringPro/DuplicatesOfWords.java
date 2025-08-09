package StringPro;

import java.util.Arrays;

public class DuplicatesOfWords
{
	public static void main(String[] args)
	{
		String s="hi hi hello hello gd gd bye";
	
		String[] a = s.split(" ");
		
		
		for(int i=0;i<a.length;i++)
		{
			String x=a[i];
			
			int count=0;
			
			for(int j=i+1;j<a.length;j++)
			{
				String y=a[j];
				
				if(x.equals(y))
				{
					count++;
				}
			}
			
			if(count>=1)
			{
				System.out.println(x);
			}
		}
		
	}

}
