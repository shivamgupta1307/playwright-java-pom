package OOPSJava;

public class ExceptionPro {

	public static void main(String[] args) {
		int a,b,c,d,e;
		a=10;
		b=5;
		c=5;
		try 
		{
		d=a/(b-c);
		System.out.println("Divition="+d);
		}
		catch(ArithmeticException x)
		{
		   System.out.println("Divide by zero error");	
		   
		}
		e=a/(b+c);
		System.out.println("Divition="+e);
	
	}

}
