package TestNgData;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AAertionsPro {
	
	//Aaertions=checkpoints
	
	@Test
	public void Critical()
	{
		String ExpectedOutput="We are learing in english";
		String ActualOutput="We are learing in english and hindi";
		Assert.assertEquals(ActualOutput, ExpectedOutput);
	}
	@Test
	public void High()
	{
		boolean b1=1<2;
		boolean b2=2>3;
		Assert.assertTrue(b1!=b2, "2 can never be greater than 3");
		
	}
	@Test
	public void Low()
	{Assert.fail("fail this case");
		
	}

}
