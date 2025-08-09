package Program;

public class HappyNumORsad 
{
	public static void main(String[] args) 
	{
		int n=13;
		int sum=0;
		for(int i=n;i>0;i=i/10)
		{
			int rem=i%10;
			int sq=rem*rem;
			sum=sum+sq;
			System.out.println(sq);
			System.out.println(sum);
		}
		if(sum==1)
		{
			
		}
		
		
		
	}

}
