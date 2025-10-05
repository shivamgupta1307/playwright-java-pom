package Shivam;

import java.util.Scanner;

public class ExamLoop {

	public static void main(String[] args) 
	{
	int i=1,c=0,n;
	 

	Scanner s=new Scanner(System.in);
	System.out.println("Enter number");
	 n=s.nextInt();
	 do
	 {
		 if(n%i==0)
			 c++;
		 i++;
	 }
	 while(i<=n);
	 if(c==2)
	 {
		 System.out.println("Prime Number");
	 }
	 else {
		 System.out.println("Not Prime number");
	 }
	
	}


	}


