package TestNGFirstProject_Data;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.*;

public class FirstClass {
	
	@BeforeSuite
	public void beforesuite()
	{
		System.out.println("This is BeforeSuite ");
	}
	@BeforeTest
	public void beforetest()
	{
		System.out.println("This is BeforeTest");
	}
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("This is BeforeClass");
	}
	@BeforeMethod
	public void beforemethod()
	{
		System.out.println("This is BeforeMethod");
	}
	@Test
	public void testAnnotation()
	{
		System.out.println("This is MainHero testAnnotation");
	}
	
	
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("this is AfterMethod");
	}
	@AfterClass
	public void afterclass()
	{
		System.out.println("this is AfterClass");
	}
	@AfterTest
	public void aftertest()
	{
		System.out.println("this is AfterTest");
	}
	@AfterSuite
	public void aftersuite()
	{
		System.out.println("this is AfterSuite");
	}

}
