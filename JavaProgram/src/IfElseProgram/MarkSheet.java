package IfElseProgram;
import java.util.Scanner;
public class MarkSheet {

	public static void main(String[] args) {
		Scanner input =new Scanner(System.in);
		System.out.println("Enter Five Subject Marks");
		int m1=input.nextInt();
		int m2=input.nextInt();
		int m3=input.nextInt();
		int m4=input.nextInt();
		int m5=input.nextInt();
		int tol=m1+m2+m3+m4+m5;
		float per=tol/5;
		System.out.println("Total :"+tol);
		System.out.println("Percentage :"+per);
		if(per>=90)
			System.out.println("Grade A");	
		else if(per>=80)
			System.out.println("Grade B");
		else if(per>=70)
			System.out.println("Grade C");
		else if(per>=60)
			System.out.println("Grade D");
		else if(per>=50)
			System.out.println("Grade E");
		else if(per>=40)
			System.out.println("Grade D");
		else
			System.out.println("Grade F");	

	}

}
