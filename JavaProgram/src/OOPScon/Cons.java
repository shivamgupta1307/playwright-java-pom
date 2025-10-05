package OOPScon;

public class Cons {

	
	
		private int balance=120000;
		
		private void checkbalance()
		{
			System.out.println("Balance is "+balance);
		}
		public void login(int pincode)
		{
		  if(pincode==5566)
		  {
			  this.checkbalance();
		  }
		  else
			  System.out.println("invalid password");
	
		
		}
	public static void main(String args[])
	{
		Cons obj=new Cons();
				obj.login(5565);
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
