package TestNGClass;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class dependsOnMethods 
{
	public static WebDriver driver;

	@Test(priority=1)
	public void opensite()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("barkhaprajapati.text@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("1234567");
		driver.findElement(By.name("btnsubmit")).click();
		driver.findElement(By.partialLinkText("Logout")).click();
		Assert.fail("This id fail");
		
	}
	@Test(priority=2,dependsOnMethods="opensite",alwaysRun=true)
	public void ClickButton()
	{
		driver.findElement(By.linkText("Contact Us")).click();
	}

	@Test(priority=3,dependsOnMethods={"opensite","ClickButton"},alwaysRun=true)
	public void ClickHome()
	{
		driver.findElement(By.linkText("Home")).click();
	}
	
	
	
}
