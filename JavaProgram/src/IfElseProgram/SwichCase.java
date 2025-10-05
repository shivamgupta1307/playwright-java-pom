package IfElseProgram;
import java.util.Scanner;
public class SwichCase {

	public static void main(String[] args) {
	
int a,b,ch;
   Scanner Sc=new Scanner(System.in);
     System.out.println("Enter 1st Number :");
     a=Sc.nextInt();
     System.out.println("Enter 2st Number :");
     b=Sc.nextInt();
     System.out.println("Enter Your Choice 1=Adition 2=Subtrection 3=Multipiy 4=Divition :");
     ch=Sc.nextInt();
     switch(ch)
     {
     case 1:
    	 System.out.println("Adition="+(a+b));
    	 break;
     case 2:
    	 System.out.println("Subtraction="+(a-b));
    	 break;
     case 3:
    	 System.out.println("Multiply="+(a*b));
        break;
     case 4:
    	 System.out.println("divition="+(a/b));
    	 break;
    	 default :
    		 System.out.println("invalid choice");
    	 
     }
	}

}
