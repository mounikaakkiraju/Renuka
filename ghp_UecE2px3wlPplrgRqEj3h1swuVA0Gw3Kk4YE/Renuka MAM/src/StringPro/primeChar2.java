package StringPro;

public class primeChar2 
{
	public static void main(String[] args) 
	{
		String s="mounika";
		char c[]=s.toCharArray();
		
		for(int i=0;i<c.length;i++)
		{
			int ch = (int)c[i];
			int count =0;
			for(int a=1;a<=ch;a++)
			{
				int rem = ch%a;
				
				if(rem==0)
				{
					
					count++;
				}
				
			}
			if(count==2)
			{
				System.out.println(ch);
				System.out.println((char)ch);
			}

		}
		
		
		
	}

}
