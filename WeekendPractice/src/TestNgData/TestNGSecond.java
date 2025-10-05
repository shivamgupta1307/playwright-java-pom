package TestNgData;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGSecond
{
	//@BeforeMethod<==>@Test<==>@AfterMethod==>This is a combination
	
	@BeforeMethod
	public void beforemethod()
	{
		System.out.println("user is getting registered");
	}
	
	@Test
	public void login()
	{
		System.out.println("user is able to login");
	}
	@Test
	public void usermoneycontrol()
	{
		System.out.println("user is able to transfer funds to another account");
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("user is able to logout");	
	}
	
}


