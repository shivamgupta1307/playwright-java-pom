package TestNgData;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FirstTestClass {
  @BeforeSuite
  public void beforesuite()
  {
	System.out.println("BeforeSuite");  
  }
  @BeforeClass
 public void beforeclass()
 {
	  System.out.println("BeforeClass");  
 }
  @BeforeTest
  public void beforemethod()
  {
	  System.out.println("BeforeTest");  
  }
	@BeforeMethod
	public void beforetest()
	{
		System.out.println("BeforeMethod");
	}
	@Test
	public void testscript()
	{
		System.out.println(" testscript");
	}
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("AfterMethod");
	}
	@AfterTest
	public void aftertest()
	{
		System.out.println("AfterTest");
	}
	@AfterClass
	public void afterclass()
	{
		System.out.println("AfterClass");
	}
	@AfterSuite
	public void aftersuite()
	{
		System.out.println("AfterSuite");	
	}
	
}
