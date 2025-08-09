package Array;

public class OddElements 
{
	public static void main(String[] args) 
	{
		int a[]= {23,34,24,56,12,13,20};
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2!=0)
			{
				System.out.println(a[i]);
			}
		}
		
	}

}
