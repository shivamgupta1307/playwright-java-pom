package ApnaTestNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
 
  
public class Parameterization {
	public WebDriver driver;
	
	@Test
	@Parameters({"url","email","password"})
	public void Eroomrent(String url,String email,String password)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(10,TimeUnit.SECONDS);
	
		
		driver.get(url);
	    driver.findElement(By.name("txtEmail")).sendKeys(email);
	    driver.findElement(By.name("txtPassword")).sendKeys(password);
	    driver.findElement(By.name("btnsubmit")).click();
		
	}

}
