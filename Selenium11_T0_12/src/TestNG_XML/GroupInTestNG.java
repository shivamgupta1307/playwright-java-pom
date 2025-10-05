package TestNG_XML;

import org.testng.annotations.Test;

@Test(groups="Testdata")
public class GroupInTestNG {
	
	@Test(groups="smoke")
	public void testcase1()
	{
		System.out.println("This is a testcase 1");
	}
	
	@Test(groups={"smoke","sanity"})
	public void testcase2()
	{
		System.out.println("This is a testcase 2");	
	}
	@Test(groups={"smoke","sanity","regrassion"})
	public void testcase3()
	{
		System.out.println("This is a testcase 3");	
	}
	@Test(groups="sanity")
	public void testcase4()
	{
		System.out.println("This is a testcase 4");	
	}

	@Test(groups = "window.regrassion")
	public void testcase5()
	{
		System.out.println("This is a testcase 5");	
	}
	

}
