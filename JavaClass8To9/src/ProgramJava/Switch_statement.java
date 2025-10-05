package ProgramJava;

import java.util.Scanner;

public class Switch_statement {
    
	public static void main(String[] args) {
		
    Scanner sc=new Scanner(System.in);
    
    System.out.println("Enter the number first number=");
       int a=sc.nextInt();
       System.out.println("Enter the second Number=");
       int b=sc.nextInt();
       System.out.println("Enter yor choice (1.Addition, 2.Subtraction 3.Multiply,4.Divition)");
       int ch=sc.nextInt();
       
       switch(ch) {
       case 1:
    	   System.out.println("Addition= "+(a+b));
    	   break;
       case 2:
    	   System.out.println("Subtraction= "+(a-b));
    	   break;
       case 3:
    	   System.out.println("Multiply="+(a*b));
    	   break;
       case 4:
    	   System.out.println("Divition="+(a/b));
       default:
    	   System.out.println("invalid choise");
    	   break;
       
       }
       
    
	}

}
