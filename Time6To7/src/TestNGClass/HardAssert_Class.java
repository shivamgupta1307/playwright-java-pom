package TestNGClass;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert_Class {
	
	@Test
	public void TestCaseA(){
	
		String Expectetion="java";
		String ActualOutPut="Python";
		Assert.assertEquals(ActualOutPut,Expectetion);
		
	
		 boolean b1=1<2;
		 
		 boolean b2=2>3;
		 Assert.assertTrue(b2!=b1,"2 is not greater tean 3");
	//Assert.fail();
		 
		 
	 }
	
}
