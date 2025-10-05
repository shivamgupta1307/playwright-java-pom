package TestNG_FramWork;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {

	@Test
	public void openPage() {
		System.out.println("This is work find openpage");

		Assert.fail("Fail");
	}

	@Test(dependsOnMethods = "openPage", alwaysRun = true)
	public void openloginpage() {
		System.out.println("This is open Loginpage");

	}

	@Test(dependsOnMethods = { "openPage", "openloginpage" }, alwaysRun = true)
	public void logoutpage() {
		System.out.println("working find logoutpage");

	}

}
