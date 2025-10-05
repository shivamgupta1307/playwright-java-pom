package TestNG_Grouping;

import org.testng.annotations.Test;

@Test(groups="CompTest")
public class Testing_In_Groups {
	
	@Test(groups="smok")
	public void tc1()
	{
		System.out.println("This is a tc1");
	}
	
	@Test(groups={"smok","sanity"})
	public void tc2()
	{
		System.out.println("This is a tc2");
	}
	@Test(groups={"smok","sanity","regression"})
	public void tc3()
	{
		System.out.println("This is a tc3");
	}
	@Test(groups="sanity")
	public void tc4()
	{
		System.out.println("This is a tc4");
	}
	@Test(groups="regression")
	public void tc5()
	{
		System.out.println("This is a tc5");
	}

}
