package Chaimasala;

public class interface_RunnableJava {

	public static void main(String[] args) {
		Data9 aa=new Data9();
		Thread tt=new Thread(aa);
		tt.start();
		System.out.println("All Thread is end");

	}

}

class Data9 implements Runnable
{
	public void run()
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println("The Data9 is thread start="+i);
		}
		System.out.println("The Data9 is thread end");
	}
}
