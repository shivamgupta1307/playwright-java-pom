package TestNGFramWork;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.*;
public class FirstDemo {
	
	
	@BeforeSuite
	public void beforesuite()
	{
		System.out.println("BeforeSuite");
	}
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("BeforeTest");
	}
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("BeforeClass");
	}
	@BeforeMethod
	public void beforemethod()
	{
		System.out.println("BeforeMethod");
	}
	@Test
	public void TestHero()
	{
		System.out.println("TestcasePass");
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("AfterMethod");
	}
	@AfterClass
	public void afrerclass()
	{
		System.out.println("AfterClass");
	}
	@AfterTest
	public void aftertest()
	{
		System.out.println("AfterTest");
	}
     @AfterSuite
     public void aftersuite()
     {
    	 System.out.println("AfterSuite");
     }
}
