package Array;

public class MinElement
{
	public static void main(String[] args) 
	{
		int a[]= {1,12,23,34,45,56};
		
		int min=a[0];
		
		for(int i=0;i<a.length;i++)
		{
			if(min>a[i])
			{
				min=a[i];
			}
		}
		System.out.println(min);
	}

}
