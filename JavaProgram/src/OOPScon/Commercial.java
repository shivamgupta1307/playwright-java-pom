package OOPScon;

public class Commercial {
	
	private String name;
	
	void setname(String name)
	{
		this.name=name;
	}
	String getname()
	{
		return name;
	}
	void calculate(int units)
	{
		System.out.println("Coustmer name="+getname());
		System.out.println("Amount="+units*5.00);
	}
	
   }
class Domestic extends Commercial
{
	void calculate(int units)
	{
		System.out.println("Custmer name ="+getname());
		System.out.println("Amount= "+units*2.50);
	}
}
	
	

