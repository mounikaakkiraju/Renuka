package Array;

public class MaxElement 
{
	public static void main(String[] args) 
	{
		int a[]= {12,23,45,6,78};
		
		int max=0;
		
		for(int i=0;i<a.length;i++)
		{
			if(max<a[i])
			{
				max=a[i];
			}
		}
		System.out.println(max);
	}

}
