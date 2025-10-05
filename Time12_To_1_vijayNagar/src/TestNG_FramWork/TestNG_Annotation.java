package TestNG_FramWork;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG_Annotation {

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("This is BeforeSuite ");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("This is BeforeTest");

	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("This is BeforeClass");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("This is BeforeMethod");
	}

	@Test
	public void mainHeroTest_Annotation() {
		System.out.println("This is MainHero_Test_Annotation");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("This is AfterMethod");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("This is AfterClass");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("This is AfterTest");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("This is AfterSuite");
		
	}

}
