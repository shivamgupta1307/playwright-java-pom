package TestNG_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class PerametersClass {
	public static WebDriver driver;
	
	@Test(dataProvider="getdata",dataProviderClass=DataClass.class)
	public void TestData(String email,String password)
	{
		System.setProperty("webdtiver.chrome.driver", "C:\\chromedriver.exe");
		   driver=new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.get("https://www.eroomrent.in/ownerlogin.php");
		   
		
		driver.findElement(By.name("txtEmail")).sendKeys(email);
		driver.findElement(By.name("txtPassword")).sendKeys(password);
		driver.findElement(By.name("btnsubmit")).click();
	}
	@Test(dataProvider="getdata",dataProviderClass=DataClass.class)
	
	public void Test(String email,String password )
	{
		System.setProperty("webdtiver.chrome.driver", "C:\\chromedriver.exe");
		   driver=new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.get("https://www.eroomrent.in/ownerlogin.php");
		   
		
		driver.findElement(By.name("txtEmail")).sendKeys(email);
		driver.findElement(By.name("txtPassword")).sendKeys(password);
		driver.findElement(By.name("btnsubmit")).click();
	}
	
	
	

}
