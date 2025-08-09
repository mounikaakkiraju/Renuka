package StringPro;

public class ConvertUpperToLower 
{
	public static void main(String[] args) 
	{
		String s="APPLE123@";
		
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			//System.out.println((int)ch);
			int n=ch+32;
			if(ch>='A' && ch<='Z')
			{
				System.out.println((char)n);
			}
			else
			{
				System.out.println(ch);
			}
			
			
			
			 
		}
		
	}

}
