package Program;

public class SPY
{
	public static void main(String[] args) 
	{
		int num=123;
		int sum=0;
		int pro=1;
		
		for(int i=num;i>0;i=i/10)
		{
			int rem=i%10;
			sum=sum+rem;
			pro=pro*rem;
		}
		if(sum==pro)
		{
			System.out.println("its a spy number");
		}
		else
		{
			System.out.println("its not a spy number");
		}
		
	}

}
