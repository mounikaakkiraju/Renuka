package Program;

public class PerfectSq
{
	public static void main(String[] args) 
	{
		int sq=25;
		boolean flag=false;
		
	    for(int i=1;i<=sq;i++)
	    {
	    	int res=i*i;
	    	
	    	if(sq==res)
	    	{
	    		flag=true;
	    	}
	    }
	    if(flag==true)
	    {
	    	System.out.println("its a perfect sq ");
	    }
	    else
	    {
	    	System.out.println("not a perfect sq");
	    }
	    
		
	}

}
