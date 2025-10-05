package StringJava;
import java.util.Scanner;
public class FirstStringpro {

	public static void main(String args[])
	{
		String name =new String();
		String Address=new String();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Name");
	     name=sc.nextLine();
	     System.out.println("Enter Your Adress");
	     Address=sc.nextLine();
	
	     System.out.println("Your Name = "+name +"\nYour Address ="+Address);
	}
}