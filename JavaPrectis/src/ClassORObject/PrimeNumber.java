package ClassORObject;
import java.util.Scanner;

public class PrimeNumber {

	int n;
	void getdata()
	{
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter No to check:");
		n=Sc.nextInt();
	}
	void putdata()
	{
		int i,count=0;
		for(i=1;i<=n;i++)
		{
			if (n%i==0)
				count=count+1;
		}
		if(count==2)
			System.out.println("Prime Number");
		else
			System.out.println("Not Prime Number");
	}
   public static void main(String args[])
   {
	   PrimeNumber aa=new PrimeNumber ();
	   aa.getdata();
	   aa.putdata();
}
}
