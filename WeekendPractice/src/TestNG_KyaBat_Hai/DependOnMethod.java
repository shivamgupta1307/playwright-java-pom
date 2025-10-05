package TestNG_KyaBat_Hai;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependOnMethod {
	
	@Test(priority=1)
	public void url()
	{
		System.out.println("This is access URL");
		
		Assert.fail("this is fail");
	}
	@Test(priority=2,dependsOnMethods="url",alwaysRun=true)
	public void homepage()
	{
		System.out.println("This is HomePage");
		
	}
	@Test(priority=3,dependsOnMethods={"url","homepage"},alwaysRun=true)
	public void loginpage()
	{
		System.out.println("This is LoginPage");
	}
	@Test(priority=4,dependsOnMethods={"url","homepage","loginpage"},alwaysRun=true)
	public void logoutpage()
	{
		System.out.println("User successful logout page");
	}
	

}
