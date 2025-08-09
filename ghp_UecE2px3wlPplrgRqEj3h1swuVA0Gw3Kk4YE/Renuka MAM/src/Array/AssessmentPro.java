package Array;

public class AssessmentPro 
{
	public static void main(String[] args)
	{
		double a[] = {1,10,23,0.34,20,42,64,13};
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>=1)
			{
				if(a[i]!=42)
				{
					System.out.println(a[i]);
				}
				else
				{
					break;
				}
			}
			
		}
		
	}

}
