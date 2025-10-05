package TestNG_TestData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class EroomrentLoginpage {
	
	public static WebDriver driver;
	
	@BeforeTest
	public void AccessHomepage()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
	}

	@Test(priority=1)
   public void Inputdata()
   {
		driver.findElement(By.name("txtEmail")).sendKeys("smahajan776@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("Manava@123");
		driver.findElement(By.name("btnsubmit")).click();
		
		
   }
	
	@Test(priority=2)
	public void adddata()
	{
		driver.findElement(By.partialLinkText("Add Room")).click();;
	}
	
	@AfterTest
	public void Logoutpage()
	{
		driver.quit();
	}
	
}
