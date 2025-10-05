package NikkuJava;
import java.util.Scanner;
public class DifferentAge {

	public static void main(String[] args) {

		  int a,b,c;
		Scanner sc=new Scanner(System.in);

	System.out.println("Enter 1st Number:");
		a=sc.nextInt();
		System.out.println("Enter 2nd Number:");
		b=sc.nextInt();
		System.out.println("Enter 3rd Number:");
		c=sc.nextInt();
		if(a>b && b>c && c<a)
		{
		System.out.println("Medil Age");
		}
		else 
			System.out.println("This is not Medil age");
		
		
	}

}
