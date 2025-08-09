package Program;

import java.util.Scanner;

public class SunnyNum 
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number : ");
		int num=sc.nextInt();
		
		int next=num+1;
		boolean flag=false;
		for(int i=1;i<=next;i++)
		{
			if(next==i*i)
			{
				flag=true;
			}
		}
		if(flag==true)
		{
			System.out.println("its a sunny number");
		}
		else
		{
			System.out.println("its not a sunny number");
		}
		
	}

}
