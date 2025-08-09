package Program;

public class SumOfAllDigits 
{
	public static void main(String[] args)
	{
		int n=1234;
		int sum=0;
		int pro=1;
		
		for(int i=n;i>0;i=i/10)
		{
			int rem=i%10;
			sum=sum+rem;
			pro=pro*rem;
		}
		System.out.println(sum);
		System.out.println(pro);
		
		System.out.println("using Do while");
		
		int d=4351;
		int su=0;
		int pr=1;
		do
		{
			int x=d%10;
			
			d=d/10;
			su=su+x;
			pr=pr*x;
			System.out.println(su);
			System.out.println(pr);
			
		}while(d>0);
		
	}

}
