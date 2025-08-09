package Array;

import java.lang.reflect.Array;
import java.util.Arrays;

public class InsertionSort 
{
	public static void main(String[] args) 
	{
		int a[]= {1,4,2,5,8,7};
		
		int temp;
		int j;
		
		for(int i=1;i<=a.length-1;i++)
		{
			temp=a[i];
			j=i-1;
			
			while(a[j]>temp && j>=0)
			{
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=temp;
		}
		System.out.println(Arrays.toString(a));
		
	}

}
