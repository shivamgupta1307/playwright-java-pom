package OOPScon;

public class Bank {
  private int balance=1200000;
  private void checkBalance() 
  {
	  System.out.println("Balance="+balance);
  }
  public void login(int pincode)
  {
	if(pincode==6660)
	{
		this.checkBalance();
	}
	else {
		System.out.println("invalid code");
	}
  }
  public static void main(String args[])
  {
	  Bank obj=new Bank();
	  obj.login(6665);
  }
	
	
}
