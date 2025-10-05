package TestNGparall;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Class1 {
	public static WebDriver driver;
	@Test
	public void Testcase1()
	{
		System.out.println("This is a tc1: "+Thread.currentThread().getId());
	   System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver=new ChromeDriver();
	   driver.get("https://www.google.com/");
	
	}
	
	@Test
	public void Testcase2()
	{
		System.out.println("This is a tc2: "+Thread.currentThread().getId());
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver=new ChromeDriver();
	   driver.get("https://www.facebook.com/");
	}
	@Test
	public void Testcase3()
	{
		System.out.println("This is a tc3 :"+Thread.currentThread().getId());
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver=new ChromeDriver();
	   driver.get("https://www.eroomrent.in/");
	}

}
