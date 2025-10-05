package OOPSJava;

public class A {
	
	int a ,b;
	void input()
	{
		a=20;
		b=10;
		
	}
	
    
}
class B extends A
{
	
	void input1()
	{
	 System.out.println("Addition "+(a+b));
	}
	
	
}
class C extends B
{
	void subtrac()
	{
		System.out.println("Subtraction "+(a-b));
	}
}