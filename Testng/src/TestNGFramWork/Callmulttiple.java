package TestNGFramWork;

import org.testng.annotations.Test;

public class Callmulttiple {
	
	@Test(priority=1,dataProviderClass=ProMultti.class,dataProvider="getData")
	public void lauchUrl(String username,int emp_id,String email,int emp_no)
	{
		
	}
	@Test(priority=2,dataProviderClass=ProMultti.class,dataProvider="getData")
	public void lauchUrl1(String username,int emp_id,String email,int emp_no)
	{
		
	}
	
	@Test(priority=3,dataProviderClass=ProMultti.class,dataProvider="getData")
	public void lauchUrl2(String username,int emp_id,String email,int emp_no)
	{
		
	}
	@Test(priority=4,dataProviderClass=ProMultti.class,dataProvider="getData")
	public void lauchUrl3(String username,int emp_id,String email,int emp_no)
	{
		
	}
	
}
