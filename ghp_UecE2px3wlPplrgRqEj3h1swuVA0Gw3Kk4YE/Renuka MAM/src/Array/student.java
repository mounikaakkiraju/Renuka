package Array;

import java.util.Arrays;

public class student
{
	String name="tom";
	
	student[] s =new student[4];
	
	public static void main(String[] args)
	{
		
		student s1=new student();
		student s2=new student();
		student s3=new student();
		
		s[0]=s1;
		s[1]=s2;
		s[2]=s3;
	
		System.out.println(Arrays.toString(s));
		
	}
}
