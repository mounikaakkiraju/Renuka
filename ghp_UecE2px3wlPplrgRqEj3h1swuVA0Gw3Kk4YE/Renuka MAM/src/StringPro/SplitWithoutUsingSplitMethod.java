package StringPro;

import java.util.Arrays;

public class SplitWithoutUsingSplitMethod
{
	public static void main(String[] args)
	{
		String s="my name is smith";
		String a[]=new String[4];
		
		String str="";
		int j=0;
        for(int i=0;i<s.length();i++)
        {
        	char ch=s.charAt(i);
        	
        	
        	 if(ch!=' ')
         	{
         		str=str+ch;
         	}
         	else
         	{
         		a[j]=str;
         		j++;
         		str="";
         		
         	}
        	 
        	 a[j]=str;
         	
        }
        
        System.out.println(Arrays.toString(a));
	}

}
