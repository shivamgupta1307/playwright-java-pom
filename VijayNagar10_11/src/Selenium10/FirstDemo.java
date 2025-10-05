package Selenium10;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FirstDemo {
	@BeforeSuite
	public void beforesuite()
	{
		System.out.println("this is BeforeSuite");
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
		System.out.println("this is BeforeMethod");
	}
	
	@Test
	public void TestHero()
	{
		System.out.println("this is TestHero");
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
	   System.out.println("this is AfterSuite");   
   }
	
	

}
