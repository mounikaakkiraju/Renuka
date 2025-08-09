package Program;

public class Power 
{
	public static void main(String[] args) 
	{
		int base=2;
		int expo=4;
		int power=1;
		for(int i=1;i<=expo;i++)
		{
			power=base*power;
		}
		System.out.println(power);
	}

}
