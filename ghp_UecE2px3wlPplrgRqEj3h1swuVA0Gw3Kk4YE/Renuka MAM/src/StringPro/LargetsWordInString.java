package StringPro;

import java.util.Arrays;

public class LargetsWordInString 
{
	public static void main(String[] args) 
	{
		String s="hi hello welcome byeeeeeeee";
		
		String a[]=s.split(" ");
		
		String max=a[0];
		
		for(int i=0;i<a.length;i++)
		{
			if(max.length()<a[i].length())
			{
				max=a[i];
			}	
		}
		System.out.print(max);
	}
	  
	
	

}
