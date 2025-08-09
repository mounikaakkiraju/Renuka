package Array;

import java.util.Arrays;

public class Array2 
{
	public static void main(String[] args)
	{
		int a[] = {12, 34, 56, 67, 65, 11};
        int b[]=new int[a.length];
        for(int i=0;i<=a.length-1;i++)
        {
        	b[i]=a[i];
        	//System.out.println(b[i]);
        }
        
        for(int x=a.length-1;x>=0;x--)
        {
        	if(x%2!=0)
        	{
        		a[x]=a[x];
        	}
        	else
        	{
        		a[x]=b[x];
        	}
        	System.out.println(a[x]);
        }
        
      
         





		
	}

}
