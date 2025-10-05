package OOPScon;

public class Ploymor {
	
	static void calculate(double x)
	{
		System.out.println("Square value = " +(x*x));
	}
	
}
   class shiv extends Ploymor
   {
	   static void calculate(double x)
	   {
		   System.out.println("Square root = "+Math.sqrt(x));  
	   }
   }
   
   