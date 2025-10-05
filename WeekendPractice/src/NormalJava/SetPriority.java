package NormalJava;

import java.io.Serializable;

public class SetPriority {

	public static void main(String[] args) {
		
		Printing aa=new Printing();
		A ThreadA=new A(aa);
		B ThreadB=new B(aa);
		ThreadA.start();
		ThreadB.start();
	}

}

class Printing 
{
	 void print1(char ch)
	{
		for(int i=1;i<=10;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(ch);
			}
			System.out.println();
		}
		
	}
}
class A extends Thread
{
	Printing P;
	   A(Printing P)
	   {
	   this .P=P;
	   }
	   public void run()
	   {
		   P.print1('*');
	   }
	
}

class B extends Thread
{
   Printing P;
	   B(Printing P)
	   {
	   this .P=P;
	   }
	   public void run()
	   {
		   P.print1('#');
	   }
}


