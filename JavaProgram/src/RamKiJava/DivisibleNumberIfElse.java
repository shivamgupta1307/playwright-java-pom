package RamKiJava;
import java.util.Scanner;
public class DivisibleNumberIfElse {

	public static void main(String[] args) {
		int num;
		Scanner Ac=new Scanner(System.in);
		System.out.println("Enter the Number:");
		num=Ac.nextInt();
		if(num%5==0 && num%11==0)
			System.out.println("The Number is Divisible by 5 and 11");
		else 
         System.out.println("The Number is not Divisible by 5 and 11");
	}

}
