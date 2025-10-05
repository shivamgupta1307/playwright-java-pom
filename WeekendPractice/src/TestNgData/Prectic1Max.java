package TestNgData;

import org.testng.annotations.Test;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;

public class Prectic1Max {
	
	@Test(priority=1)
	public void openside()
	{
		System.out.println("This test case first openside");
	}
	
	@Test(priority=2,dependsOnGroups="openside",alwaysRun=true)
	public void Registerpage()
	{
		System.out.println("This test case Registerpage");
	}
	@Test(priority=3,dependsOnGroups={"openside","Registerpage"},alwaysRun=true)
	public void LoginPage()
	{
		System.out.println("This test case LogOutpage");
	}
    
    	
    
  
}
