package StringPro;

public class FirstLetterCapital 
{
	public static void main(String[] args)
	{
		String s ="my name is mounika";
		String a[]=s.split(" ");
		
		for(int i=0;i<=a.length-1;i++)
		{
			  String st=a[i];
			  
			  for(int j=0;j<=st.length()-1;j++)
			  {
				  char ch = st.charAt(j);
				  
				  if(j==0)
				  {
					  int in = ch-32;
					  System.out.print((char)in);
				  }
				  else
				  {
					  System.out.print(ch);
				  }
			  }
			 System.out.print(" ");   
		}
		
		
	}

}
