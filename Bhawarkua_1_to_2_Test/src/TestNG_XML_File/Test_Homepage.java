package TestNG_XML_File;

import org.testng.annotations.Test;

public class Test_Homepage {
	@Test(threadPoolSize=3,invocationCount=3)
	public void homepage()
	{
	System.out.println("home page working fine"+Thread.currentThread().getId());	
	}
	
	@Test
	public void validHomepage()
	{
	System.out.println("valid homepage"+Thread.currentThread().getId());	
	}
	
	@Test
	public void validHomepage1()
	{
	System.out.println("valid homepage1"+Thread.currentThread().getId());	
	}

}
