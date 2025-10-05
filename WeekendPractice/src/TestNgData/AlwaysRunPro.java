package TestNgData;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AlwaysRunPro {
	
	@Test(priority=1)
	public void Begin()
	{
		System.out.println("this is a initial test case");
		Assert.fail("This testcase fail");
	}
	@Test(priority=2, dependsOnMethods="Begin",alwaysRun=true)
	public void Ready()
	{
		System.out.println("This is the next test case");
	}
	@Test(priority=3,dependsOnMethods={"Begin","Ready"},alwaysRun=true)
	public void Steady()
	{
		System.out.println("This is the next sequence test case");
	}
	@Test(priority=4,dependsOnMethods={"Begin","Ready","Steady"},alwaysRun=true,enabled=false)
	public void Go()
	{
		System.out.println("This is the Go test case");
	}

}
