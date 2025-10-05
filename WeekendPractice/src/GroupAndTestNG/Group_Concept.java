package GroupAndTestNG;

import org.testng.annotations.Test;

@Test(groups="CompletedClassLavalTest")
public class Group_Concept {
	
	@Test(groups= {"Smoke"})
	public void TC1()
	{
		System.out.println("This is T1 Logic");
		
	}
	@Test(groups= {"Smoke","Sanity"})
	public void TC2()
	{
		System.out.println("This is T2 Logic");
		
	}
	@Test(groups= {"Smoke","Sanity","regression"})
	public void TC3()
	{
		System.out.println("This is T3 Logic");
		
	}
	@Test(groups= {"windows.Sanity"})
	public void TC4()
	{
		System.out.println("This is T4 Logic");
		
	}
	@Test(groups= {"linux.regression"})
	public void TC5()
	{
		System.out.println("This is T5 Logic");
		
	}

}
