package StringPro;

import java.util.Arrays;

import javax.annotation.processing.AbstractProcessor;

public class CheckOvalsInString 
{
	public static void main(String[] args) 
	{
		String s="mounika";
		
		
		
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' ||ch=='u')
			{
				System.out.println(ch);
			}
			
			
		}
		
		
		
	}

}
