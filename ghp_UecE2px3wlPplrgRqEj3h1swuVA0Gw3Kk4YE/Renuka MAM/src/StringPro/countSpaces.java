package StringPro;

public class countSpaces
{
	public static void main(String[] args)
	{
	  String s="g o o d 1 2 3 @#";
	  
	 int count=0;
	  for(int i=0;i<=s.length()-1;i++)
	  {
		 char ch=s.charAt(i);
		 
		 if(ch==' ')
		 {
			 count++;
		 }
	  }
	  System.out.println("spaces :" +"--->"+count);
	 
		
	}

}
