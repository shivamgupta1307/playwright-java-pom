package ConvertTo_XML_TestNG_Class;

import org.testng.annotations.Test;
@Test(groups="AllTestRun")
public class Groups_Method {

	@Test(groups = "smoke")
	public void testcase1() {
		System.out.println("This is testcse 1");
	}
	@Test(groups = { "smoke", "sanity" })
	public void testcase2() {
		System.out.println("This is testcse 2");
	}
   @Test(groups = { "smoke", "sanity", "regression" })
	public void testcase3() {
		System.out.println("This is testcse 3");
	}
	@Test(groups = "sanity")
	public void testcase4() {
		System.out.println("This is testcse 4");
	}
	@Test(groups = "regression")
	public void testcase5() {
		System.out.println("This is testcse 5");
	}

}
