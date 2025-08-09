package StringPro;

public class PrimeChar 
{
	public static void main(String[] args)
	{
		String s="mounika";
        
        for(int i=0;i<=s.length()-1;i++)
        {
        	char ch=s.charAt(i);
        	int count=0;
        	int n=(int)ch;
        	
        	for(int j=1;j<=n;j++)
        	{
        		if(n%j==0)
        		{
        			count++;
        		}
        	}
        	if(count==2)
            {
            	System.out.println(ch);
            
            }
        	
        }
        
		
	}

}
