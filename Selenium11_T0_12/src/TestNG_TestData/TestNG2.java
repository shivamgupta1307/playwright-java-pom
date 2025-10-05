package TestNG_TestData;

import org.testng.annotations.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class TestNG2 {
   @Test(priority=1,enabled=true)
	public void accessurl() {

		System.out.println(" this is accessurl ");
	}
    @Test(priority=2,enabled=false)
	public void homepage() {

		System.out.println(" this is homepage ");
	}
	@Test (priority=3)
	public void loginpage() {

		System.out.println(" this is  loginpage ");
	}
	@Test(priority=4,enabled=false)
	public void dashboardpage() {

		System.out.println(" this is dashboardpage");
	}
	
	@Test(priority=5)
	public void addroompage() {

		System.out.println(" this is addroompage ");
	}
	

	
}
