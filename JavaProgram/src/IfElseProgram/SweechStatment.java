package IfElseProgram;
import java.util.Scanner;
public class SweechStatment {

	public static void main(String[] args) {
		int a,b,ch;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number :");
		a=sc.nextInt();
		System.out.println("Enter 2nd number :");
		b=sc.nextInt();
		System.out.println("Enter Your Choice 1->Addition 2->Subtraction 3->Multiply 4->Divide");
		ch=sc.nextInt();
		switch(ch)
		{
		case 1:
			System.out.println("Addition ="+(a+b));
			break;
		case 2:
			System.out.println("Subtraction="+(a-b));
			break;
		case 3:
			System.out.println("Multiply="+(a*b));
		   break;
		case 4:
			System.out.println("Divide="+(a/b));
			break;
			
			default:
				System.out.println("Invelid Choice");		
	}
	}

}
