package ProgramJava;

import java.util.Scanner;

public class Logic {

	public static void main(String[] shiv) {
		
	Scanner sc=new Scanner (System.in);
	  System.out.println("Enter the electicity bill");	
	  int unit=sc.nextInt();
	  float amt,surcharge,bill_amt;
	  if(unit<=50)
	  {
		  amt=unit*0.50f;
		  
	  }
	  else if(unit<=150)
	  {
		  amt=unit*0.75f;
	  }
	  else if(unit<=255)
	  {
		  amt=unit*1.20f;
	  }
	  else
	  {
		  amt=unit*1.50f;
	  }
	  surcharge=amt*0.20f;
	  bill_amt=amt+surcharge;
	  System.out.println(bill_amt);
	  
		  
          
	}

}
