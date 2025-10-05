package ThreadClass;

public class GetPriority {

	public static void main(String[] args) {
		D aa=new D();
		E bb=new E();
		F cc=new F();
		aa.setPriority(Thread.MIN_PRIORITY);
		bb.setPriority(Thread.NORM_PRIORITY);
		cc.setPriority(Thread.MAX_PRIORITY);
		
		System.out.println("\n Inside main Thread and its Id is "+Thread.currentThread().getId()+"\nmain Thread Priority ="+Thread.currentThread().getPriority());
    System.out.println("\n Now Call Other Thread : Thread A->Thread B->Thread C");
    aa.start();
    bb.start();
    cc.start();
	}

}
class D extends Thread
{
	public void run()
	{
		System.out.println("\n InsideThread D:Thread ID:\t "+Thread.currentThread().getId()+"\nThread Priority ="+Thread.currentThread().getPriority());
		
	}
}
class E extends Thread
{
	public void run()
	{
		System.out.println("\n InsideThread E:Thread ID:\t "+Thread.currentThread().getId()+"\nThread Priority ="+Thread.currentThread().getPriority());
		
	}
}
class F extends Thread
{
	public void run()
	{
		System.out.println("\n InsideThread F:Thread ID:\t "+Thread.currentThread().getId()+"\nThread Priority ="+Thread.currentThread().getPriority());
		
	}
}
