package Array;

public class Reverse 
{
	public static void main(String[] args) 
	{
		int a[]= {10,20,30,40,50};
		
		int b[]=new int[a.length];
		
		for(int i=a.length-1;i>=0;i--)
		{
			
			for(int j=0; ; j++)
			{
				b[j]=a[i];
				System.out.println(b);
			}
			
		}
		
	}

}
