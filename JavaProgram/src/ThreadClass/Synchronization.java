package ThreadClass;

public class Synchronization {

	public static void main(String[] args) {
		
   Printing aa=new Printing();
   Si ThreadSi=new Si(aa);
   Gi ThreadGi=new Gi(aa);
   ThreadSi.start();
   ThreadGi.start();
   
   
		
	}

}
class Printing
{
	void print(char ch)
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
class Si extends Thread
{
   Printing P;
	   Si(Printing P)
	   {
	   this .P=P;
	   }
	   public void run()
	   {
		   P.print('*');
	   }
}

class Gi extends Thread
{
	Printing P;
	Gi(Printing P)
	{
		this.P=P;
	}
	public void run()
	{
		P.print('#');
	}
}



