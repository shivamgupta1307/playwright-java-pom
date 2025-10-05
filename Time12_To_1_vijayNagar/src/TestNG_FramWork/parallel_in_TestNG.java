package TestNG_FramWork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class parallel_in_TestNG {
	
	public WebDriver driver;
	
	@Test(threadPoolSize=3,invocationCount=3)
	public void testCase1()
	{
		System.out.println("This is out side tc1:- " 
	+Thread.currentThread().getId());
	
	  System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	  driver=new ChromeDriver();
	  driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	}
	
	@Test
	public void testCase2()
	{
		System.out.println("This is out side tc2 :- "
	+Thread.currentThread().getId());
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		  driver=new ChromeDriver();
		  driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void testCase3()
	{
		System.out.println("This is out side tc3 :- "+Thread.currentThread().getId());
	}

}
