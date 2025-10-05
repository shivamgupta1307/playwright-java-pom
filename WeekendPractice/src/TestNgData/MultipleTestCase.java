package TestNgData;

import org.testng.annotations.Test;

public class MultipleTestCase {

	@Test(priority=1,dataProviderClass=DataProvider1.class,dataProvider="getData")
	public void lauchUrl(String username,int emp_id,String email,int emp_no)
	{
		
	}
	@Test(priority=2,dataProviderClass=DataProvider1.class,dataProvider="getData")
	public void enterCredentials(String username,int emp_id,String email,int emp_no)
	{
		
	}
	@Test(priority=3,dataProviderClass=DataProvider1.class,dataProvider="getData")
	public void validateHamePage(String username,int emp_id,String email,int emp_no)
	{
		
	}
	@Test(priority=4,dataProviderClass=DataProvider1.class,dataProvider="getData")
	public void logout(String username,int emp_id,String email,int emp_no)
	{
		
	}
}
