package OOPScon;

public class Plloi {
	
	void add(int x,int y)
	{
		System.out.println(x+y);
	}
	void add(int x,int y,int z)
	{
		System.out.println(x+y+z);
	}
	public static void main(String args[])
	{
		Plloi obj=new Plloi();
		obj. add(100,50,5);
	}
}
