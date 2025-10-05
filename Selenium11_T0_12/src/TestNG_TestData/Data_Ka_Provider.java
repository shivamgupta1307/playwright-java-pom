package TestNG_TestData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Data_Ka_Provider {
	
	
	@Test(dataProvider="getdata",dataProviderClass=TestData.class)
	public void EroomrentData(String email,String password)
	{
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys(email);
		driver.findElement(By.name("txtPassword")).sendKeys(password);
		driver.findElement(By.name("btnsubmit")).click();
		
	
		
	}
	

}
