package Constructor;
import java.util.Scanner;
public class ParameterizedConstructor {
  
	int a,b;
	ParameterizedConstructor()
  {
	 int a=0,b=0;
  }
	ParameterizedConstructor(int x,int y)
  {
	  a=x;
	  b=y;
  }
  void input() {
	  Scanner Sc=new Scanner(System.in);
	  System.out.println("Enter 1st No.");
	  a=Sc.nextInt();
	  System.out.println("Enter 2nd No.");
	  b=Sc.nextInt();
	  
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
	public static void main(String args[])
	{
		ParameterizedConstructor aa=new ParameterizedConstructor();
		aa.display();
		aa.input();
		aa.output();
	}
	
}
