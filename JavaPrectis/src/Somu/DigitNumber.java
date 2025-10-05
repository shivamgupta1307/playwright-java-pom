package Somu;

public class DigitNumber {

	public static void main(String[] args) {
		int num=12345;
		int a=num%10;
		num=num/10;
		int b=num%10;
		num=num/10;
		int c=num%10;
		num=num/10;
		int d=num%10;
	    int e=num/10;
	    int rev=a*10000+b*1000+c*100+d*10+e*1;
	    System.out.println(rev);

	}

}
