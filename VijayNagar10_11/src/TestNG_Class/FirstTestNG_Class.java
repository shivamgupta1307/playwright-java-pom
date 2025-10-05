package TestNG_Class;

import org.testng.annotations.*;

public class FirstTestNG_Class {
	
	@BeforeSuite
	public void  beforesuit()
	{
		System.out.println("This is BeforeSuite ");
	}
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("This is Beforeclass");	
	}
	@BeforeTest
	public void beforetest()
	{
		System.out.println("This is BeforeTest");
	}
	@BeforeMethod
	public void beforemethod()
	{
		System.out.println("This is BeforeMethod");
	}
	@Test
	public void maintestHero()
	{
		System.out.println("This is main hero in testng");
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("This is Aftermethod");
	}
	
	@AfterTest
	public void afterTest()
	{
		System.out.println("This is AfterTest");
	}
	@AfterClass
	public void afterClass()
	{
		System.out.println("This is Afterclass");
	}
	@AfterSuite
	public void aftersuite()
	{
		System.out.println("This is Aftersuite");
	}
	
	

}
