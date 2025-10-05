package Constructor;


public class Program2 {

	public static void main(String[] args) {
		new A().start();
		new B().start();
		new C().start();

	}

}
class A extends Thread
{
	public void run()
	{
		for(int i=1;i<=20;i++)
		{
			System.out.println("i="+i);
		}
	}
	
}
class B extends Thread
{
	public void run()
	{
		for(int j=1;j<=20;j++)
		{
			System.out.println("j="+j);	
		}
	}
}

class C extends Thread
{
	public void run()
	{
		for(int k=1;k<=20;k++)
		{
			System.out.println("k="+k);
		}
	}
}



