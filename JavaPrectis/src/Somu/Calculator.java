package Somu;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		int a,b,ch;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first Number");
		a=sc.nextInt();
		System.out.println("Enter Second Number:");
		b=sc.nextInt();
	    System.out.println("Enter your Choice 1->Add 2->Subtract 3->Multiply 4->Divide \nEnter Your Choice:");
	    ch=sc.nextInt();
	    if(ch==1)
	    	System.out.println("Addition="+(a+b));
	    else if(ch==2)
	    	System.out.println("Subtraction="+(a-b));
	    else if(ch==3)
	    	System.out.println("Multiplication="+(a*b));
	    else if(ch==4)
	    	System.out.println("Division="+(a/b));
	    else
	    	System.out.println("Invalid Choice");
	    
		
	}

}
