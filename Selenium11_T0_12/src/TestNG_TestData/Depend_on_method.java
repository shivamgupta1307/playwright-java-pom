package TestNG_TestData;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Depend_on_method {
	
	@Test(priority=1)
	public void accessurl()
	{
	    System.out.println("This is user accessurl");	
	    
	    Assert.fail("This is fail method");
	}
	@Test(priority=2,dependsOnMethods="accessurl",alwaysRun=true)
	public void homepage()
	{
	   System.out.println("This is home page");	
	  
	}
	@Test(priority=3,dependsOnMethods={"accessurl","homepage"},alwaysRun=true)
	public void loginpage()
	{
		System.out.println("This is login page");
		
	}
	@Test(priority=4,dependsOnMethods={"accessurl","homepage","loginpage"},alwaysRun=true)
	public void logout()
	{
		System.out.println("user successful logout page");
	}
	

}
