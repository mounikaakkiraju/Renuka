package PattrenProgram;

public class L_shape
{
	public static void main(String[] args) 
	{
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
			{
			    if(i==4 || j==1)
			    {
			    	System.out.print("* ");
			    }
			    
			}
			System.out.println();
		}
		
		System.out.println("Oppo L shape");
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
			{
			    if(i==4 || j==4)
			    {
			    	System.out.print("* ");
			    }
			    else
			    {
			    	System.out.print("  ");
			    }
			    
			}
			System.out.println();
		}
		System.out.println("Inverted L shape");
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
			{
				if(i==1 || j==1)
				{
					System.out.print("* ");
				}
			}
			System.out.println();
		}
		System.out.println("Inverted Oppo to L shape");
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=4;j++)
			{
				if(i==1 || j==4)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
	}

}
