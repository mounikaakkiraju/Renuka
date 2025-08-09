package StringPro;

public class ToCheckStringHaveOnlyLetters 
{
	public static void main(String[] args) 
	{
		String s="hello123mm";
		boolean b=true;
		for(int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			
			if((ch>='a' && ch<='z') && (ch>='A' && ch<='Z'))
			{
				b=true;
			}
			else
			{
				b=false;
				break;
			}
		}
		
		if(b==true)	
		{
			System.out.println("String contains only letters");
		}
		else
		{
			System.out.println("String contains num also");
		}
		
	}

}
