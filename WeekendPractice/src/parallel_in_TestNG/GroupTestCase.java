package parallel_in_TestNG;

import org.testng.annotations.Test;

public class GroupTestCase {
	
	
	@Test(groups="smok")
	public void tc1()
	{
		System.out.println("This test case 1 logic");
	}

	@Test(groups={"smok","sanity"})
	public void tc2()
	{
		System.out.println("This test case 2 logic");
	}
	@Test(groups={"smok","sanity","regression"})
	public void tc3()
	{
		System.out.println("This test case 3 logic");
	}
	@Test(groups="sanity")
	public void tc4()
	{
		System.out.println("This test case 4 logic");
	}
	@Test(groups="regression")
	public void tc5()
	{
		System.out.println("This test case 5 logic");
	}
}
