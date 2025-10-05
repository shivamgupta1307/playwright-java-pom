package Chaimasala;
import java.util.Scanner;
public class SwitchStatment {

	public static void main(String[] args) {
		int a,b,ch;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Number:-");
		a=sc.nextInt();
		System.out.println("Enter second Number:-");
		b=sc.nextInt();
		System.out.println("Enter your choice 1-Addition, 2-Subtraction, 3-multiplay, 4-Divide");
		ch=sc.nextInt();
		switch(ch)
		{
		case 1:
			System.out.println("Addition="+(a+b));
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
			default :
				System.out.println("Invalid Choice");
				break;
			
			
			
			
		}

	}

}
