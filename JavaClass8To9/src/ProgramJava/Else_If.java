package ProgramJava;

import java.util.Scanner;

public class Else_If {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Enter marks of five subjects");
		int m1=sc.nextInt();
		int m2=sc.nextInt();
		int m3=sc.nextInt();
		int m4=sc.nextInt();
		int m5=sc.nextInt();
		int tot=m1+m2+m3+m4+m5;
		float per=tot/5;
		System.out.println("Total marks="+tot);
        System.out.println("Per="+per);
        if(per>90)
        	System.out.println("Grate A");
        else if(per>80)
        	System.out.println("Grate B");
        else if(per>70)
        	System.out.println("Grate C");
        else if(per>60)
        	System.out.println("Grate D");
        else if(per>40)
        System.out.println("Grate E");
        else
        	System.out.println("Fail");
        	
	}

}
