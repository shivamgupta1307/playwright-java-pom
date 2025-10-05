package ThreadClass;

public class FirstPro {

	public static void main(String[] args) {
		A aa=new A();
		B bb=new B();
		C cc=new C();
		cc.setPriority(Thread.MAX_PRIORITY);
		bb.setPriority(aa.getPriority()+1);
		aa.setPriority(Thread.MIN_PRIORITY);
		
		System.out.println("Thread A Start..");
		aa.start();
		
		System.out.println("Thread B Start..");
		bb.start();
      
		System.out.println("Thread C Start..");
		cc.start();
	}

}
class A extends Thread
{
	public void run()
	{
		System.out.println("Thread A start");
		for(int i=1;i<=5;i++)
		{
			System.out.println("From thread A: i="+i);
		}
		System.out.println("Thread A end..");
	}
}
class B extends Thread 
{
	public void run()
	{
   System.out.println("Thread B start");
	for(int j=1;j<=5;j++)
	{
		System.out.println("From thread B: j="+j);
	}
	System.out.println("Thread B end..");
	}
}
class C extends Thread 
{
	public void run()
	{
   System.out.println("Thread C start");
	for(int k=1;k<=5;k++)
	{
		System.out.println("From thread C: k="+k);
	}
	System.out.println("Thread C end..");
	}
}




