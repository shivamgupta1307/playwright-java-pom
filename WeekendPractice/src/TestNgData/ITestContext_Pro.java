package TestNgData;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class ITestContext_Pro {
	//https://javadoc.io/doc/org.testng/testng/6.11/org/testng/ITestContext.html
	
	@Test(priority=1)
	public void setUp(ITestContext context)
	{
		System.out.println("This is setup of new Loptop");
		context.setAttribute("Windows10", "Lenovo");
		
	}
	@Test(priority=2,dependsOnMethods="setUp")
	public void Logic(ITestContext context)
	{
		System.out.println("This is the logical functioning of our new Laptop");
		String OperatingSyatem=(String)context.getAttribute("Windows10");
		System.out.println("The setUp for the operating system for Lenovo Laptop is :"+OperatingSyatem);
		context.setAttribute("Complex", "DevOps+Agile");
	}
	@Test(priority=3,dependsOnMethods= {"setUp","Logic"})
	public void exit(ITestContext context)
	{
		System.out.println("This is exit of our new Laptop");
		String OperatingSystem=(String)context.getAttribute("Windows10");
		System.out.println("The setUp for the operating system for Lenovo Laptop is:"+OperatingSystem);
		
		String logicComplexity=(String)context.getAttribute("Complex");
		System.out.println("The logic complexity even at the exit point is :"+logicComplexity);
		
	}

}
