package NikkuJava;
import java.util.Scanner;
public class SumOfEvenWhile {

	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 int n,sum=0;
	 System.out.println("Enter Number :");
	 n=sc.nextInt();
	 while(n>0)
	 {
	 sum=sum+n%10;
	 n=n/10;
	 }
	 System.out.println("sum of digit :"+sum);
	}

}
/*
 245=>24=>2=0.2=0
 
 sum=0,9,11;=>2+4+5=11;
 sum=sum+n%10
      0+5
      =5
   --------------
   sum=sum+n%10
       =5+24%10
      =5+4
      =9
   ----------------------
   sum=sum+n%10
      =9+2%10
      =11   
 */