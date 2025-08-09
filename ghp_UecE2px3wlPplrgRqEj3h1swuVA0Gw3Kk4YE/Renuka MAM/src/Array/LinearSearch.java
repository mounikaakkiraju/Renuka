package Array;

public class LinearSearch 
{
	public static void main(String[] args)
	{
		int a[]= {10,20,30,40};
		int ele=20;
		boolean b=false;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==ele)
			{
				b=true;
				break;
			}
			
		}
		if(b==true)
		{
			System.out.println("element found");
			
		}
		else
		{
			System.out.println("element not found");
		}
		
	}

}
