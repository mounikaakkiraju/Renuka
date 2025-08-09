package PattrenProgram;

public class N_shape 
{
	public static void main(String[] args)
	{
	   for(int i=1;i<=4;i++)
	   {
		   for(int j=1;j<=4;j++)
		   {
			   if(j==1 || j==4 || i==j)
			   {
				   System.out.print("* ");
			   }
			   else
			   {
				   System.out.print("  ");
			   }
		   }
		   System.out.println(" ");
	   }
	   
	   System.out.println("print the Z-shape");
	   
	   for(int i=1;i<=4;i++)
	   {
		   for(int j=1;j<=4;j++)
		   {
			   if(i==1 || i==2&&j==3 || i==3&&j==2 || i==4)
			   {
				   System.out.print("* ");
			   }
			   else
			   {
				   System.out.print("  ");
			   }
		   }
		   System.out.println("");
	   }
	   System.out.println("X-shape");
	   int n=5;
	   
	   for(int i=1;i<=n;i++)
	   {
		   for(int j=1;j<=n;j++)
		   {
			  if(i+j==n+1 || i==j)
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
	   
	   System.out.println("Box shape with diagonals");
	   
	   int n1=5;
	    for(int i=1;i<=n1;i++)
	    {
	    	for(int j=1;j<=n1;j++)
	    	{
	    		if(i==j || i+j==n+1 || i==1 || i==n1 || j==1 || j==n1)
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
