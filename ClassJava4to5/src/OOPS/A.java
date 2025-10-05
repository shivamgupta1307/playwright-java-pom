package OOPS;
public  class A {

	int a,b;
	void input()
	{
		a=20;
		b=30;
		
	}
	void show()
	{
		System.out.println("Addition="+(a+b));
	}
}
class B extends A
{
	int c;
	void getdata()
	{
		c=50;
	}
	void display()
	{
		System.out.println("Addition="+(a+b+c));
		
		
		
	}
}

	 
	 
	 
    

	


