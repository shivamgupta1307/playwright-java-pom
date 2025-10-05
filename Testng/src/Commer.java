
public class Commer {

	
	
	private String name;
	void setname(String name)
	{
		this.name=name;
	}
	String getname()
	{
		return name;
	}
	
	void calculatebill(int units)
	{
		System.out.println("name is :-"+getname());
		System.out.println("Amount is :-"+units*5.00);
	}
}

class Domestic extends Commer
{
	void calculatebill(int units)
	{
		System.out.println("name is "+getname());
		System.out.println("Amount is " +units*2.50);
	}
}

class run{
	public static void main(String args[])
	{
		Domestic dd=new Domestic();
		dd.setname("shivam");
		dd.calculatebill(20);
	
	}
}

