package ProgramJava;
import java.util.Scanner;
public class TrianglePro {

	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter three side triangle ");
		
		int side1=sc.nextInt();
		int side2=sc.nextInt();
		int side3=sc.nextInt();
		
		if((side1+side2)>side3)
			if((side2+side3)>side1)
				if((side1+side3)>side2)
					System.out.println("This is valid triangle ");
				else
					System.out.println("This is invalid triangle ");
			else
				System.out.println("This is invalid triangle ");
		else
			System.out.println("This is invalid triangle ");

	}

}
