package parallel_in_TestNG;

import org.testng.annotations.Test;

public class parallel_TestNG {
	
	@Test
	public void Testc1()
	{
		System.out.println("This is output testcase1:"+Thread.currentThread().getId());
	}
	
	@Test
	public void Testc2()
	{
		System.out.println("This is output testcase2:"+Thread.currentThread().getId());
	}

	@Test
	public void Testc3()
	{
		System.out.println("This is output testcase3:"+Thread.currentThread().getId());
	}
}
