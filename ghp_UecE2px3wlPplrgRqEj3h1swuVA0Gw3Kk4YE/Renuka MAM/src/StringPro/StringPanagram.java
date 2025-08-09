package StringPro;

public class StringPanagram
{
	public static void main(String[] args) 
	{
		String s="the quick brown fox jumps over the lazy dog 123";
		char ch[]=s.toCharArray();
		
		int count=0;
		boolean b=true;
		for(int i=0;i<ch.length;i++)
		{
			for(int j=i+1;j<ch.length;j++)
			{
				if(ch[i]==ch[j])
				{
					ch[i]='@';
					
				}
			}
		}
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]>='a'&&ch[i]<='z')
			{
				count++;
			}
		}
		if(count==26)
		{
			System.out.println("its an panagram");
		}
		else
		{
			System.out.println("its not a panagram");
		}
		
	}

}
