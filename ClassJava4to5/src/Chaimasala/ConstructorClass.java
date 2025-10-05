package Chaimasala;
import java.util.Scanner;
public class ConstructorClass {
	
	int a,b;
	ConstructorClass()
	{
		a=0;
		b=0;
	}
	
	ConstructorClass(int x,int y)
	{
		a=x;
		b=y;
	}
	
	void inputdata()
	{
		a=10;
		b=20;
		/*Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st Number=");
		a=sc.nextInt();
		System.out.println("Enter 2nd Number=");
		b=sc.nextInt();
		*/
	}
	void display()
	{
		System.out.println("a="+a +"b="+b);
	}

	void output()
	{
		int c;
		c=a+b;
		System.out.println("Addition="+c);
	}
	
	


//class Doom

	public static void main(String args[])
	{
		
			ConstructorClass dd=new ConstructorClass();
			dd.inputdata();
			dd.display();
			dd.output();
	}
}