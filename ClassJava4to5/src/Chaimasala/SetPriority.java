package Chaimasala;

public class SetPriority {

	public static void main(String[] args) {
		AN aa=new AN();
		DF bb=new DF();
		SG cc=new SG();
		aa.setPriority(Thread.MIN_PRIORITY);
		bb.setPriority(Thread.NORM_PRIORITY);
		cc.setPriority(Thread.MAX_PRIORITY);
		
		System.out.println("\n Inside Thread and its Id is=" +Thread.currentThread().getId() +"\n main Thread Priority="+Thread.currentThread().getPriority());
	    System.out.println("\n Now Calling Other Threads: Thread AN->Thread DF->Thread SG");
	    aa.start();
	    bb.start();
	    cc.start();
		

	}

}

class AN extends Thread
{
	public void run()
	{
		System.out.println("\n Inside Thread AN:\nThread ID:\t" +Thread.currentThread().getId() +"\n Thread Priority="+Thread.currentThread().getPriority());
		
	}
}
class DF extends Thread
{
	public void run()
	{
		System.out.println("\n Inside Thread DF:\nThread ID:\t" +Thread.currentThread().getId() +"\n Thread Priority="+Thread.currentThread().getPriority());
		
	}
}

class SG extends Thread
{
	public void run()
	{
		System.out.println("\n Inside Thread SG:\nThread ID:\t" +Thread.currentThread().getId() +"\n Thread Priority="+Thread.currentThread().getPriority());
	
	}
}
