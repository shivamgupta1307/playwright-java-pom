package ProgramJava;
import java.util.Scanner;
public class DemoClass {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
	   System.out.println("Enter the any charater ");
        
     char ch=sc.next().charAt(0);
     
     if(ch>='a'&&ch<='z')
	     
     {
    	 System.out.println("this is a lowercase ");
     }
     else 
     {
    	 System.out.println("this is a upercase");
     }
	}

}
