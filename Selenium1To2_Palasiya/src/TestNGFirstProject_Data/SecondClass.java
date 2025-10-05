package TestNGFirstProject_Data;

import org.testng.annotations.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class SecondClass {
  
  @BeforeClass
  public void beforeMethod() {
	  System.out.println("This is Beforeclass ");
  }
  
  
  @Test(priority=1,enabled=true)
  public void url() {
	System.out.println("This is url testcase");  
	  
  }
  @Test(priority=2)
  public void accessPage() {
	  
	 System.out.println("This is AccessPage for Appliction"); 
  }
  @Test(priority=3,enabled=false)
  public void registerHare() {
	  System.out.println("This is RegisterHare page");
	  
  }
   @AfterClass
  public void afterMethod() {
	  System.out.println("Afterclass");
  }

}
