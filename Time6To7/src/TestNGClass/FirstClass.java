package TestNGClass;

import org.testng.annotations.*;

public class FirstClass {
	
	@BeforeClass
	public void REGISTERHERE()
	{
		System.out.println(" User is REGISTER HERE page");
	}
	
	@Test
	public void LoginPage()
	{
		System.out.println("User is LoginPage");
	}
	
	@Test
	public void DashboardPage()
	{
		System.out.println(" This is DashboardPage");
	}
	
	@AfterClass
	public void Logoutpage()
	{
	System.out.println("User is Logout Page");	
	}
	
}
  
