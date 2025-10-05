package OOPS;
import java .util.Scanner;
public class Inherit {
	int a;
	void intput()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number=");
		a=sc.nextInt();
	}

}
class K  extends Inherit
{
	int b;
	void getdata()
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter second number=");
		b=sc.nextInt();
	}
	
}
class C extends K
{
	void display()
	{
		System.out.println("Addition="+(a+b));
	}
}
