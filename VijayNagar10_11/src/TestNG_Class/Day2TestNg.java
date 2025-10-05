package TestNG_Class;

import org.testng.annotations.*;


public class Day2TestNg {

	

	@Test(priority=1)
	public void registeredpage() {
		System.out.println("user getting able to registeredpage");
	}

	@Test(priority=2)
	public void Loginpage() {
		System.out.println("User getting able to LoginPage");
	}
	
	@Test(priority=3,enabled=true)
	public void Testcase1()
	{
		System.out.println("This is testcase1");
	}

	@Test(priority=4)
	public void Testcase2()
	{
		System.out.println("This is testcase2");
	}
	@Test(priority=5,enabled=false)
	public void Testcase3()
	{
		System.out.println("This is testcase3");
	}
	@Test(priority=6)
	public void Testcase4()
	{
		System.out.println("This is testcase4");
	}
	@Test(priority=7)
	public void Testcase5()
	{
		System.out.println("This is testcase5");
	}
	

}
