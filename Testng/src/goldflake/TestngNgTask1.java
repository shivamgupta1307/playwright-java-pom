package goldflake;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestngNgTask1 {
	
	
	@BeforeMethod
	public void BeforeMethod() 
	{
	System.out.println(" Before method...");	
	}
  @Test
  public void test1() {
	  System.out.println("This is testcase1");
	  
  }
  @AfterMethod
	public void afterMethod() 
	{
	System.out.println(" after method...\n");	
	}
  
  @Test
  public void test2() {
	  System.out.println("This is testcase2");
}
 
  }
