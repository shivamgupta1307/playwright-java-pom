package TestNGFramWork;
import org.testng.annotations.*;
public class SecondClassTestng {
	
	@BeforeClass
	public  void beforemethod()
	{
		System.out.println("BeforeMethod");
		
	}
    @Test
    public void testcase1()
    {
    	System.out.println("Testcase1");
    }
    @Test
    public void testcase2()
    {
    	System.out.println("Testcase2");	
    }
    @AfterClass
    public void aftermethod()
    {
    	System.out.println("AfterMethod");
    }
}
