package TestNGDataFrame;

import org.testng.annotations.*;

public class BeforeMethod_AfterMethod {

	@BeforeTest
	public void beforemehthod()
	{
		System.out.println("This is BeforeTest");
	}
	
	@Test
	public void TestAnnotation1()
	{
		System.out.println("This is TestAnnotation1");
	}
	@Test
	public void TestAnnotation2()
	{
		System.out.println("This is TestAnnotation2");
	}
	
	@AfterTest
	public void AfterTest()
	{
	System.out.println("This is AfterTest");	
	}
}
