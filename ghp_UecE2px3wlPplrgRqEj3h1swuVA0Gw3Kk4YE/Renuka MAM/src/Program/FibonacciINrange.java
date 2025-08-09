package Program;

import java.util.Scanner;

public class FibonacciINrange
{
	public static void main(String[] args)
	{
		
		int n1=0;
		int n2=1;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num : ");
		int num=sc.nextInt();
		
		boolean flag=false;
		for(int i=0;i<=10;i++)
		{
			
			sum=n1+n2;
			n1=n2;
			n2=sum;
			
			if(num==n1)
			{
				flag=true;
				break;
			}
			
	    }
		if(flag==true)
		{
			System.out.println("its belongss to belongs to fibonaci series");
		}
		else
		{
			System.out.println("its not belongs to fibonaci series");
			
		}
		
		
		
	
		
	
	
	}
}
