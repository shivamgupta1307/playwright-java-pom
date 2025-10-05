package TestNG_FramWork;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_Class {
	
	
	@Test
	public void hardAssert()
	{
		String A="java";
		String B="java";
		
		Assert.assertEquals(A, B);
	
		boolean a=2<3;
		boolean b=2>3;
		Assert.assertEquals(a,b,"2 can not greater then 3");
	}	
		
	}
	
	


