package TestNG_FramWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DependsONmethod2 {
	WebDriver driver;
	@BeforeClass
	public void setup()
	{
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
	    
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	    
		
	}
	
	@Test
	public void openpage()
	{
		driver.findElement(By.partialLinkText("My Account")).click();
		driver.findElement(By.partialLinkText("Login")).click();;
		Assert.fail("Fail");
	}
	
	@Test(dependsOnMethods="openpage",alwaysRun=true)
	public void emailSend()
	{
		
		driver.findElement(By.name("email")).sendKeys("shivamgupta1307@gmail.com");
	}
	@Test(dependsOnMethods= {"openpage","emailSend"},alwaysRun=true)
	public void passwordSend()
	{
		driver.findElement(By.id("input-password")).sendKeys("Shiva@456");
	}
	
	@AfterClass
	public void logpage()
	{
		//driver.close();
	}

}
