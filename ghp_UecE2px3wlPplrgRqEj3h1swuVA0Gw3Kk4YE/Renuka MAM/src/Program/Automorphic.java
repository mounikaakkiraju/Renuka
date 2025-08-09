package Program;

public class Automorphic 
{
	public static void main(String[] args) 
	{
		int num=11;
		int sq=num*num;
		boolean flag=false;
		for(int i=num;i>0;i=i/10 )
		{
			
			int r1=i%10;
			
			for(int x=sq;x>0;x=x/10)
			{
				
				int r2=x%10;
				 if(r1==r2)
				 {
					 flag=true;
				 }
				 
			}
		}
		if(flag==true)
		{
			System.out.println("its an automorphic");
		}
		else
		{
			System.out.println("not");
		}
	}

}
