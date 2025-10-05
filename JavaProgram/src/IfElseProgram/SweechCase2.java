package IfElseProgram;
import java.util.Scanner;
public class SweechCase2 {

	public static void main(String[] args) {
	int a,b,ch;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter First number :");
	a=sc.nextInt();
	System.out.println("Enter second Number :");
	b=sc.nextInt();
	System.out.println("Enter your Choice 1=Addition 2=Subtrection 3=Multtiply 4=Devision");
	ch=sc.nextInt();
	switch(ch)
	{
	case 1:
		System.out.println("Addition :"+(a+b));
		break;
	case 2:
		System.out.println("Subtrection :"+(a-b));
		break;
	case 3:
		System.out.println("Multtiply :"+(a*b));
		break;
	case 4:
		System.out.println("Devision :"+(a/b));
		break;
		default :
		
		System.out.println("Enter choice no.");
		break;
	
	}
	}

}
