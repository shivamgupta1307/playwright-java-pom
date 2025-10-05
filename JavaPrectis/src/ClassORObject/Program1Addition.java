package ClassORObject;
import java.util.Scanner;
public class Program1Addition {
	 
	int a,b;
	void getdata()
	{
	Scanner Sc=new Scanner(System.in);
	System.out.println("Enter First Number:");
	a=Sc.nextInt();
	System.out.println("Enter Second Number:");
	b=Sc.nextInt();
	}
	void putdata()
	{
		System.out.println("Addition="+(a+b));
	}
	public static void main(String args[])
	{
		Program1Addition aa=new Program1Addition();
		aa.getdata();
		aa.putdata();
	}
}
		
	


