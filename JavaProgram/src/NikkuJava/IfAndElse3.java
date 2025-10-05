//Write a program to check a number is odd or even.

package NikkuJava;
import java.util.Scanner; 
public class IfAndElse3 {

	public static void main(String[] args) {
   int a,b;
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter Fast Number:");
   a=sc.nextInt();
   
   System.out.println("Enter second Number:");
   b=sc.nextInt();
   if(a%2==0)
	   System.out.println("Even");
   else
	   System.out.println("Odd");
	

	
	}

}
