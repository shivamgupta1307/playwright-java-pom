package NormalJava;

import org.testng.annotations.Test;

public class TestBahutTestcase {
	
	
	@Test(priority =1,enabled=false)
	public void test1()
	{
		System.out.println("This is testcase 1st");
	}
	@Test(priority =2)
	public void test2()
	{
		System.out.println("This is testcase 2nd");
	}
	@Test(priority =3)
	public void test3()
	{
		System.out.println("This is testcase 3rd");
	}
	@Test(priority =4)
	public void test4()
	{
		System.out.println("This is testcase 4th");
	}

}
