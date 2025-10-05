package TestNG_JavaTest;

import org.testng.annotations.*;

public class DemoData {
	
	@BeforeTest
	public void BeforeMethod()
	{
	System.out.println("user getting registered");	
	}
	
	@Test
	public void userlogin()
	{
		System.out.println("User is able to loginpage");
		
	}
	
	@Test
	public void usertransfermoney()
	{
		System.out.println("Transfer money other account");
	}
	
	@AfterMethod
	public void logout()
	{
		System.out.println("user is able to log out");
	}

}
