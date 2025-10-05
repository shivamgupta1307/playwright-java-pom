package IfElseProgram;
import java .util.Scanner;
public class LeadarIfElse {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st Number :-");
		int unit=sc.nextInt();
   
	   float amt,subchrge,billamt;
	   
	   if(unit<=50)
	   {
		   amt=unit*0.50f;
	   }
	   else if(unit<=150)
	   {
		   amt=unit*0.75f;
	   }
	   else if(unit<=250)
	   {
		   amt=unit*1.20f;
	   }
	   else
		   amt=unit*2.50f;
	subchrge=amt*0.2f;
	billamt=amt+subchrge;
	System.out.println("Total Bill="+billamt);
	
	}

}
