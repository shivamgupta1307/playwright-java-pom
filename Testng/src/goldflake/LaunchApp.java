package goldflake;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LaunchApp {
	
@BeforeTest
public void LaunchApplication() {
System.out.println("Launch Application Successfull");	
}
  @Test
  public void f() {
	  System.out.println("ANvigate homepage Successfull");	
  }
  @AfterTest
  public void CloseApplication() {
  System.out.println("Close Application Successfull");	
  }
}
