package TestNGClass;

import org.testng.annotations.*;

public class MulltipaleTest {
	
	@Test(priority=1)
	public void LoginApplication ()
	{
		System.out.println("Opent this Application");
	}
	@Test(priority=2,enabled=false)
	public void  REGISTERHEREpage()
	{
		System.out.println("Opent this REGISTER Page"); 	
	}
	@Test(priority=3)
	public void LoginPage()
	{
		System.out.println(" this is LoginPage");
	}
	@Test(priority=4,enabled=true)
	public void DashboardPage()
	{
		System.out.println(" this  is DashboardPage");
	}
	@Test(priority=5)
	public void LogOutPage()
	{
		System.out.println(" LogOut");
	}

	@Test(priority=6)
	public void withData()
	{
		System.out.println(" this is LoginPage");
	}
	

}
