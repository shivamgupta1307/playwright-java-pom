package Bhawarkua_TestNG;

import org.testng.annotations.Test;
@Test(groups="CompletedClassLavalTest")
public class GroupsTestng {
	
	@Test(groups="smoke")
	public void testcase1()
	{
		System.out.println("This is testcase 1");
	}
	
	@Test(groups={"smoke","sanity"})
	public void testcase2()
	{
		System.out.println("This is testcase 2");
	}
	
	@Test(groups={"smoke","sanity","regression"})
	public void testcase3()
	{
		System.out.println("This is testcase 3");
	}
	
	@Test(groups="sanity")
	public void testcase4()
	{
		System.out.println("This is testcase 4");
	}
	
	@Test(groups="regression")
	public void testcase5()
	{
		System.out.println("This is testcase 5");
	}
	

}
