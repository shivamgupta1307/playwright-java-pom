package TestNgData;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class DependenciesTest {
	
public static 	WebDriver driver;
	@BeforeTest
    public void TestBeforeMethod() {
	System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver = new ChromeDriver();
	   driver.manage().window().maximize();
	     driver.get("https://www.mycarhelpline.com/");
	     driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	     }
	@Test(priority=1)
	public void Openpage() {
		System.out.println(driver.getCurrentUrl());
		String CurrentUrl="https://www.mycarhelpline.com/";
		
		if(CurrentUrl.equals("https://www.mycarhelpline.com/"))
		{
			System.out.println("This test case pass");
		}
		else 
		{
			System.out.println("This test case fail");
		}
		//Assert.fail("Failing");
	}
	@Test(priority=2,dependsOnMethods="Openpage")
	public void Calculator()
	{
		driver.findElement(By.linkText("Calculator")).click();
	}
	
	@Test(priority=3,dependsOnMethods={"Openpage","Calculator"})
	public void HomePage()
	{
		driver.findElement(By.linkText("Home")).click();
	}
	@AfterClass
	public void Close()
	{
		driver.quit();
	}
	
	
}



