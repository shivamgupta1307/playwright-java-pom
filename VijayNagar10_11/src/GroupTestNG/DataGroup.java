package GroupTestNG;

import org.testng.annotations.Test;
@Test(groups="TestNGData")
public class DataGroup {

	@Test(groups = "smock")
	public void Testcase1() {
		System.out.println("this testNG case1 ");
	}

	@Test(groups = { "smock", "sanity" })
	public void Testcase2() {
		System.out.println("this testNG case2 ");
	}

	@Test(groups = { "smock", "sanity", "regression" })
	public void Testcase3() {
		System.out.println("this testNG case3 ");
	}

	@Test(groups = "sanity")
	public void Testcase4() {
		System.out.println("this testNG case4 ");
	}

	@Test(groups = "window.regression")
	public void Testcase5() {
		System.out.println("this testNG case5 ");
	}

}
