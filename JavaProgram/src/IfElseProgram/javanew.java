package IfElseProgram;
import java.util.Scanner;
public class javanew {

	public static void main(String[] args) {

		   Scanner sc=new Scanner(System.in);
		   System.out.println("Enter the Cost Price:");
		    int cp=sc.nextInt();
		   System.out.println("Enter the Selling Price :");
		    int sp=sc.nextInt();
		   int p,l;
		  
		 if(sp>cp)
		   {
		       p=(sp-cp);
		   System.out.print("Profit :"+p);
		   }
		   else if(sp<cp)
		     { 
		     l=(cp-sp);
		   System.out.println("loss : "+l);
		    }    
		   else
		  {
		   System.out.println("No profit or No lose");
		   }

	}

}
