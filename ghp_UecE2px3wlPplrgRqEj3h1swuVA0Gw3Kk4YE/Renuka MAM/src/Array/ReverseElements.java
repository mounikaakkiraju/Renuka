package Array;

public class ReverseElements 
{
	public static void main(String[] args)
	{
		int a[]= {209,23,35,56,78,89};
		
		int rev=0;
		for(int i=0;i<a.length;i++)
		{
			
			int rem=a[i]%10;
			rev=rev*10+rem;
			
	       	rev=a[i];
	       	
	       	System.out.println(rev);
			
		}
		
		
		
	}

}
