package TestNGDataFrame;



import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class DependsOnMethods {
//alwaysRun=true
	
	
	@Test(priority=1)
	public void inputUrl()
	{
		System.out.println("user input for url");
		Assert.fail("this is fail"); 
			
	}
	@Test(priority=2,dependsOnMethods="inputUrl",alwaysRun=true)
	public void accessHomepage()
	{
		System.out.println("Open the Application for looking");
		
	}
	@Test(priority=3,dependsOnMethods={"inputUrl","accessHomepage"},alwaysRun=true)
	public void clickFAQ()
	{
		System.out.println("User click on button FAQ ");
	}
	@Test(priority=4,dependsOnMethods={"inputUrl","accessHomepage","clickFAQ"},alwaysRun=true)
	public void clickAboutUs()
	{
		System.out.println("User click on button AboutUs");
	}

}
