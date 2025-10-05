package Chaimasala;

public class ThreadLife {

	public static void main(String[] args) {
		
		YieldMethod thread1=new YieldMethod();
		StopMethod  thread2=new StopMethod();
		SleepMethod thread3=new SleepMethod();
		System.out.println("YieldMethod start");
		thread1.start();
		System.out.println("StopMethod start");
		thread2.start();
		System.out.println("SleepMethod start");
		thread3.start();
	}

}

class YieldMethod extends Thread
{
	public void run()
	{
		for(int i=1;i<=7;i++)
		{
			System.out.println("\n YieldMethod start i="+i);
		if(i==1)
		Thread.yield();
		
	    }
		System.out.println("YieldMethod is end");
	}
}
class StopMethod extends Thread
{
	public void run()
	{
	  for(int j=1;j<=7;j++)
	  {
		  System.out.println("\n YieldMethod start j="+j);
		  if(j==4)
			  stop();
	  }
	  System.out.println("StopMethod is end");
	}
}
class SleepMethod extends Thread
{
	public void run()
	{
		for(int k=1;k<=7;k++)
		{
			System.out.println("\n YieldMethod start k="+k);
			if(k==1)
			try {
				sleep(2000);
				}
			catch(Exception e)
			{
				
			}
		}
	}
}
