package Chaimasala;
import java.util.Scanner;

public class ADD 
{
    int a,b;//class variable
    
     void getdata()
     {
    	 Scanner sc=new Scanner (System.in);
    	 System.out.println("Enter first Number=");
    	 a=sc.nextInt();
    	 System.out.println("Enter second Number=");
    	 b=sc.nextInt();
     }
     void putdata()
     {
    	 System.out.println("Addition="+(a+b));
     }
     
     public static void main(String args[])
     {
    	 ADD obj=new ADD();
    	 obj.getdata();
    	 obj.putdata();
     }
}
 
     
	


