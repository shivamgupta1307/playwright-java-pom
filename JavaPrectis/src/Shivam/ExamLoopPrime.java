package Shivam;
import java.util.Scanner;
public class ExamLoopPrime {

	public static void main(String[] args) {

	int i=1,n,t,max=0,min=656756;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter limit of loof");
	t=s.nextInt();
	do
	{
		System.out.println("Enter no");
		n=s.nextInt();
	
	if(n>max);
	max=n;
	if(n<min)
		min=n;
	i++;
	}
 while(i<=t);
	System.out.println("max"+max);
	
	System.out.println("min"+min);
	
	}
}


