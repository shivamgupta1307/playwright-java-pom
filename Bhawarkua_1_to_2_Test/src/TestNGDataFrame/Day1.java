package TestNGDataFrame;

import org.testng.annotations.*;
import org.testng.annotations.BeforeSuite;

public class Day1 {
	
	@BeforeSuite
	public void beforesuite()
	{
	System.out.println("This is BeforeSuite");	
	}

	@BeforeClass
	public void beforeclass()
	{
	System.out.println("this is BeforeClass");	
	}
	@BeforeTest
	public void beforetest()
	{
	System.out.println("this is BeforeTest");	
	}
	@BeforeMethod
	public void beforemethod()
	{
	System.out.println("This is BeforeMethod");	
	}
	
	@Test
	public void TestAnnotation()
	{
		System.out.println("This is mainHero TestAnnotation ");
	}
	@AfterMethod
	public void aftermethod()
	{
	System.out.println("this is AfterMethod");	
	}
	@AfterTest
	public void aftertest()
	{
	System.out.println("this is AfterTest");	
	}
	@AfterClass
	public void afterclass()
	{
	System.out.println("this is AfterClass ");	
	}
	@AfterSuite
	public void aftersuite()
	{
	System.out.println("This is Aftersuite");	
	}
}
