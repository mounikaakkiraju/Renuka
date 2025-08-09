package StringPro;

public class DuplicatesInString
{
	public static void main(String[] args)
	{
		String name="java";
		
		for(int i=0;i<=name.length()-1;i++)
		{
			char ch=name.charAt(i);
			for(int j=i+1;j<=name.length()-1;j++)
			{
				char ch1=name.charAt(j);
				if(ch==ch1)
				{
					System.out.println(ch);
					
				}
			}
			
		}
		
		
		
		
		
	}

}
