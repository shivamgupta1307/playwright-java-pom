package TestNGDataFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNG_enabled {
	public WebDriver driver;
	
	@BeforeClass
	public void url() throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
	  Thread.sleep(2000);
	}
	@Test(priority=1)
	public void email()
	{
     driver.findElement(By.name("email")).sendKeys("Shiv1307@gmail.com");		
		System.out.println("testcase1"); 
	}
	
	@Test(priority=2,enabled=true)
	public void password()
	{
     driver.findElement(By.name("pass")).sendKeys("Shiv@1307");		
     System.out.println("testcase2");	 
	}
	@Test(priority=3,enabled=false)
	public void click()
	{
     driver.findElement(By.name("login")).click();		
     System.out.println("testcase3"); 
	}
	

}
