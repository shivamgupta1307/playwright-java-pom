package Chaimasala;

public class SyncroExam {

	public static void main(String[] args) {
		Printing aa=new Printing();
		KR Thread1=new KR(aa);
		BA Thread2=new BA(aa);
		Thread1.start();
		Thread2.start();

	}

}

class Printing
{
	 void print(char ch)//synchronized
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

class KR extends Thread
{
	Printing P;
	KR(Printing P) 
	{
		this.P=P;
		
	}
	public void run()
	{
	P.print('*');
	}
}
class BA extends Thread
{
	Printing P;
	BA(Printing P)
	{
		this.P=P;
	}
	public void run()
	{
		P.print('#');
	}
}
