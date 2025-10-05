package IfElseProgram;
import java.util.Scanner;
public class ProfitLoseIfElse {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);	
	System.out.println("Enter the cost Price");
	int cp=sc.nextInt();
	System.out.println("Enter the Selling Price");
	int sp=sc.nextInt();
	int p,l;
	if(sp>cp)
	{
		p=sp-cp;
	System.out.println("Profit :"+p);
	}
	else if(sp<cp)
	{
		l=cp-sp;
		System.out.println("Lose:"+l);
	}
	else 
		System.out.println("No Profit No Lose");
	}

}
