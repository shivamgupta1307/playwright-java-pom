package NormalJava;

public class CoommrBill 
{
	
	private String name;
	void setname(String name)
	{
		this.name=name;
	}
	String getname()
	{
		return name;
		
	}
	void calculateBill(int units)
	{
		System.out.println("Customer :-"+getname());
		System.out.println("Bill Amount :-"+units*5.00);
	}

	
	
}

class Domestic extends CoommrBill
{
	void calculatebill(int units)
	{
		System.out.println("customer :- "+getname());
		System.out.println("Billamount :- "+units*2.50);
	}
}
