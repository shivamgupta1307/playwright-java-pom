package NikkuJava;
import java.util.Scanner;
public class FactoriyalWhile {

	public static void main(String[] args) {
		int n,fac=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		n=sc.nextInt();
		while(n>0)
		{
			fac=fac*n;
			n--;
		}
        System.out.println("Factoriyal Number :-"+fac);
	}

}
