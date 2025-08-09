package Program;

public class ProOFfactors 
{
	public static void main(String[] args)
	{
		int n=6;
		int pro=1;
		
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				pro=pro*i;
			}
		}
		System.out.println(pro);
		
	}

}
