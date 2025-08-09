package Array;

import java.util.Arrays;
import java.util.Scanner;

public class InsertEleAtParticularIndex 
{
	public static void main(String[] args)
	{
		int a[]= {10,23,45,56,67};
		int b[]=new int[a.length+1];
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the index");
		int ind=sc.nextInt();
		
		System.out.println("enter the element");
		int ele=sc.nextInt();
		
		int j=0;
		for(int i=0;i<b.length;i++)
		{
			
			if(i==ind)
			{
				
				b[i]=ele;
			}
			else
			{
				b[i]=a[j];
				j++;
			}
		}
		System.out.println(Arrays.toString(b));
	}

}
