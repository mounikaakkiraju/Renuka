package Array;

import java.util.Arrays;

public class array1 
{
	public static void main(String[] args) 
	{
		int a[] = {2,3,4,5,6,7};
		
		for(int i=a.length-1;i>=0;i--)
		{
			if(i%2!=0)
			{
				System.out.println(a[i]);
		
			}
			else
			{
				a[i]=0;
				
				for(int j=0;j<a.length;j++)
				{
					if(a[j]==0)
					{
						a[i]=a[j];
					}
					
				}
				
			}
			
		}
		
		
	}

}
