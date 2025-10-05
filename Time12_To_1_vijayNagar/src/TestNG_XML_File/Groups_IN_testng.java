package TestNG_XML_File;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

@Test(groups = "ComplitedGroups")
public class Groups_IN_testng {

	public WebDriver driver;
	
	
	@Test(groups = "smoke")
	public void groupTesting1() {
		System.out.println("This is test case 1");

	}

	@Test(groups = { "smoke", "sanity" })
	public void groupTesting2() {

		System.out.println("This is test case 2");
	}

	@Test(groups = { "smoke", "sanity", "regression" })
	public void groupTesting3() {

		System.out.println("This is test case 3");

	}

	@Test(groups = "sanity")
	public void groupTesting4() {

		System.out.println("This is test case 4");

	}

	@Test(groups = "windows.regression")
	public void groupTesting5() {

		System.out.println("This is test case 5");

	}

}
