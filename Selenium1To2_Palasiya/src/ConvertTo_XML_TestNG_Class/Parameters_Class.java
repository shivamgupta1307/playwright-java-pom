package ConvertTo_XML_TestNG_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameters_Class {
	
	
	
	
	@Test
	@Parameters({"url","email","password"})
	public void EroomrentData(@Optional("https://testing.eroomrent.in/ownerlogin.php")String url,String email,String password)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(url);
		//"https://testing.eroomrent.in/ownerlogin.php"
		driver.findElement(By.name("txtEmail")).sendKeys(email);
		driver.findElement(By.name("txtPassword")).sendKeys(password);
		driver.findElement(By.name("btnsubmit")).click();
		
		
	}

}
