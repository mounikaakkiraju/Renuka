package jav;

public class TypeCasting
{
	public static void main(String[] args)
	{
		phone p = new phone();
		
		p.setbrand("oppo");
		System.out.println(p.getbrand());
		
		
	}
}
class phone
{
  private String brand;
  private int price;
  
   public String getbrand()
   {
	   return brand;
   }
   public void setbrand(String brand)
   {
	   this.brand=brand;
   }
	
}


