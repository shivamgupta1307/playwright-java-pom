package NikkuJava;

import java.util.Scanner;

public class SwitchStatment {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a,b,ch;
		System.out.println("Enter First Number");
		a=sc.nextInt();
		System.out.println("Enter second Number");
		b=sc.nextInt();
		System.out.println("Enter Your Choice 1->Add 2->Subtract 3->Multiply 4->Divide Enter Your Choice: ");
		ch=sc.nextInt();
		switch(ch)
		{
		case 1:
			System.out.println("Addition="+(a+b));
			break;
		case 2:
			System.out.println("Subtract="+(a-b));
			break;
		case 3:
			System.out.println("Multiply="+(a*b));
			break;
		case 4:
			System.out.println("Divide="+(a/b));
		break;	
		default:
				System.out.println("Invalid Choice");
		}

	}

}
