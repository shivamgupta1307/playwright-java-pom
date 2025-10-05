package TestNG_Parallel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNG_Parallel_Part2 {
	WebDriver driver;
	@Test(threadPoolSize=2,invocationCount=2)
	  public void Testcase1()
	{
		System.out.println("This output is for testcase1 :-"+Thread.currentThread().getId());
	    System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
	    driver= new ChromeDriver();
	    driver.get("https://www.eroomrent.in/");
	
	
	}
	@Test
	  public void Testcase2()
	{
		System.out.println("This output is for testcase2 :-"+Thread.currentThread().getId());
		 System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		    driver= new ChromeDriver();
		    driver.get("https://www.google.com/");
	}
	@Test
	  public void Testcase3()
	{
		System.out.println("This output is for testcase3 :-"+Thread.currentThread().getId());
	}

}
