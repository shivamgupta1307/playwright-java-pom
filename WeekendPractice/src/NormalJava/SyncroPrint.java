package NormalJava;

public class SyncroPrint {
	
	public static void main(String args[])
	{
		Printing1 aa=new Printing1();
		AN Thread1=new AN(aa);
		BN Thread2=new BN(aa);
		Thread1.start();
		Thread2.start();
	}

}

class Printing1 
{
	public void Paint(char ch)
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

class AN extends Thread
{
	Printing1 P;
	
	AN(Printing1 P) {
		this.P=P;
		
	}
	public void run()
	{
		P.Paint('*');
	}
	
}

class BN extends Thread
{
	Printing1 P;
	BN(Printing1 P) {
		this.P=P;
	}
	public void run()
	{
		P.Paint('#');
	}
}
