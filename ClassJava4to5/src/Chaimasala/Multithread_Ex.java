package Chaimasala;

public class Multithread_Ex {

	public static void main(String[] args) {
		new SA().start();
		new DA().start();
		new SD().start();

	}

}

class SA extends Thread
{
	public void run()
	{
		for(int i=1;i<=20;i++)
		{
			System.out.println("i="+i);
		}
	}
}

class DA extends Thread
{
	public void run()
	{
		for(int j=1;j<=20;j++)
		{
			System.out.println("j= "+j);
		}
	}
}
class SD extends Thread
{
	public void run()
	{
		for(int k=1;k<=20;k++)
		{
			System.out.println("k= "+k);
		}
	}
}
