package OOPS;

public class ElectricityBill {
	
	private String name;
	
	void Setname(String name)
	{
		this.name=name;
	}
	String getname()
	{
		return name;
	}
 
	
	void calculateBill(int units)
	{
		System.out.println("Cus Name is="+getname());
		System.out.println("Bill Amount="+units*5.00);
	}
}
class Domestic extends ElectricityBill
{
	void calculateBill1(int units)
	{
		System.out.println("Cus name="+getname());
		System.out.println("Bill Amount="+units*2.50);
	}
}

