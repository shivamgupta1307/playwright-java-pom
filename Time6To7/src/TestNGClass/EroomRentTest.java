package TestNGClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EroomRentTest {
	public static WebDriver driver;
	
	@BeforeTest
	public void Loginside()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	}
	
	@Test(priority=1)
	public void Urlmatch()
	{
		System.out.println(driver.getCurrentUrl());
		String expected="https://www.eroomrent.in/";
		if(expected.equals("https://www.eroomrent.in/"))
		{
			System.out.println("This test case pass ");
		}
		else
		{
			System.out.println("This test case fail");
		}	
	}
	@Test(priority=2)
	public void clickContactUs()
	{
		driver.findElement(By.linkText("Contact Us")).click();
	}
	@Test(priority=3)
	public void clickHomepage()
	{
		driver.findElement(By.linkText("Home")).click();
	}
	@AfterTest
	public void logOutPage()
	{
		driver.quit();
	}

}
