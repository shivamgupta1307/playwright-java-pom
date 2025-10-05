package StringJava;
import java.util.Scanner;
public class Demo {

	public static void main(String[] args) {
		
		String name=new String();
		String Address=new String();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name");
		name=sc.nextLine();
		System.out.println("Enter your Address");
		Address=sc.nextLine();
		
		System.out.println("Name is "+name +"\n Address is "+Address);
		
		

	}

}
