package Array;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class CopyEle 
{
	public static void main(String[] args)
	{
		int a[]= {10,20,30,40};
		int b[]=new int[a.length-1];
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the index");
		int ind=sc.nextInt();
		
		int j=0;
		for(int i=0;i<a.length;i++)
		{
			if( i!=ind)
			{
				b[j]=a[i];
				j++;
			}
			
		}
		System.out.println(Arrays.toString(b));
	}

}
