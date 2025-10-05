package NikkuJava;
import java.util.Scanner;
public class EvenOdd {

	public static void main(String[] args) {
   int n ,s;
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter Number :");
   n=sc.nextInt();
  /* if(n%2==0)
   {
	   System.out.println("Even Number");

   }
   else
	   System.out.println("Odd Number");
	*/
   System.out.println("Enter 2nd Number :");
   s=sc.nextInt();
   if(n>s)
	   System.out.println("N Gretest Number");
   else if(s>n)
	   System.out.println("S Gretest Number");
   else
	   System.out.println("Not Gretest Number");
	}

}
