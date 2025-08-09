package Program;

public class PrimeInGivenNum 
{
	public static void main(String[] args) 
	{
		int num=8376;
		
		int rem=0;
		for(int i=num;i>0;i=i/10)
		{
			rem=i%10;
			
			int count=0;
	       for(int x=1;x<=rem;x++)
	       {
	    	   if(rem%x==0)
	    	   {
	    		   count++;
	    	   }
	       }
	       if(count==2)
			{
				System.out.println(rem);
			}
		}
		
	}

}
