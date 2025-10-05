package Somu;
//Write aprogram to find max between two number.
import java.util.Scanner;

public class IfElse {

	public static void main(String[] args) {
		
		int a,b;
	   Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter First Number");
	a=sc.nextInt();
	System.out.println("Enter second Number");
	b=sc.nextInt();	
	if(a>b)
		System.out.println("Max Number="+a);
	else
		System.out.println("Max Number="+b);
	
	
	}

}
//program number:max.java
//After Compilation-max.class(byte code)