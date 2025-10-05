package NikkuJava;
import java.util.Scanner;
public class SumOfDigitGivenNumber {

	public static void main(String[] args) {
		int n,sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		n=sc.nextInt();
		while(n>0)
		{
			sum=sum+n%10;
			n=n/10;
		}
		System.out.println("Sum Of Digits= "+sum);
		

	}

}
//------------------------------------------
/*245                sum=0;5;9
  sum=sum+n%10
  ---------------
  =  0+5
    =5
    sum=sum+n%10
    =5+4
    =9
    sum=sum+n%10
    =9+2
    =11
    2+4+5=11
  */








