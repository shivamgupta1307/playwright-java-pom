package IfElseProgram;
import java.util.Scanner;
public class ElseIfPro {

	public static void main(String[] args) {
	Scanner Sc=new Scanner (System.in);
	System.out.println("Enter the Five Subject marks");
	int m1=Sc.nextInt();
	int m2=Sc.nextInt();
	int m3=Sc.nextInt();
	int m4=Sc.nextInt();
	int m5=Sc.nextInt();
	int Tol=m1+m2+m3+m4+m5;
   float	per=Tol/5;
   System.out.println("Total :"+Tol);
   System.out.println("Percentage:"+per);
   if(per>=90)
	   System.out.println("Grade A+");
   else if(per>=80)
	   System.out.println("Grade A");
   else if(per>=70)
	   System.out.println("Grade B");
   else if(per>=60)
	   System.out.println("Grade C");
   else if(per>=40)
	   System.out.println("Grade D");
   else
	   System.out.println("Grade F");
	}

}
