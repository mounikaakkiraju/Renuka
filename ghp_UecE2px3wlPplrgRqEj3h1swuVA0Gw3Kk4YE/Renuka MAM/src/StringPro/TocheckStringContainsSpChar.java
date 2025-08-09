package StringPro;

public class TocheckStringContainsSpChar 
{
	public static void main(String[] args) 
	{
		String s="$%^^";
		boolean b=true;
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			
			if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z') || (ch>='0' && ch<='9'))
			{
				b=false;
				break;
			}
			
		}
		
		if(b==true)	
		{
			System.out.println("String contains only special ch");
		}
		else
		{
			System.out.println("String not only contains special ch");
		}
		
	}

}
