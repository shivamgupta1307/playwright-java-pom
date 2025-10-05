package NikkuJava;
import java.util.Scanner;
public class PrimeNumberWhile {

	public static void main(String[] args) {
	int n,count=0,i=1;
	Scanner Dc=new Scanner(System.in);
	System.out.println("Enter number to check:");
	n=Dc.nextInt();
	while(i<=n)
	{
		if(n%i==0)
			count=count+1;
		i++;
		
	}
	if(count==2)
		System.out.println("prime Number");
	else
		System.out.println("Not Prime");
	
	
	
	}
}
