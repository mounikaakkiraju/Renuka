package Array;

public class PrintUniqueEle
{
	public static void main(String[] args)
	{
		int a[]= {10,23,10,34,45,15};
		
		for(int i=0;i<=a.length;i++)
		{
			int count=1;
			
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					count++;
					a[j]=Integer.MAX_VALUE;	
				}
			}
			
			if(a[i]!=Integer.MAX_VALUE && count==1)
			{
				System.out.println(a[i]);
			}
			
						
		}
		
		
		
		
	}

}
