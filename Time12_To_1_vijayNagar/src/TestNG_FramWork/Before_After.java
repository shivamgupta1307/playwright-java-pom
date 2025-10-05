package TestNG_FramWork;

import org.testng.annotations.*;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class Before_After {

	@BeforeTest
	public void beforeTest() {

		System.out.println("This is BeforeTest");
	}

	@Test(priority = 3)
	public void testClass1() {
		System.out.println("This is Test class 1");
	}

	@Test(priority = 1)
	public void testClass2() {
		System.out.println("This is Test class 2");
	}

	@Test(priority = 2)
	public void testClass3() {
		System.out.println("This is Test class 3");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("This is AfterTest");
	}

}
