package TestNG_TestData;

import org.testng.annotations.*;

public class TestNG1 {
	@BeforeSuite
	public void beforesuite() {
		System.out.println("This is BeforeSuite");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("This is BeforeClass");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("This is BeforeTest");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("This is BeforeMethod");
	}

	@Test
	public void testHero() {
		System.out.println("This is main hero @Test");
	}

	@AfterMethod
	public void aftermethod() {

		System.out.println("This is AfterMethod");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("This is AfterClass");
	}

	@AfterTest
	public void aftertest() {

		System.out.println("This is AfterTest");
	}

	@AfterSuite
	public void aftersuite() {

		System.out.println("This is AfterSuite");
	}

}
