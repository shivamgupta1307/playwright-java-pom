package NikkuJava;
import java.util.Scanner;
public class AgeDifferentIfElse {

	public static void main(String[] args) {
		int age;
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter 1st Number");
		age=Sc.nextInt();
		if(age<17)
			System.out.println("Child Age");
		else if((age>=17)&&(age<55))
			System.out.println("adult Age");
		else
			System.out.println("senior citizen Age");
		
		
		
	}

}
