
package NikkuJava;
import java.util.Scanner;
public class IfAndElse {

	public static void main(String[] args) {
     		
 int a,b,c;
 Scanner sc=new Scanner(System.in);
 System.out.println("Enter First Number A:");
 a=sc.nextInt();
 System.out.println("Enter second Number B:");
 b=sc.nextInt();
 System.out.println("Enter 3rd Number C");
 c=sc.nextInt();
 if(a>b&&a>c)
	 System.out.println("Max Number A="+a);
 else if(b>c &&b>a)
	 System.out.println("Max Number B="+b);
 else 
    System.out.println("Max Number C="+c);
 
	}

}
