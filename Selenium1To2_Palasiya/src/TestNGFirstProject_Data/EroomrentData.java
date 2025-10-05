package TestNGFirstProject_Data;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

public class EroomrentData {
	public WebDriver driver;
	@BeforeClass
	public void enterUrl()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://testing.eroomrent.in/ownerreg.php");
		 
		
	}
	@Test(priority=1)
	public void InputData()
	{
		driver.findElement(By.name("txtfname")).sendKeys("shivamgupta");
		driver.findElement(By.name("txtmobile1")).sendKeys("7566818809");
		driver.findElement(By.name("txtPassword")).sendKeys("Shiv$987");
		driver.findElement(By.name("txtConfirmPassword")).sendKeys("Shiv$987");
		driver.findElement(By.name("txtEmail")).sendKeys("shivamgupta1307@gmail.com");
		//driver.findElement(By.name("btnsubmit")).click();
		
	}
	
	@Test(priority=2)
	public void loginpage()
	{
		Actions act=new Actions(driver);
		WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
		act.moveToElement(ele).build().perform();
		
		driver.findElement(By.partialLinkText("Login Here")).click();
	}
	
	
	@AfterClass
	public void logout()
	{
		driver.close();
	}

}
