package TestNgData;

import org.testng.annotations.Test;
//Priority and Enabled in TestNG , enabled=false
public class TestNG_Priority_enable {
	
	@Test(priority=1)
	public void Registeruser ()
	{
		System.out.println("User Registration");
	}
	
	@Test(priority=2)
	public void ValidLoginCredentials()
	{
		System.out.println("Valid login card");
	}
	
	@Test(priority=3)
	public void HomePage()
	{
		System.out.println("Home Page Visibility");
	}
	@Test(priority=4)
	public void AddBeneficiary ()
	{
		System.out.println("Adding a Beneficiary");
	}
	@Test(priority=5)
	public void ValidatingBeneficiary ()
	{
		System.out.println("Beneficiary Validating");	
	}
	@Test(priority=6)
	public void Logout ()
	{
		System.out.println("User LogOut ");
	}
	
	
	
	

}
